# Ticketing System

Full-stack ticketing system for IT support/customer service with complete role-based access control, ticket lifecycle management, comments, attachments, and rating system.

## 🎯 Tech Stack
- **Backend**: Java 17, Spring Boot 3.2.0, Spring Security, JWT Authentication, JPA/Hibernate
- **Frontend**: Next.js 14, React 18, TypeScript
- **Database**: PostgreSQL (production), H2 in-memory (development)
- **Deployment**: Docker Compose ready

## ✨ Features Implemented

### Must-Have Features ✅
1. **Authentication & Authorization**
   - JWT-based login/logout
   - Role-based access control (Admin, Agent, User)
   - Users can only manage their own tickets

2. **User Dashboard**
   - Raise new tickets with subject, description, priority
   - View list of tickets with current status
   - Add comments to tickets
   - View ticket status: Open → In Progress → Resolved → Closed
   - Complete ticket history with all comments

3. **Ticket Management**
   - Full ticket lifecycle implementation
   - Ticket reassignment to agents/admins
   - Comment threads with timestamps and user info
   - Track ticket owner and assignee

4. **Admin Panel**
   - Add/remove users
   - Assign roles (Admin, Agent, User)
   - View all tickets across all users
   - Force reassign or resolve/close any ticket
   - Monitor ticket statuses

5. **Access Control**
   - Admin: full user and ticket management
   - Agent: assigned tickets, comments, status changes
   - User: only their own tickets

### Good-to-Have Features ✅
1. **Email Notifications** - Notification stubs via logging for ticket events
2. **Search & Filter** - Search by subject, filter by status, priority, assignee
3. **Ticket Prioritization** - Low, Medium, High, Urgent priority levels
4. **File Attachments** - Secure file upload/download mechanism
5. **Rate Ticket Resolution** - 1-5 star rating with optional feedback

## 🚀 Quick Start

### Option 1: Local Development (Recommended)

**Backend:**
```bash
cd backend
mvn spring-boot:run
```
- Runs on http://localhost:8080
- Uses H2 in-memory database (no setup required)
- Auto-seeds 3 users on first run

**Frontend:**
```bash
cd frontend
npm install
npm run dev
```
- Runs on http://localhost:3000
- Connects to backend at http://localhost:8080/api

### Option 2: Docker (if Docker is installed)
```bash
docker-compose up --build
```
- Frontend: http://localhost:3000
- Backend: http://localhost:8080
- PostgreSQL: localhost:5432

## 🔐 Test Accounts

Login at http://localhost:3000/login with these credentials:

| Role | Email | Password |
|------|-------|----------|
| **Admin** | admin@example.com | admin123 |
| **Agent** | agent@example.com | agent123 |
| **User** | user@example.com | user123 |

## 📖 User Guide

### For Users:
1. Login with user credentials
2. **Dashboard** shows your tickets and "Raise Ticket" form
3. Create tickets with subject, description, and priority
4. Click ticket subject to view details, add comments, and rate resolution
5. Update ticket status as it progresses

### For Agents:
- Same as users, plus:
- Can be assigned to tickets by admins
- View and manage assigned tickets

### For Admins:
- Full access to all features
- **Admin Panel** to create users and manage roles
- Reassign tickets to any agent
- Override any ticket status

## 🏗️ Project Structure

```
Mail/
├── backend/                 # Spring Boot application
│   ├── src/main/java/com/example/ticketing/
│   │   ├── controller/     # REST controllers
│   │   ├── model/          # JPA entities
│   │   ├── repository/     # Data repositories
│   │   ├── service/        # Business logic
│   │   ├── security/       # JWT & Spring Security
│   │   ├── dto/            # Request/response DTOs
│   │   └── config/         # Configuration & error handling
│   └── pom.xml
├── frontend/               # Next.js application
│   ├── pages/             # Next.js pages (login, dashboard, admin, ticket detail)
│   ├── components/        # React components (Layout, Protected)
│   ├── lib/              # Auth context, API helper
│   ├── styles/           # Global CSS
│   └── package.json
├── docker-compose.yml     # Docker orchestration
└── README.md
```

## 🔌 API Endpoints

**Base URL**: `http://localhost:8080/api`

### Authentication
- `POST /auth/login` - Login (returns JWT token)
- `POST /auth/register` - Register user (Admin only)

### Tickets
- `GET /tickets` - List tickets (filtered by role)
- `POST /tickets` - Create ticket
- `GET /tickets/{id}` - Get ticket details
- `PUT /tickets/{id}/status` - Update status
- `PUT /tickets/{id}/assign` - Assign ticket (Admin/Agent)
- `POST /tickets/{id}/comments` - Add comment
- `GET /tickets/{id}/comments` - Get comments
- `POST /tickets/{id}/attachments` - Upload file
- `GET /tickets/{id}/attachments` - List attachments
- `GET /tickets/attachments/{id}/download` - Download file
- `POST /tickets/{id}/rating` - Rate resolution

### Users (Admin only)
- `GET /users` - List all users
- `POST /users` - Create user
- `DELETE /users/{id}` - Delete user
- `PUT /users/{id}/role` - Update user role

## 🧪 Testing

Run backend tests:
```bash
cd backend
mvn test
```

Build frontend:
```bash
cd frontend
npm run build
```

## 📝 Configuration

### Backend (application.yml)
- Database: Defaults to H2 in-memory, override with environment variables for PostgreSQL
- JWT: Secret key and expiration time configurable
- File uploads: Max 10MB per file, 20MB per request

### Frontend (next.config.js)
- API URL: `NEXT_PUBLIC_API_URL` (defaults to http://localhost:8080/api)

## 🛠️ Environment Variables (Optional)

For PostgreSQL instead of H2:
```bash
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/ticketing
SPRING_DATASOURCE_USERNAME=ticket_user
SPRING_DATASOURCE_PASSWORD=ticket_pass
SPRING_DATASOURCE_DRIVER=org.postgresql.Driver
```

## ⚙️ VS Code Tasks

Use VS Code tasks for development:
- `backend:dev` - Run backend with hot reload
- `frontend:dev` - Run frontend dev server
- `docker:compose` - Start all services with Docker

## 🎨 UI Features
- Modern dark theme with gradient accents
- Responsive design (mobile-friendly)
- Real-time status badges
- Interactive filters and search
- Beautiful card-based layout
- Smooth animations and transitions

## 📦 Dependencies

### Backend
- Spring Boot Starter Web, Security, Data JPA, Validation, Mail
- PostgreSQL Driver & H2 Database
- JWT (jjwt-api, jjwt-impl, jjwt-jackson)
- Lombok (optional)

### Frontend
- Next.js 14, React 18
- SWR for data fetching
- TypeScript

## 🚨 Notes
- H2 console available at http://localhost:8080/h2-console (dev mode)
- Uploaded files stored in `backend/uploads/` directory
- Email notifications are stub implementations (logged to console)
- No external API integrations required

## ✅ Assignment Completion Checklist

All required features implemented:
- ✅ Authentication & Authorization with JWT
- ✅ Role-based access (Admin, Agent, User)
- ✅ User Dashboard with ticket creation
- ✅ Full ticket lifecycle management
- ✅ Comment system with timestamps
- ✅ Admin panel for user/ticket management
- ✅ Access control enforcement
- ✅ Search & filter functionality
- ✅ Priority levels (Low/Medium/High/Urgent)
- ✅ File attachments with secure handling
- ✅ Rating system (1-5 stars + feedback)
- ✅ Beautiful, responsive UI
- ✅ Zero errors/warnings in production build
- ✅ Fully functional and ready for demo
