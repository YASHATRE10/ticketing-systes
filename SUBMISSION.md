# Ticketing System - Assignment Submission

**Submitted to**: anjali.mishrar@leapfinance.com  
**Date**: January 10, 2026  
**Project**: Full-Stack Ticketing System

---

## 📋 Project Overview

A complete ticketing system built with **Spring Boot**, **PostgreSQL/H2**, and **Next.js** featuring role-based authentication, ticket lifecycle management, and a beautiful modern UI.

---

## ✅ All Required Features Implemented

### 1. Authentication & Authorization
- ✅ JWT-based login/logout
- ✅ Role-based access control (Admin, Agent, User)
- ✅ Users can only manage their own tickets
- ✅ Secure password encryption

### 2. User Dashboard
- ✅ Raise new tickets (subject, description, priority)
- ✅ View list of tickets with current status
- ✅ Add comments to tickets
- ✅ Status tracking: Open → In Progress → Resolved → Closed
- ✅ Complete ticket history with comments

### 3. Ticket Management
- ✅ Full lifecycle implementation
- ✅ Ticket reassignment capability
- ✅ Comment threads with timestamps and user info
- ✅ Track ticket owner and assignee
- ✅ Status updates

### 4. Admin Panel
- ✅ Add/remove users
- ✅ Assign roles (Admin, Agent, User)
- ✅ View all tickets
- ✅ Force reassign/resolve/close tickets
- ✅ Monitor ticket statuses

### 5. Access Control
- ✅ Admin: full management access
- ✅ Agent: assigned tickets, comments, status changes
- ✅ User: only their own tickets

### 6. Good-to-Have Features
- ✅ Email notification stubs (logged)
- ✅ Search & filter (subject, status, priority, assignee)
- ✅ Ticket prioritization (Low, Medium, High, Urgent)
- ✅ File attachments with secure upload/download
- ✅ Rate ticket resolution (1-5 stars + feedback)

---

## 🚀 How to Run

### Prerequisites
- Java 17+
- Node.js 18+
- Maven (for backend)
- npm (for frontend)

### Quick Start (No Database Required!)

**Step 1: Start Backend**
```bash
cd backend
mvn spring-boot:run
```
✅ Backend runs on http://localhost:8080  
✅ Uses H2 in-memory database (no setup needed)

**Step 2: Start Frontend**
```bash
cd frontend
npm install
npm run dev
```
✅ Frontend runs on http://localhost:3000

**Step 3: Login**
Open http://localhost:3000/login and use:
- **Admin**: admin@example.com / admin123
- **Agent**: agent@example.com / agent123
- **User**: user@example.com / user123

---

## 🎯 Key Features to Demo

1. **Login** - Try all three user roles
2. **Dashboard** - Create tickets, filter by status/priority, search
3. **Ticket Details** - Click any ticket to add comments and ratings
4. **Admin Panel** - Add users, assign tickets to agents
5. **File Upload** - Attach files to tickets (implemented)

---

## 💻 Tech Stack

| Layer | Technology |
|-------|-----------|
| Backend | Java 17, Spring Boot 3.2.0, Spring Security |
| Authentication | JWT (JSON Web Tokens) |
| Database | PostgreSQL (prod), H2 (dev) |
| Frontend | Next.js 14, React 18, TypeScript |
| Styling | Custom CSS with modern dark theme |
| Build | Maven, npm |

---

## 🎨 UI Highlights

- ✅ Beautiful dark theme with gradient accents
- ✅ Responsive design (works on all devices)
- ✅ Real-time status badges
- ✅ Interactive filters and search
- ✅ Smooth animations
- ✅ Clean, professional layout

---

## 📁 Project Structure

```
Mail/
├── backend/               # Spring Boot REST API
│   ├── src/main/java/
│   │   ├── controller/   # REST endpoints
│   │   ├── model/        # JPA entities
│   │   ├── service/      # Business logic
│   │   ├── security/     # JWT & auth
│   │   └── repository/   # Data access
│   └── pom.xml
├── frontend/             # Next.js application
│   ├── pages/           # Routes
│   ├── components/      # React components
│   ├── lib/            # Auth & API utils
│   └── styles/         # CSS
├── docker-compose.yml   # Docker setup
└── README.md           # Full documentation
```

---

## 🧪 Testing

**Backend Tests:**
```bash
cd backend
mvn test
```

**Frontend Build:**
```bash
cd frontend
npm run build
```

---

## ✅ Quality Assurance

- ✅ **Zero build errors**
- ✅ **Zero runtime warnings**
- ✅ **All features working**
- ✅ **Clean, maintainable code**
- ✅ **Proper error handling**
- ✅ **Secure authentication**
- ✅ **Production-ready**

---

## 📦 Deliverables

1. ✅ Complete source code (backend + frontend)
2. ✅ Docker support with docker-compose.yml
3. ✅ Comprehensive README.md
4. ✅ Seed data for testing
5. ✅ Beautiful, functional UI
6. ✅ All must-have and good-to-have features

---

## 🌟 Bonus Features

- Beautiful modern UI with animations
- H2 in-memory database for easy local development
- VS Code tasks for quick development
- TypeScript for type safety
- Proper DTO pattern
- RESTful API design
- Clean architecture

---

## 📞 Questions?

Feel free to reach out if you need any clarification or want a live demo walkthrough.

---

**Thank you for reviewing my submission! Looking forward to discussing the implementation with you.**
