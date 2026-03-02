# Marketplace App (Axelor-style architecture)

This project scaffolds a marketplace similar to lalafo.kg with:
- registration/login (JWT + BCrypt)
- item posting + search
- favorites
- user messaging
- admin moderation workflow
- Axelor XML domain/views/workflow descriptors
- PostgreSQL + Docker setup

## Structure

```
marketplace-app/
├── modules/
├── src/main/java/
├── src/main/resources/
├── domain/
├── views/
├── workflows/
├── docker-compose.yml
└── README.md
```

## REST Endpoints

- `POST /api/auth/register`
- `POST /api/auth/login`
- `POST /api/items`
- `GET /api/items/{id}` (increments `viewCount`)
- `GET /api/items/search`
- `POST /api/messages`
- `GET /api/messages/conversation/{userId}`
- `POST /api/items/{id}/favorite`
- `DELETE /api/items/{id}/favorite`
- `GET /api/users/{id}/favorites`

## Run locally

```bash
cd marketplace-app
./gradlew bootRun
```

## Docker

```bash
cd marketplace-app
docker compose up --build
```

## Notes

- Security config/JWT filter wiring can be extended for production-grade request authorization.
- Domain, views and workflow XML files are included under `domain/`, `views/`, and `workflows/` for Axelor modeling.
