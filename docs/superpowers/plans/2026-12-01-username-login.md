# Username Login Implementation Plan

**Goal:** Let Android password sign-in use the registered username while preserving email sign-in for existing API clients.

**Architecture:** Accept either `{username,password}` or `{email,password}` at `/api/v1/auth/login`. Look up the corresponding unique user record and keep the same password check and response. Android sends the username form; registration, recovery and Google flows retain their existing contracts.

**Tech Stack:** Express/TypeScript/PostgreSQL; Android Java/XML/Retrofit.

**Approved scope:** User approved the proposed Android username sign-in with email API compatibility on 2026-12-01.

## Tasks

- [x] Add failing backend HTTP tests for username sign-in, case handling and invalid credentials; implement the schema/service/repository path and run backend typecheck/tests.
- [x] Add a failing Android request serialization test; update the login form, ViewModel, Repository and DTO while preserving legacy email callers; run Android build/unit tests. Android RED run was blocked by the unavailable Gradle wrapper/plugin under the sandbox; the final build and tests ran after dependencies became available.
- [x] Review the scoped diff, record verification and limitations in WORK_STATUS.md; leave Git uncommitted.

## Risks and rollback

Keep `/auth/login` email clients working, including Admin Web and maintenance scripts. Preserve the existing `editEmail` view ID used by Android UI tests, but change its visible behavior to username input. Revert only this plan's changes if rollback is needed; do not alter existing user edits.
