# MathUtils – Maven CI/CD Project

A Maven project demonstrating **SLF4J/Logback** logging, **JUnit 5** unit testing, and **GitHub Actions** CI/CD automation.

---

## 📁 Project Structure

```
mathutils-project/
├── .github/
│   └── workflows/
│       ├── ci.yml                  ← Main CI workflow (push + PR)
│       └── ci-broken-demo.yml      ← Intentional failure demo
├── src/
│   ├── main/
│   │   ├── java/com/example/
│   │   │   ├── MathUtils.java      ← Business logic + SLF4J logging
│   │   │   └── Main.java           ← Demo entry point
│   │   └── resources/
│   │       └── logback.xml         ← Logback configuration
│   └── test/
│       └── java/com/example/
│           └── MathUtilsTest.java  ← JUnit 5 unit tests
└── pom.xml                         ← Maven build descriptor
```

---

## 🚀 Running Locally

```bash
# Compile + run tests + package JAR
mvn verify

# Run only tests
mvn test

# Run the application
java -jar target/mathutils-1.0.0.jar
```

---

## 🔁 CI/CD Workflow (`ci.yml`)

| Trigger        | Action                                              |
|----------------|-----------------------------------------------------|
| `push` (any branch) | Compile → Test → Package → Upload JAR artifact |
| `pull_request` | Same pipeline, required to pass before merge        |

### Matrix strategy
The workflow runs against **JDK 11** and **JDK 17** in parallel (`fail-fast: false`).

### Artifacts stored after each run
| Artifact name                        | Content                        | Retention |
|--------------------------------------|--------------------------------|-----------|
| `mathutils-jar-jdk11`                | `target/mathutils-1.0.0.jar`   | 7 days    |
| `mathutils-jar-jdk17`                | `target/mathutils-1.0.0.jar`   | 7 days    |
| `surefire-reports-jdk11`             | HTML + XML test reports        | 7 days    |
| `surefire-reports-jdk17`             | HTML + XML test reports        | 7 days    |

---

## 🐛 Debugging Broken Builds with GitHub Actions Logs

### Demo 1 – Typo in Maven goal (`ci-broken-demo.yml`)

**Branch:** `demo/broken-build`

**Failure log excerpt:**
```
Run mvn -B pakage
[ERROR] Unknown lifecycle phase "pakage". You must specify a valid lifecycle
phase or a goal in the format <plugin-prefix>:<goal> or
<plugin-group-id>:<plugin-artifact-id>[:<plugin-version>]:<goal>.
```

**Fix:** Change `pakage` → `package` in the workflow step.

---

### Demo 2 – Failing unit test

To simulate a test failure, temporarily change `MathUtils.java`:

```java
// BROKEN: wrong return value
public static int max(int a, int b) {
    return b; // ← always returns b regardless of comparison
}
```

**Failure log excerpt:**
```
[ERROR] Tests run: 6, Failures: 2, Errors: 0, Skipped: 0

[ERROR] MathUtilsTest.testMax_firstLarger  <<<  FAILURE!
expected: <10> but was: <3>

[ERROR] MathUtilsTest.testMax_negativeNumbers  <<<  FAILURE!
expected: <-2> but was: <-9>
```

**Fix:** Restore the correct `if (a >= b) return a; return b;` logic.

---

## 📊 Logging

Logback is configured with two appenders:

| Appender | Destination         | Log level |
|----------|---------------------|-----------|
| CONSOLE  | Standard output     | DEBUG (com.example), INFO (root) |
| FILE     | `logs/mathutils.log`| Same as console, rolling daily   |

Sample log output:
```
2024-01-15 10:23:45 [main] DEBUG com.example.MathUtils - max() called with a=42, b=17
2024-01-15 10:23:45 [main] INFO  com.example.MathUtils - max(42, 17) = 42
2024-01-15 10:23:45 [main] DEBUG com.example.MathUtils - divide() called with a=100, b=4
2024-01-15 10:23:45 [main] INFO  com.example.MathUtils - divide(100, 4) = 25
2024-01-15 10:23:45 [main] ERROR com.example.MathUtils - Division by zero attempted: divide(10, 0)
```
