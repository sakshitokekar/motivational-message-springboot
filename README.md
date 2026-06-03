# 🌟 Motivational Message App — Spring Boot + Spring Security

> **Built by [Sakshi Tokekar](https://github.com/sakshitokekar)**

---

## 💡 Why This Project Stands Out

This project may look small — but that's exactly the point.

Most developers copy-paste security configurations without understanding them.
Here, **every line of Spring Security is hand-written and intentional** — from custom login/logout handlers returning HTTP status codes, to session-based authentication protected by CORS policies, to role-based endpoint access control — all wired without any auto-configuration shortcuts.

> This project demonstrates that I understand the *why* behind the framework, not just the *how*.

---

## 🎯 What This Project Demonstrates

- **Spring Security from scratch** — custom `SecurityFilterChain` with form login, logout, and exception handling (no defaults relied upon)
- **Session-based authentication** — cookie/session management with `JSESSIONID`, `invalidateHttpSession`, `deleteCookies`
- **CORS configuration** — manual `CorsFilter` bean with credentialed cross-origin requests (not just `@CrossOrigin`)
- **Layered architecture** — clean separation of Controller → Service layers
- **REST API design** — public vs. protected endpoints with appropriate HTTP status responses (200/401)
- **Vanilla JS frontend** — fetch API with `credentials: "include"` for session-aware requests, client-side validation, and page routing
- **Separation of concerns** — decoupled client (static HTML/CSS/JS) and server (Spring Boot), communicating over HTTP

---

## 🛠️ Tech Stack

| Layer      | Technology                        |
|------------|-----------------------------------|
| Backend    | Java 17, Spring Boot 4.0.5        |
| Security   | Spring Security 6.x               |
| Build Tool | Apache Maven                      |
| Frontend   | HTML5, CSS3, Vanilla JavaScript   |
| API Style  | RESTful (JSON/text responses)     |
| Container  | Docker (multi-stage build)        |
| Server     | Apache Tomcat (embedded)          |

---

## 📁 Project Structure

```
motivational-message-springboot/
├── server/
│   ├── pom.xml
│   └── src/main/
│       ├── java/com/sakshitokekar/MotivationalMessage/
│       │   ├── MotivationalMessageApplication.java   # Entry point
│       │   ├── MotivationalMessageController.java    # REST Controller
│       │   ├── MotivationalMessageService.java       # Business logic
│       │   ├── AuthController.java                   # Auth check endpoint
│       │   ├── SecurityConfig.java                   # Spring Security config
│       │   └── CorsConfig.java                       # CORS configuration
│       └── resources/
│           └── application.properties
├── client/
│   ├── index.html     # Login page
│   ├── home.html      # Dashboard (protected)
│   └── mystyle.css    # Styles
├── Dockerfile
├── .env
├── .env.example
├── .gitignore
└── README.md
```

---

## 🚀 How to Run Locally

### Prerequisites
- Java 17+
- Maven 3.8+
- Python 3 (for the client static server)

### Step 1 — Start the Backend
```bash
cd server
mvn spring-boot:run
```
Backend runs at **http://localhost:8080**

Default credentials (set in `application.properties`):
- Username: `user`
- Password: `password`

### Step 2 — Start the Frontend
```bash
cd client
python -m http.server 5600
```
Open **http://localhost:5600/index.html** in your browser.

---

## 🐳 Docker Instructions

### Build the image
```bash
docker build -t motivational-message-app .
```

### Run the container
```bash
docker run -p 8080:8080 motivational-message-app
```

Then open the `client/` folder in your browser using a static server or Live Server (VS Code extension).

---

## 🔌 REST API Endpoints

| Method | Endpoint   | Auth Required | Description                        |
|--------|------------|---------------|------------------------------------|
| POST   | `/login`   | ❌ No          | Login with username & password     |
| POST   | `/logout`  | ✅ Yes         | Logout and invalidate session      |
| GET    | `/ab`      | ❌ No          | Returns app info (public)          |
| GET    | `/gm`      | ✅ Yes         | Returns a random motivational quote|
| GET    | `/check`   | ✅ Yes         | Returns the logged-in username     |

---

## 🧠 Key Learning Outcomes

1. **Custom Security Filter Chain** — understanding how Spring Security intercepts requests before they reach controllers
2. **Session vs Token auth** — this project uses session cookies; a natural next step is JWT (already conceptually understood by building this first)
3. **CORS in depth** — why `credentials: "include"` requires `allowCredentials(true)` and an explicit origin (not `*`)
4. **HTTP semantics** — custom handlers for 200/401 instead of default redirects, making the API SPA/frontend-friendly
5. **Separation of client and server** — a foundational pattern for every modern web application

---

## 👩‍💻 Author

**Sakshi Tokekar**
GitHub: [@sakshitokekar](https://github.com/sakshitokekar)
