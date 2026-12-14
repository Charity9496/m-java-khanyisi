package za.co.khanyisi.api;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:4173", "${FRONTEND_ORIGIN:http://localhost:5173}"})
public class QuoteRequestController {
    private final QuoteRequestRepository requests;
    public QuoteRequestController(QuoteRequestRepository requests) { this.requests=requests; }
    @GetMapping("/health") public Health health() { return new Health("ok", "Khanyisi Construction API"); }
    @PostMapping("/quotes") @ResponseStatus(HttpStatus.CREATED)
    public QuoteResponse create(@Valid @RequestBody QuotePayload payload) {
        var saved = requests.save(new QuoteRequest(payload.name().trim(), payload.phone().trim(), clean(payload.service()), clean(payload.message())));
        return new QuoteResponse(saved.getId(), "Thanks — your quote request has been received.", saved.getSubmittedAt().toString());
    }
    private String clean(String value) { return value == null || value.isBlank() ? null : value.trim(); }
    public record Health(String status, String service) {}
    public record QuotePayload(@NotBlank @Size(max=120) String name, @NotBlank @Size(max=40) String phone, @Size(max=100) String service, @Size(max=2000) String message) {}
    public record QuoteResponse(Long id, String message, String submittedAt) {}
}
