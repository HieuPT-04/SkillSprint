<div align="center">
  <img src="frontend/public/logo.png" alt="SkillSprint Logo" width="120" />
  <h1>SkillSprint</h1>
  <p><strong>AI-powered personalized learning platform that turns goals and raw study materials into structured roadmaps, schedules, quizzes, and measurable progress.</strong></p>

  <p>
    <img src="https://img.shields.io/badge/Java-17-ED8B00?style=flat-square&logo=openjdk&logoColor=white" alt="Java 17" />
    <img src="https://img.shields.io/badge/Spring_Boot-3.3.5-6DB33F?style=flat-square&logo=springboot&logoColor=white" alt="Spring Boot" />
    <img src="https://img.shields.io/badge/React-18-61DAFB?style=flat-square&logo=react&logoColor=black" alt="React 18" />
    <img src="https://img.shields.io/badge/TypeScript-5-3178C6?style=flat-square&logo=typescript&logoColor=white" alt="TypeScript" />
    <img src="https://img.shields.io/badge/PostgreSQL-16-4169E1?style=flat-square&logo=postgresql&logoColor=white" alt="PostgreSQL" />
    <img src="https://img.shields.io/badge/Redis-7-DC382D?style=flat-square&logo=redis&logoColor=white" alt="Redis" />
  </p>

  <p>
    <a href="#overview">Overview</a> ·
    <a href="#features">Features</a> ·
    <a href="#tech-stack">Tech Stack</a> ·
    <a href="#getting-started">Getting Started</a>
  </p>
</div>

---

## Overview

**SkillSprint** is a full-stack EdTech monorepo built for **Learners**, **Creators**, and **Administrators**. Users organize study goals inside workspaces, upload learning documents for AI analysis, confirm a structured curriculum, and progress through generated roadmaps, scheduled sessions, quizzes, and community study rooms.

## Features

| Area | Highlights |
| :--- | :--- |
| **AI Learning** | Workspaces, document upload & extraction, AI-generated learning structures, personalized roadmaps, contextual AI Tutor, and graded quizzes. |
| **Planning & Progress** | Study calendar, task management, Eisenhower matrix, Pomodoro sessions, XP points, leaderboards, and reminders. |
| **Community** | Feed posts, comments, reactions, content reporting, and real-time study rooms via WebSocket/STOMP. |
| **Marketplace & Billing** | Creator quiz pack publishing, discovery, purchases, wallets, reviews, challenges, subscription plans, and **SePay** payments. |
| **Administration** | User and point management, moderation, subscription & payment oversight, marketplace review, system announcements, and maintenance mode. |

## Tech Stack

| Layer | Technologies |
| :--- | :--- |
| **Backend** | Java 17, Spring Boot 3.3.5, Spring Security, OAuth2 Resource Server, Spring Data JPA, Flyway, Spring WebSocket (STOMP/SockJS), Maven |
| **Frontend** | React 18, TypeScript, Vite 6, React Router 7, Tailwind CSS 4, Radix UI, MUI, Recharts, React Hook Form, Zod, Axios, `@stomp/stompjs` |
| **Data & Infra** | PostgreSQL 16, Redis 7, Docker & Docker Compose, AWS Cognito, AWS S3 (presigned URLs) |
| **Integrations & Docs** | Google Gemini (with rule-based fallback), SePay, Apache PDFBox, Apache POI |
| **Testing** | Spring Boot Test, H2, JaCoCo, Vitest, React Testing Library |

## Project Structure

```text
SkillSprint/
├── backend/    # Spring Boot REST API & WebSocket server
└── frontend/   # React + TypeScript SPA
```

## Getting Started

**Prerequisites:** JDK 17 · Maven 3.9+ · Node.js 20+ · Docker Desktop

### 1. Backend

```bash
cd backend
cp .env.example .env
docker compose up -d postgres redis
mvn spring-boot:run
```

> API runs at `http://localhost:8080` · Fill in AWS Cognito, S3, Gemini, or SePay keys inside `backend/.env` to enable those integrations.

### 2. Frontend

```bash
cd frontend
cp .env.example .env
npm install
npm run dev
```

> Web app runs at `http://localhost:5173`.

<details>
<summary><strong>Test & Build Commands</strong></summary>

```bash
# Backend
cd backend && mvn test && mvn package

# Frontend
cd frontend && npm run type-check && npm run test:ci && npm run build
```

</details>
