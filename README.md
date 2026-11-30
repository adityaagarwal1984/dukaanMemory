# DukaanMemory

**Never forget a rupee. Never forget a commitment. Never lose a customer opportunity.**

DukaanMemory is a voice-first operating memory for a small Indian shop. Wispr Flow works as desktop dictation: focus the note box, use Wispr Flow’s configured shortcut, review the inserted transcript, then choose **Make sense of this**. The deterministic local parser creates an editable confirmation preview. Save only after checking the extracted fields. Typing is always available as a fallback. The app does not call a Wispr API or require API keys.

## Start the app

Requirements: Docker Desktop with Docker Compose v2. No local PostgreSQL, Java, Node, or API credentials are required.

```sh
docker compose up --build
```

Open [http://localhost:3000](http://localhost:3000). The API is available at `http://localhost:8080`; PostgreSQL is available to other Compose services at `db:5432` and is not published to the host. Data persists in the `postgres_data` volume. To stop, use `docker compose down`. To reset the demo database, use `docker compose down -v` (this deletes saved records).

Copy `.env.example` to `.env` to override the local database name and credentials. Defaults are for local demonstration only.

## Demo workflow

Use the central memory box and submit these notes one at a time. Review and approve each preview:

1. `Ramesh ko 500 rupaye ka samaan udhaar diya.`
2. `Ramesh ne 200 rupaye Google Pay kiye.`
3. `Sharma distributor se kal 20 carton oil mangwane hain, 1450 rupaye per carton.`
4. `Customer ne toned milk maanga, abhi stock mein nahi hai.`
5. `Kal fridge repair wale ko bulana hai.`

The khata module derives balances from approved credit and payment events. A ₹500 credit followed by a ₹200 UPI payment yields a ₹300 balance. Ask “Kal mujhe kya-kya yaad rakhna hai?” in Ask your business for recorded dated commitments.

Demo shop: Sharma General Store, Jaipur. Demo owner shown in the interface: Arjun Sharma. The demo is intentionally open and has no login form; do not expose it publicly without adding authentication and authorization.

## Architecture

- `frontend/`: React + Vite, Tailwind CSS base/utilities and modular responsive CSS. Runs on port 3000.
- `backend/`: Java 21, Spring Boot REST API, layered service/repository/entity structure, Spring Data JPA and Hibernate. Runs on port 8080.
- `db`: official PostgreSQL 16 Alpine image, health checked, named persistent volume.
- Compose waits for PostgreSQL before starting the API and for the API health check before starting the UI.

The API currently uses a demo shop scope (`shop_id = 1`) for every read and write. Every core shop record includes `shop_id`; the schema contains shops, users, customers, suppliers, transactions, payments, inventory_products, purchase_orders, customer_requests, customer_preferences, business_events and reminders. Business events retain the original transcript and creation time. A unique idempotency key prevents replay of the same approved submission. The seeded data provides familiar customers, suppliers, stock levels and an example upcoming task.

### API overview

- `GET /api/health`, `/api/dashboard`, `/api/events`, `/api/customers`, `/api/suppliers`, `/api/products`
- `POST /api/parse` with `{ "text": "..." }` returns intent, entities, confidence and missing information without writing a financial record.
- `POST /api/events` persists only after the user approves the editable frontend preview.
- `GET /api/ask?q=...` answers supported questions from stored events.

The parser uses local Hindi/Hinglish and English keyword patterns and existing records. It is intentionally conservative and may need clarification for ambiguous input. It is a modular service, so a future optional provider can be added without moving business persistence out of the service layer.

## Limitations

This is a functional demonstration with a single fixed demo shop scope, not production authentication or tenant authorization. Before real multi-shop use, add authenticated user/shop membership checks and enforce shop isolation on every repository query. The schema includes normalized tables for the requested modules; the current demonstration records are stored in `business_events`, with derived balances calculated from event history. The local parser supports common demonstration phrases and should be extended with broader Hindi inflections and explicit transaction validation before production use.
