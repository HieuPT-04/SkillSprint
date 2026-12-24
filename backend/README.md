<div align="center">
  <h1>SkillSprint Backend</h1>
  <p><strong>Modular Spring Boot REST API and WebSocket server powering the SkillSprint learning platform.</strong></p>

  <p>
    <img src="https://img.shields.io/badge/Java-17-ED8B00?style=flat-square&logo=openjdk&logoColor=white" alt="Java 17" />
    <img src="https://img.shields.io/badge/Spring_Boot-3.3.5-6DB33F?style=flat-square&logo=springboot&logoColor=white" alt="Spring Boot" />
    <img src="https://img.shields.io/badge/PostgreSQL-16-4169E1?style=flat-square&logo=postgresql&logoColor=white" alt="PostgreSQL" />
    <img src="https://img.shields.io/badge/Redis-7-DC382D?style=flat-square&logo=redis&logoColor=white" alt="Redis" />
    <img src="https://img.shields.io/badge/Flyway-11-CC0200?style=flat-square&logo=flyway&logoColor=white" alt="Flyway" />
  </p>

  <p>
    <a href="../README.md">Monorepo Home</a> ·
    <a href="#features">Features</a> ·
    <a href="#getting-started">Getting Started</a> ·
    <a href="#api-overview">API Overview</a>
  </p>
</div>

---

## Overview

A modular monolith built with **Spring Boot 3.3.5** that handles identity (AWS Cognito), single-session control (Redis), relational data (PostgreSQL + Flyway), direct file uploads (AWS S3 presigned URLs), AI workflows (Google Gemini with rule-based fallback), payments (SePay), real-time community rooms (STOMP/WebSocket), and admin operations.

## Features

| Domain | Capabilities |
| :--- | :--- |
| **Learning & AI** | Workspaces, document upload & text chunking, AI learning structures, roadmaps, calendar/tasks, Eisenhower matrix, Pomodoro sessions, quizzes, AI Tutor, XP, and leaderboards. |
| **Auth & Billing** | AWS Cognito JWT resource server, role mapping, Redis single-session enforcement, rate limiting, subscription plans, quotas, and **SePay** webhooks. |
| **Community & Marketplace** | Feed posts, comments, reports, real-time STOMP study rooms, quiz pack catalog, creator publishing, purchases, wallets, reviews, and challenges. |
| **Admin Operations** | User/point management, moderation, billing oversight, feedback, announcements, and maintenance mode. |

## Getting Started

```bash
cp .env.example .env
docker compose up -d postgres redis
mvn spring-boot:run
```

> Health check: `GET http://localhost:8080/health` · Full stack in Docker: `docker compose up -d --build`.

## API Overview

| Group | Base Path |
| :--- | :--- |
| **System** | `/health`, `/api/system/status`, `/api/public/announcements/active` |
| **Auth** | `/api/auth/**` |
| **Learning** | `/api/workspaces/**`, `/api/roadmap/**`, `/api/calendar/**`, `/api/study-sessions/**` |
| **Community** | `/api/community/**`, WebSocket `/ws` |
| **Marketplace** | `/api/marketplace/**` |
| **Billing** | `/api/payments/**`, `/api/subscriptions/**` |
| **Admin** | `/api/admin/**` |

<details>
<summary><strong>Key Flows, Security & Testing</strong></summary>

- **S3 Presigned Uploads:** Client requests a signed PUT URL → uploads raw bytes directly to S3 (no `Authorization` header) → confirms `objectKey` with backend. Only `objectKey` is stored in PostgreSQL.
- **Realtime (STOMP):** Endpoint `/ws` (SockJS supported); destinations `/topic`, `/queue`; app prefix `/app`. Send Bearer token on STOMP `CONNECT`.
- **Tests & Coverage:** `mvn test` runs unit/flow tests on H2 with JaCoCo gates (**40%** instruction, **20%** branch). Package with `mvn package`.
- **Common Gotchas:** Docker PostgreSQL maps to host port `5434`; match exact frontend origin in `APP_CORS_ALLOWED_ORIGINS`; send `X-Session-Id` when session enforcement is enabled.

</details>
