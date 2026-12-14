<div align="center">

# 💸 Loan Simulator

**A Spring Boot + Kotlin backend built live, step by step, for Android developers.**

*"You already know Spring Boot — you just didn't know it yet."*

![Kotlin](https://img.shields.io/badge/Kotlin-2.2-7F52FF?logo=kotlin&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1-6DB33F?logo=springboot&logoColor=white)
![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-Kotlin%20DSL-02303A?logo=gradle&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-ready-2496ED?logo=docker&logoColor=white)

[Quick start](#-quick-start) · [Checkpoints](#-checkpoints) · [API](#-api) · [Architecture](#-architecture) · [Android app](#-android-client)

</div>

---

## ✨ What is this?

A mini **BFF** that simulates loans with **Price amortization** (fixed installments). It was written during a *Chapter* talk to show Android devs that the backend uses the same ideas they already know: dependency injection, annotations, data classes, layers and tests.

Every step of the live coding is a **git tag**, so you can replay the talk at your own pace.

| | |
|---|---|
| 🧮 **Price amortization** | `PMT = PV · i · (1 + i)^n / ((1 + i)^n − 1)` with `BigDecimal` |
| ✅ **Validation** | Bean Validation on request DTOs, errors as RFC 7807 `ProblemDetail` |
| 🗄️ **Persistence** | Spring Data JPA + H2 in memory, queries derived from method names |
| 🎛️ **Profiles** | `promo` profile drops the monthly rate without touching code |
| 📖 **Docs & health** | Swagger UI and Actuator out of the box |
| 📺 **Live screen** | A static page with a form and a live feed of simulations |

## 🚀 Quick start

### With Docker (no JDK needed)

```bash
docker compose up --build
```

Promo rate:

```bash
PROFILE=promo docker compose up --build
```

### With Gradle

Requires **JDK 21**.

```bash
./gradlew bootRun
./gradlew bootRun --args='--spring.profiles.active=promo'
./gradlew test
```

Then open:

| URL | What |
|---|---|
| http://localhost:8080 | 📺 Live screen (form + feed) |
| http://localhost:8080/swagger | 📖 Swagger UI |
| http://localhost:8080/actuator/health | 💚 Health check |

## 🧭 Checkpoints

Each tag is one step of the talk. Fell behind? `git checkout cp-N`.

| Tag | Step | Android equivalent |
|---|---|---|
| [`cp-0`](../../tree/cp-0) | Project generated at [start.spring.io](https://start.spring.io) | *New Project* in Android Studio |
| [`cp-1`](../../tree/cp-1) | `GET /hello` returning a DTO as JSON | The other side of a Retrofit `@GET` |
| [`cp-2`](../../tree/cp-2) | `POST /simulations`, validation, `@Service`, profiles | UseCase + Koin + flavors |
| [`cp-3`](../../tree/cp-3) | Spring Data JPA + H2 | Room (`@Entity` + `@Dao`) |
| [`cp-4`](../../tree/cp-4) | Swagger, Actuator, live screen, Docker | 🎁 |

## 🔌 API

| Method | Path | Description |
|---|---|---|
| `GET` | `/hello?name=Rylder` | Hello world |
| `POST` | `/simulations` | Creates a simulation |
| `GET` | `/simulations` | Latest 10 simulations |
| `GET` | `/simulations?minTerm=24` | Filter by minimum term (derived query) |
| `GET` | `/simulations/{id}` | Find by id (`404` if missing) |
| `GET` | `/simulations/conditions` | Current monthly rate and amount limit |

<details>
<summary><b>Example</b></summary>

```bash
curl -X POST localhost:8080/simulations \
  -H 'Content-Type: application/json' \
  -d '{"nickname":"Compose dev","requestedAmount":10000,"termMonths":24}'
```

```json
{
  "id": 1,
  "nickname": "Compose dev",
  "requestedAmount": 10000,
  "termMonths": 24,
  "monthlyRate": 0.0189,
  "installment": 522.15,
  "totalAmount": 12531.60,
  "createdAt": "2026-12-14T15:00:00Z"
}
```

| Status | When |
|---|---|
| `201` | Simulation created |
| `400` | Invalid input (amount below R$ 500, term outside 6–60 months) |
| `422` | Amount above the configured limit |

</details>

## 🧱 Architecture

```mermaid
flowchart LR
    App["📱 Android app<br/>(Retrofit)"] -- "HTTP + JSON" --> C
    subgraph Backend["Spring Boot"]
        C["SimulationController<br/>@RestController"] --> S["SimulationService<br/>@Service"]
        S --> P["PriceCalculator<br/>@Component"]
        S --> R["SimulationRepository<br/>JpaRepository"]
        R --> DB[("H2")]
        S -. "loan.*" .-> Cfg["LoanProperties<br/>application.yml"]
    end
```

```
br.com.techtalk.loansimulator
├── config       LoanProperties (@ConfigurationProperties)
├── controller   HelloController, SimulationController
├── dto          *RequestDto / *ResponseDto
├── entity       Simulation (JPA)
├── exception    BusinessException + GlobalExceptionHandler
├── mapper       Entity → DTO extensions
├── repository   SimulationRepository (Spring Data JPA)
└── service      SimulationService, PriceCalculator
```

### Android ↔ Spring cheat sheet

| On Android | In Spring Boot |
|---|---|
| Koin `single { }` / Hilt `@Inject` | `@Component` / `@Service` + constructor |
| Retrofit `@GET` interface | `@GetMapping` in a `@RestController` |
| Room `@Entity` + `@Dao` | JPA `@Entity` + `JpaRepository` |
| Flavors + `BuildConfig` | Profiles + `application.yml` |
| OkHttp interceptor | `Filter` / `@RestControllerAdvice` |
| JUnit + MockK | JUnit + MockK |

## 📱 Android client

The same contract, consumed by a Jetpack Compose + MVI app: **[rylder/loan-simulator-android](https://github.com/rylder/loan-simulator-android)**.

## 📡 Live participation

Expose your local instance during a remote session:

```bash
cloudflared tunnel --url http://localhost:8080
```

Share the `https://….trycloudflare.com` URL and watch the live feed fill up. Check your company's policy on tunnels first.

## 🎯 Challenges

- [ ] `DELETE /simulations/{id}`
- [ ] A `cpf` field with validation (`@field:Pattern`)
- [ ] Swap Jackson for `kotlinx.serialization`
- [ ] Turn an endpoint into a `suspend fun`
