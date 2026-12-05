# StudyShift Balance

### Academic and Part-Time Work Management System

| Project Information | Details |
|---|---|
| Developer | Roohani |
| Course | CSIS 3275 - Software Engineering |
| Institution | Douglas College |
| Semester | Fall 2026 |
| Project Type | Full-Stack Web Application |

## 1. Project Overview

StudyShift Balance is a full-stack web application designed to help students manage their academic responsibilities and part-time work commitments through a centralized platform.

The application allows students to organize classes, work shifts, assignments and examinations, identify scheduling conflicts, prioritize academic tasks and analyze their workload.

## 2. Project Objectives

- Simplify academic and work schedule management.
- Identify overlapping responsibilities.
- Improve academic task organization and prioritization.
- Provide workload analysis for selected date ranges.
- Maintain secure and student-specific access to information.

## 3. Application Features

| User Story | Feature |
|---|---|
| US1 | Student registration |
| US2 | Secure login and authentication |
| US3 | Class schedule management |
| US4 | Work shift management |
| US5 | Assignment and examination management |
| US6 | Combined calendar |
| US7 | Automatic schedule conflict detection |
| US8 | Workload analysis |
| US9 | Academic task priority management |
| US10 | Personalized student dashboard |

## 4. Technologies Used

### Frontend

- Vue.js
- JavaScript
- HTML5
- CSS3
- Vue Router
- Axios
- Vite

### Backend

- Java
- Spring Boot
- Spring Security
- Spring Data JPA
- REST APIs
- Maven
- Jakarta Bean Validation

### Database

- H2 persistent relational database

### Development Tools

- Eclipse IDE
- Visual Studio Code
- Windows PowerShell
- Git and GitHub
- Chrome Developer Tools

## 5. System Architecture

The application follows a layered full-stack architecture.

```text
Vue.js Frontend
       |
Vite Proxy / REST API
       |
Spring Boot Controllers
       |
Service Layer
       |
Repository Layer
       |
H2 Database
```

Spring Security provides authentication and authorization, while Spring Data JPA manages database operations.

## 6. Project Structure

```text
StudyShift-Balance/
|
|-- studyshift-balance/
|   |-- src/main/java/
|   |-- src/main/resources/
|   |-- src/test/
|   |-- pom.xml
|   |-- mvnw.cmd
|
|-- studyshift-frontend/
|   |-- src/components/
|   |-- src/views/
|   |-- src/services/
|   |-- src/router/
|   |-- public/
|   |-- package.json
|   |-- vite.config.js
|
|-- .gitignore
|-- README.md
```

## 7. Installation and Setup

### Prerequisites

- JDK 17 or compatible newer version
- Compatible Node.js version
- npm
- Git

### Clone the Repository

```bash
git clone https://github.com/roohani02/StudyShift-Balance.git
cd StudyShift-Balance
```

### Start the Backend

Open a terminal in the backend folder.

```powershell
cd studyshift-balance
.\mvnw.cmd spring-boot:run
```

Backend URL:

http://localhost:8080

Alternatively, import the backend as an existing Maven project into Eclipse and run StudyshiftBalanceApplication.java.

### Start the Frontend

Open a separate terminal in the frontend folder.

```bash
npm ci
npm run dev
```

Application URL:

http://localhost:5173

Both servers must be running for the application to function.

## 8. Using the Application

1. Register a new student account.
2. Log in using the registered credentials.
3. Add classes and work shifts.
4. Create assignments and examinations.
5. Assign academic task priorities.
6. View responsibilities in the combined calendar.
7. Review schedule conflict warnings.
8. Calculate workload for a selected date range.
9. View upcoming responsibilities on the dashboard.
10. Log out securely.

The local database is excluded from the repository. New users must register and create their own scheduling records.

## 9. Workload Calculation

| Responsibility | Workload Points |
|---|---|
| Classes | 1 point per scheduled hour |
| Work Shifts | 1 point per scheduled hour |
| Assignments | 3 points per assignment |
| Examinations | 1 point per scheduled hour + 2 points per exam |

### Weekly Workload Levels

| Level | Score |
|---|---|
| LOW | Below 15 points |
| MODERATE | 15 to below 30 points |
| HIGH | 30 points or above |

Thresholds are adjusted according to the selected date range.

## 10. Security Features

- BCrypt password hashing
- Session-based authentication
- CSRF protection for protected modifying requests
- Protected frontend routes
- Backend authorization
- Student-specific data access
- Input validation
- Duplicate email prevention
- Logout and session invalidation

## 11. Testing and Verification

The application underwent manual functional, integration and selected security testing.

| Test | Result |
|---|---|
| Student registration | Passed |
| Login and logout | Passed |
| Duplicate email validation | Passed |
| Class CRUD operations | Passed |
| Work shift CRUD operations | Passed |
| Academic task CRUD operations | Passed |
| Priority management | Passed |
| Calendar navigation and filtering | Passed |
| Conflict detection and resolution | Passed |
| Workload calculation | Passed |
| Student-specific privacy | Passed |
| Unauthorized record modification tests | Passed |
| Unauthorized record deletion tests | Passed |
| Empty CSRF token rejection | Passed |
| Frontend production build | Passed |
| Backend Maven packaging | Passed |

## 12. Build Verification

### Frontend

```bash
npm run build
```

### Backend

```powershell
.\mvnw.cmd clean package
```

Both builds were completed successfully during development.

## 13. Limitations and Future Enhancements

- Overnight work shifts are not currently supported.
- Examination conflict detection requires both start and end times.
- Workload scores are estimates for planning purposes.
- Production deployment requires additional hosting configuration.
- Additional automated testing and security hardening could be implemented.

Future enhancements may include:

- Recurring schedules
- Deadline reminders
- Mobile application integration
- Cloud database integration
- Advanced workload analytics

## 14. Conclusion

StudyShift Balance provides an integrated solution for managing academic and part-time work responsibilities.

By combining scheduling, academic task prioritization, conflict detection and workload analysis, the application helps students organize their commitments and make informed scheduling decisions.

---

Developed by Roohani for CSIS 3275 - Software Engineering, Douglas College, Fall 2026.