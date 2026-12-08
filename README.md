# Wiki Application – BIT235 Assessment 2 (Part A)

**Student:** Zhuang Mingyu (S1580570)
**Unit:** BIT235 – Object Oriented Programming (Java OOP)
**Task:** Wiki Administrator Login and User Authentication

A Spring Boot web application that implements the View and Control parts of an MVC
architecture: a login screen that authenticates a Wiki administrator, plus a session-protected
welcome page. Part A has no database – one acceptable username and password are hard coded in
the service layer.

---

## Login credentials

| Field | Value |
| --- | --- |
| Username | `mingyu` (first name in lower case, as required by the brief) |
| Password | `123` |

The username is compared ignoring surrounding spaces and letter case; the password must match
exactly. Both values are constants at the top of
`src/main/java/com/bit235/wikiapp/service/AuthService.java`.

---

## How to run

```
mvnw.cmd spring-boot:run        (Windows)
./mvnw spring-boot:run          (macOS / Linux)
```

Or run `WikiappApplication.java` from IntelliJ / VS Code, then open <http://127.0.0.1:8080>.

Build and test:

```
mvnw.cmd clean package
mvnw.cmd test
```

---

## Project structure

```
wikiapp
├── pom.xml
├── mvnw / mvnw.cmd
└── src/main
    ├── java/com/bit235/wikiapp
    │   ├── WikiappApplication.java      main class
    │   ├── controller
    │   │   └── LoginController.java     Controller – URL mapping, view selection
    │   ├── service
    │   │   └── AuthService.java         Service – authentication rules
    │   └── model
    │       └── User.java                Model – username and password
    └── resources
        ├── application.properties
        ├── static
        │   ├── css/style.css
        │   └── js/login.js
        └── templates
            ├── login.html               View – login screen
            └── home.html                View – welcome page
```

| Layer | Class | Responsibility |
| --- | --- | --- |
| Model | `User` | Carries the submitted username and password |
| Service | `AuthService` | Validates the credentials against the hard coded account |
| Controller | `LoginController` | Maps requests, calls the service, fills the model, returns a view name |
| View | `login.html`, `home.html` | Thymeleaf templates, no Java logic |

---

## Request flow

| URL | Method | Handler | Result |
| --- | --- | --- | --- |
| `/` | GET | `index()` | 302 redirect to `/login` |
| `/login` | GET | `showLoginPage()` | `login.html` with an empty `User` in the model |
| `/login` | POST | `handleLogin()` | correct: session attribute + 302 to `/home`; wrong: `login.html` with an error message |
| `/home` | GET | `home()` | `home.html` while a user is in the session, otherwise 302 to `/login` |
| `/logout` | GET | `logout()` | invalidates the session, 302 to `/login` |

The success path uses Post/Redirect/Get, so refreshing the welcome page does not resubmit the
password. `/home` performs a simple session check, which is the Part A stand-in for a full
Spring Security configuration.

---

## Tests

`WikiappApplicationTests` covers context start-up and six authentication cases: correct
credentials, case/space insensitive username, wrong password, wrong username and empty or null
input.

---

## References

- Spring Boot reference documentation – <https://docs.spring.io/spring-boot/>
- Spring MVC annotated controllers – <https://docs.spring.io/spring-framework/reference/web/webmvc.html>
- Thymeleaf standard expressions – <https://www.thymeleaf.org/documentation.html>

Written by the student with AI used as a development support tool, as permitted by the
assessment brief.