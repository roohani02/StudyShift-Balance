\# StudyShift Balance



\## Academic and Part-Time Work Management System



\*\*Course:\*\* CSIS 3275 – Software Engineering  

\*\*Institution:\*\* Douglas College  

\*\*Semester:\*\* Fall 2026  

\*\*Developed by:\*\* Roohani



\## 1. Project Overview



StudyShift Balance is a full-stack web application designed to help students manage their academic responsibilities and part-time work commitments through a centralized platform.



The application allows students to organize classes, work shifts, assignments and examinations, identify scheduling conflicts, prioritize academic tasks and analyze their workload.



\## 2. Project Objectives



\- Simplify academic and work schedule management.

\- Help students identify overlapping responsibilities.

\- Improve academic task organization and prioritization.

\- Provide workload analysis for selected date ranges.

\- Maintain secure and student-specific access to personal information.



\## 3. Application Features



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



\## 4. Technologies Used



\### Frontend



\- Vue.js

\- JavaScript

\- HTML5

\- CSS3

\- Vue Router

\- Axios

\- Vite



\### Backend



\- Java

\- Spring Boot

\- Spring Security

\- Spring Data JPA

\- REST APIs

\- Maven

\- Jakarta Bean Validation



\### Database



\- H2 persistent relational database



\### Development Tools



\- Eclipse IDE

\- Visual Studio Code

\- Windows PowerShell

\- Git and GitHub

\- Google Chrome Developer Tools



\## 5. System Architecture



The application follows a layered full-stack architecture.



The Vue.js frontend communicates with Spring Boot REST APIs through a Vite development proxy. The backend contains controllers, services, repositories, entities and data transfer objects. Spring Data JPA manages communication with the H2 database.



\## 6. Project Structure



\- studyshift-balance/ — Spring Boot backend

&#x20; - src/main/java/ — Java source code

&#x20; - src/main/resources/ — Application configuration

&#x20; - src/test/ — Backend tests

&#x20; - pom.xml — Maven dependencies and configuration

\- studyshift-frontend/ — Vue.js frontend

&#x20; - src/components/ — Reusable components

&#x20; - src/views/ — Application pages

&#x20; - src/services/ — API communication

&#x20; - src/router/ — Application navigation

&#x20; - public/ — Public assets

&#x20; - package.json — Frontend dependencies

&#x20; - vite.config.js — Vite configuration

\- README.md — Project documentation

\- .gitignore — Git exclusion rules



\## 7. Installation and Setup



\### Prerequisites



\- JDK 17 or compatible newer version

\- Node.js compatible with the project's Vite version

\- npm

\- Git

\- Eclipse IDE or another Java development environment

\- Visual Studio Code



\### Start the Backend



Open a terminal inside the studyshift-balance directory.



For Windows, run:



&#x20;   .\\mvnw.cmd spring-boot:run



The backend runs at:



&#x20;   http://localhost:8080



Alternatively, import the backend as an existing Maven project into Eclipse and run StudyshiftBalanceApplication.java.



\### Start the Frontend



Open a separate terminal inside the studyshift-frontend directory.



Install dependencies:



&#x20;   npm ci



Start the development server:



&#x20;   npm run dev



Open the application in a web browser:



&#x20;   http://localhost:5173



Both the frontend and backend must be running for the application to function.



\## 8. Using the Application



1\. Open the application in a web browser.

2\. Create a student account.

3\. Log in using the registered credentials.

4\. Add classes, work shifts, assignments and examinations.

5\. View responsibilities through the combined calendar.

6\. Review schedule conflict warnings.

7\. Analyze workload for a selected date range.

8\. Review upcoming responsibilities through the dashboard.

9\. Log out securely.



The local database is excluded from the repository. New users must register and create their own sample scheduling records.



\## 9. Workload Calculation



The application estimates workload using the following scoring model:



| Responsibility | Points |

|---|---|

| Classes | 1 point per scheduled hour |

| Work shifts | 1 point per scheduled hour |

| Assignments | 3 points per assignment |

| Examinations | 1 point per scheduled hour plus 2 points per exam |



Weekly workload classifications:



\- LOW: Below 15 points

\- MODERATE: 15 to below 30 points

\- HIGH: 30 points or above



Thresholds are adjusted according to the selected date range.



\## 10. Security Features



\- BCrypt password hashing

\- Session-based authentication

\- CSRF protection for protected data-modifying requests

\- Protected frontend routes

\- Backend authorization

\- Student-specific data access

\- Input validation

\- Duplicate email prevention

\- Secure logout and session invalidation



\## 11. Testing



The application underwent manual functional, integration and selected security tests, including:



\- Student registration and authentication

\- Duplicate email validation

\- Class schedule CRUD operations

\- Work shift CRUD operations

\- Academic task CRUD operations

\- Priority updates and filtering

\- Invalid timing validation

\- Automatic conflict detection and resolution

\- Calendar navigation and filtering

\- Low, moderate and high workload calculations

\- Dynamic workload recalculation

\- Student-specific data privacy

\- Unauthorized record modification and deletion

\- Invalid CSRF token rejection

\- Frontend production build

\- Backend Maven packaging



\## 12. Build Verification



Frontend build:



&#x20;   npm run build



Backend build on Windows:



&#x20;   .\\mvnw.cmd clean package



Both builds were completed successfully during project development.



The Vite development proxy supports local development. A separate production hosting configuration would be required for deployment.



\## 13. Current Limitations and Future Enhancements



\- Same-day work shifts and classes are supported; overnight scheduling is not currently supported.

\- Examination conflict detection requires both start and end times.

\- Workload scores are planning estimates rather than scientifically validated stress measurements.

\- Future versions could include recurring schedules, reminders, mobile applications and cloud database integration.

\- Additional automated testing and production security hardening could be implemented.



\## 14. Conclusion



StudyShift Balance provides an integrated solution for managing academic and part-time work responsibilities. By combining scheduling, task prioritization, conflict detection and workload analysis, the application helps students organize their commitments and make informed scheduling decisions.



This application was developed as an academic project for CSIS 3275 – Software Engineering at Douglas College.

