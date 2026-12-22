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
