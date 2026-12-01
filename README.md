# Department Management System

A web version of the original Java Department Management System. The original sample departments and their details are retained. The web interface supports listing all departments, searching by department code/name/HOD/block, and adding a department.

## Stack
- Cloudflare Pages (static frontend)
- Cloudflare Pages Functions (API)
- Cloudflare D1 (persistent SQLite database)

## Deploy with Cloudflare

1. Push this repository to GitHub.
2. In the Cloudflare dashboard, open **Workers & Pages → Create → Pages → Connect to Git** and select `KARTHIK271206/department-management-system`.
3. Set the production branch to `main`. Set **Build command** to blank and **Build output directory** to `public`, then deploy.
4. Open the new Pages project. Go to **Settings → Bindings → Add → D1 database**. Set the variable name to **DB**, choose or create a D1 database, and save. Redeploy the Pages project after adding the binding.
5. In **Workers & Pages → D1 SQL**, open the database and execute the contents of `schema.sql` once. This creates the table and inserts the four original sample departments.
6. Open the deployed Pages URL and test the department list, search, and Add Department form.

## Local structure

- `public/index.html` — responsive browser interface
- `functions/api/departments.js` — GET and POST API routes backed by D1
- `schema.sql` — database schema and original sample records

## Original Java source

The original Java classes are retained in `src/college/model/Department.java`, `src/college/service/DepartmentService.java`, and `src/college/app/Main.java`. The web application reimplements the same department data and list/search behavior for browser use.
