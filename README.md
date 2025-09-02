# Notes App

A simple notes application.

## Tech Stack

- **Backend:** Java 21, Spring Boot, Gradle
- **Database:** SQLite
- **Frontend:** Vue 3, Vite, TypeScript

## Installation

### Prerequisites
- Java v21
- Node.js v22

### Backend Setup

```bash
cd api
./gradlew build
./gradlew bootRun
```
The backend will start on `http://localhost:8080`.

### Frontend Setup

```bash
cd web
npm install
npm run dev
```
The frontend will be available at `http://localhost:5173`


### Database

#### Structure
Creating database manually is not needed due to Hibernate. 
```sql
CREATE TABLE notes (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    title TEXT NOT NULL,
    content TEXT NOT NULL,
    created_at TEXT NOT NULL,
    updated_at TEXT NOT NULL
);
```