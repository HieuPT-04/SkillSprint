<div align="center">
  <img src="public/logo.png" alt="SkillSprint Logo" width="110" />
  <h1>SkillSprint Frontend</h1>
  <p><strong>React & TypeScript single-page application for learners, creators, and administrators.</strong></p>

  <p>
    <img src="https://img.shields.io/badge/React-18-61DAFB?style=flat-square&logo=react&logoColor=black" alt="React 18" />
    <img src="https://img.shields.io/badge/TypeScript-5-3178C6?style=flat-square&logo=typescript&logoColor=white" alt="TypeScript" />
    <img src="https://img.shields.io/badge/Vite-6-646CFF?style=flat-square&logo=vite&logoColor=white" alt="Vite 6" />
    <img src="https://img.shields.io/badge/Tailwind_CSS-4-06B6D4?style=flat-square&logo=tailwindcss&logoColor=white" alt="Tailwind CSS 4" />
    <img src="https://img.shields.io/badge/Vitest-3-6E9F18?style=flat-square&logo=vitest&logoColor=white" alt="Vitest" />
  </p>

  <p>
    <a href="../README.md">Monorepo Home</a> ·
    <a href="#features">Features</a> ·
    <a href="#getting-started">Getting Started</a> ·
    <a href="#structure">Structure</a> ·
    <a href="#routes">Routes</a>
  </p>
</div>

---

## Overview

The web client for **SkillSprint**, built with **React 18**, **TypeScript**, **Vite 6**, **React Router 7**, and **Tailwind CSS 4**. It communicates with the Spring Boot backend over REST (`src/api/**`), authenticates with AWS Cognito JWT + `X-Session-Id`, uploads files directly to S3 via presigned URLs, and receives real-time updates over STOMP WebSockets.

## Features

| Role | Highlights |
| :--- | :--- |
| **Learner** | Workspaces, AI document processing, learning structure review, roadmaps, calendar, Eisenhower matrix, Pomodoro timer, course player, quizzes, AI Tutor, and progress dashboards. |
| **Community & Marketplace** | Feed posts, comments, real-time chat rooms, quiz pack catalog, owned library, wallet, and creator publishing flow. |
| **Admin** | Analytics dashboard, user & point management, subscription & marketplace review, community moderation, announcements, health monitor, and maintenance mode. |

## Getting Started

```bash
cp .env.example .env
npm ci
npm run dev
```

> Dev server runs at `http://localhost:5173` (defaults to calling backend at `http://localhost:8080`).

## Structure

```text
src/
├── api/          # Typed API services grouped by domain
├── app/
│   ├── components/   # Reusable UI, guards, and modals
│   ├── contexts/     # Auth & Pomodoro state
│   ├── hooks/        # Data & STOMP WebSocket hooks
│   ├── layouts/      # Public, learner, and admin shells
│   ├── pages/        # Feature screens
│   └── routes.ts     # Route registry & protection guards
├── components/   # Shared shell-level components
├── hooks/        # Shared hooks
├── styles/       # Global CSS & Tailwind setup
└── test/         # Vitest + React Testing Library config
```

## Routes

| Area | Example Paths |
| :--- | :--- |
| **Public** | `/`, `/features`, `/pricing`, `/about`, `/contact` |
| **Auth** | `/login`, `/auth/callback`, `/admin-login` |
| **Learner** | `/app/workspaces`, `/app/workspaces/:id`, `/app/calendar`, `/app/learning/quiz/:quizId` |
| **Community** | `/app/community`, `/app/community/rooms/:roomId` |
| **Marketplace** | `/app/marketplace`, `/app/my-packs`, `/app/wallet`, `/app/creator/marketplace` |
| **Admin** | `/admin`, `/admin/users`, `/admin/health`, `/admin/marketplace` |

<details>
<summary><strong>Commands, Env Variables & Conventions</strong></summary>

```bash
npm run type-check   # TypeScript validation
npm run test:ci      # Run Vitest suite once
npm run build        # Output production bundle to dist/
```

- **Environment variables:** `VITE_API_URL`, `VITE_COGNITO_DOMAIN`, `VITE_COGNITO_CLIENT_ID`, `VITE_COGNITO_REDIRECT_URI` (see `.env.example`).
- **S3 Uploads:** Never send files through the API server; request a signed PUT URL, upload raw bytes directly without an `Authorization` header, then confirm `objectKey`.
- **Conventions:** Keep all network calls inside `src/api/**`, use relative imports in `src/`, and match backend DTO fields explicitly.

</details>
