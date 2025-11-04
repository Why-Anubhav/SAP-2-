# Spring DI demo (Java-based configuration)

This is a minimal Spring application demonstrating Dependency Injection (DI) using Java-based configuration (no XML).

What it contains
- `Course` — a simple class representing a course.
- `Student` — depends on `Course` and has a `study()` method.
- `AppConfig` — annotated with `@Configuration` and exposes `@Bean` methods for both `Course` and `Student`.
- `MainApp` — initializes `AnnotationConfigApplicationContext`, retrieves the `Student` bean and calls its methods.

Build & run (Windows PowerShell)

1. Ensure you have Java (11+) and Maven installed and on PATH.
2. From the project root (where `pom.xml` lives) run:

```powershell
mvn clean compile exec:java -Dexec.mainClass="com.example.di.MainApp"
```

You should see console output showing the Student bean and that its Course dependency was injected by Spring.

Notes
- This project uses `spring-context` and Java-based configuration instead of XML.
- `AppConfig` explicitly constructs `Course` and passes it into `Student` via a `@Bean` method, which demonstrates constructor injection wired by Spring.
