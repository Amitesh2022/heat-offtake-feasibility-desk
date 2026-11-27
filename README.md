# Heat Offtake Feasibility Desk

Screen potential heat users near compute facilities before commissioning a feasibility study.

## Live demo

[Watch the recorded walkthrough](docs/demo.webm). Use the installation instructions to try the app locally.

## Screenshots

![Options](docs/screenshot.png)
![Record editor](docs/editor.png)

## Main features

- Search records by title, owner, reference or notes. Filter by heat user type and sort by title or due date.
- Create and edit records with a deadline and a checked value for indicative heat demand in kw.
- Review the evidence for closed records on the shortlist evidence page.

## Technology used

Lit/Web Components, TypeScript, Java 21, Spring Boot, JDBC and H2.

## Installation instructions

Use Node.js 24, Java 21 and Maven. From `backend/`, run `mvn spring-boot:run`. From the project root, run `npm ci` then `npm run dev`. Open the address printed by the frontend.

## Commercial licensing/contact

Contact [Amitesh2022](https://github.com/Amitesh2022) for commercial licensing.

## Business problem and users

Infrastructure planners and local heat networks need to agree which potential users are worth a detailed study. [Official background](https://digital-strategy.ec.europa.eu/en/policies/green-cloud).

## Key workflows

Open the queue, find a record or create one, and save the evidence as it moves through the review. Record who will verify the demand figures and any seasonal mismatch. The workspace does not size or operate equipment.

## Framework highlights

Lit uses a reactive custom element, Shadow DOM styles and keyed repeat templates.

## Java backend highlights

Spring Boot separates the HTTP API, service and JDBC repository. It provides list, search, create and update endpoints, validation errors and a health endpoint. A local H2 database stores records.

## Architecture and state flow

The frontend reads `/api/records` through its development proxy. The API validates each write and returns the saved record. Queue, editor, guide and evidence pages use hash routes.

## Accessibility and responsive behaviour

Fields have labels, visible keyboard focus and text stage labels. Live messages report results and errors, and layouts stack on narrow screens.

## Verification commands

- `npm test` and `npm run build`.
- `cd backend && mvn verify`.

## Structure

- `src/`: interface, state and tests.
- `backend/`: Java API, validation, persistence and integration tests.
- `docs/`: screenshots and walkthrough.

## Tradeoffs

The sample records are fictional. This local demo has no sign-in, production integrations or audit history. Record who will verify the demand figures and any seasonal mismatch. The workspace does not size or operate equipment.

## Roadmap

Add study comparison reports and demand-profile imports.
