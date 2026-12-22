# FitTrack - Gym Management System (core)
Needs Java 17+ and Maven.

1. Run `mvn spring-boot:run`
2. Open http://localhost:8080

The app uses an in-memory H2 database by default. To use MySQL, set `DB_URL`,
`DB_USERNAME`, and `DB_PASSWORD` environment variables.

The database and tables are created automatically.
Try: add a plan, a member, a membership, then check in and record a payment.

API: CRUD on /api/members, /api/trainers, /api/plans; /api/memberships, /api/payments,
/api/payments/member/{id}, /api/assignments, /api/dashboard,
POST /api/attendance/check-in {"memberId":1}, PUT /api/attendance/{id}/check-out

## Not included yet
Login and user roles, workout plans, reports, receipts, refunds, attendance correction audit,
tests, ER diagram, screenshots, project report, deployment.
There is no authentication: run locally only.
"# Fit-Track" 
<img width="946" height="469" alt="Screenshot 2026-12-22 150509" src="https://github.com/user-attachments/assets/82fba98d-e438-482c-beab-56f2d6c0feff" />
<img width="952" height="436" alt="Screenshot 2026-12-22 150720" src="https://github.com/user-attachments/assets/392b7240-2e0e-487e-a54f-57b2bf3dc988" />
<img width="950" height="377" alt="Screenshot 2026-12-22 150739" src="https://github.com/user-attachments/assets/39dd0b09-b20c-4474-a4e1-fc8c2762a98b" />
<img width="938" height="372" alt="Screenshot 2026-12-22 150759" src="https://github.com/user-attachments/assets/c732235e-ac10-4f2a-b7ca-bfa7a4b21c8c" />



