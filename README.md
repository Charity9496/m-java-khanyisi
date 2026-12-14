# Khanyisi Construction

React frontend and Spring Boot quote-request API for Khanyisi Construction.

## Local development

Run the frontend in this repository with `npm ci` and `npm run dev`. The Vite server proxies `/api` to `http://localhost:8080`.

The Spring Boot backend is in `backend/`. From that directory run `mvn spring-boot:run`; without `DATABASE_URL`, it uses a local file-backed H2 database. To use PostgreSQL, set `DATABASE_URL` to a JDBC URL and set `DATABASE_USERNAME` and `DATABASE_PASSWORD`.

## Free hosting

- GitHub Pages hosts the frontend at `https://charity9496.github.io/m-java-khanyisi/` through `.github/workflows/deploy.yml`.
- Render hosts the backend from `render.yaml`. It builds the Dockerfile under `backend/` and checks `/api/health`.
- Use a Neon PostgreSQL database for quote data. In Render, set `DATABASE_URL` to the Neon JDBC URL (starting with `jdbc:postgresql://`), plus `DATABASE_USERNAME` and `DATABASE_PASSWORD` from Neon. Do not put credentials in this repository.
- In the GitHub repository's Actions variables, set the GitHub Actions repository variable `VITE_API_URL` to `https://<your-render-service>.onrender.com/api` if the Render URL differs from the default `https://khanyisi-construction-api.onrender.com/api`. The Pages workflow uses this URL when building the frontend.

GitHub Pages must be enabled with **GitHub Actions** as its publishing source. After creating the Render service, use its assigned `onrender.com` URL for the GitHub Actions variable above. Free Render services can sleep when idle; their first request after sleeping may take about a minute to wake.