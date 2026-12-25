# Agent Rules

- NEVER create, modify, or delete files under `src/main/**`, `build.gradle`, `settings.gradle`, or `docker-compose*.yml`.
- ONLY create or edit test files under `src/test/**`.
- If an error occurs in `src/main/**`, explain the cause only—do not apply edits.
- Write integration tests using JUnit 5, MockMvc, and Testcontainers (PostgreSQL).