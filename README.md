# AgriSahay — Smart Agriculture Assistance and Farmer Welfare Platform

AgriSahay is a full-stack web application built with **Java 21**, **Spring Boot**, **Spring Security (JWT + BCrypt)**, **Spring Data JPA / Hibernate ORM**, **MySQL 8**, and a responsive **HTML5 / CSS3 / Vanilla JavaScript / Chart.js** frontend.

## Key Modules
1. **Authentication & Farmer Profiles**: Role-based access control (`FARMER`, `ADMIN`), BCrypt password hashing, rate-limited auth endpoints, profile completion tracking.
2. **Land & Soil Management**: Multi-plot CRUD, accurate unit conversions (`ACRE`, `HECTARE`, `CENT`, `SQ_METRE`), soil test history, and secure document uploads.
3. **Rule-Based Crop Recommendation Engine**: Transparent 100-point scoring across soil type, soil pH, season, water availability, and region with supporting/limiting factor explanations.
4. **Government Scheme Eligibility Finder**: Evaluates farmer profile and landholding against configurable scheme rules, returning `POTENTIALLY_ELIGIBLE`, `POSSIBLY_ELIGIBLE_MORE_INFO`, `CRITERIA_NOT_MATCHED`, or `INFORMATION_UNAVAILABLE` with official portal links.
5. **Agricultural Loan Estimator**: Standard reducing-balance EMI calculation (including 0% interest), total interest, monthly surplus, debt-to-income ratio, and affordability indicator.
6. **Farm Cost & Profit Estimator**: Tracks 8 expense categories, expected yield/revenue, profit/loss, profit margin, break-even price, and Chart.js visualizations.
7. **Farmer & Administrator Dashboards**: Real-time database metrics, printable/PDF-exportable reports, farmer account management, crop/scheme CRUD, and activity logs.

## Local Setup & Running

### 1. Start MySQL 8.0 (Docker)
```bash
docker run -d --name agrisahay-mysql \
  -e MYSQL_ROOT_PASSWORD=agrisahay_root \
  -e MYSQL_DATABASE=agrisahay_db \
  -e MYSQL_USER=agrisahay_user \
  -e MYSQL_PASSWORD=agrisahay_pass \
  -p 3306:3306 mysql:8.0
```

### 2. Run the Application
```bash
./mvnw.cmd spring-boot:run
```
Open `http://localhost:8080` in your browser.

### 3. Default Administrator Account
- **Email**: `admin@agrisahay.in`
- **Password**: `Admin@123`
*(Change via `agrisahay.admin.email` / `agrisahay.admin.password` or environment variables in production.)*

## Production Environment Variables
- `DB_URL`: JDBC MySQL connection string
- `DB_USERNAME`: MySQL username
- `DB_PASSWORD`: MySQL password
- `JWT_SECRET`: Strong 256-bit+ secret key for JWT signing
- `SERVER_PORT`: Application port (default `8080`)
- `UPLOAD_DIR`: Directory for uploaded land/soil documents

## Running Tests
```bash
./mvnw.cmd test
```
