package za.co.khanyisi.api;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.Instant;

@Entity
@Table(name = "quote_requests")
public class QuoteRequest {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotBlank @Size(max = 120) private String name;
    @NotBlank @Size(max = 40) private String phone;
    @Size(max = 100) private String service;
    @Size(max = 2000) private String message;
    @Column(nullable = false, updatable = false) private Instant submittedAt;
    protected QuoteRequest() {}
    public QuoteRequest(String name, String phone, String service, String message) { this.name=name; this.phone=phone; this.service=service; this.message=message; this.submittedAt=Instant.now(); }
    public Long getId() { return id; }
    public Instant getSubmittedAt() { return submittedAt; }
}
