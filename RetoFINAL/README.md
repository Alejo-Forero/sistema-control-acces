# Frontend - Access Control Project

This is a ready-to-run React + Vite frontend scaffold for the Access Control microservices project.

## Features included
- Login with token handling
- Employee list, create/edit, inactivate
- Checkin / Checkout
- Reports (by date, by employee)
- Alerts viewer
- API helper with token injection (axios)

## How to run
1. Install dependencies:
   ```bash
   npm install
   ```
2. Create `.env` file (see `.env.example`) and set `VITE_API_BASE_URL`.
3. Run dev server:
   ```bash
   npm run dev
   ```

API base URL is read from `import.meta.env.VITE_API_BASE_URL`. Example: http://localhost:8080

