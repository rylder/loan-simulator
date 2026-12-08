# 💸 Loan Simulator — Spring Boot + Kotlin

Project for the Tech Talk **"You already know Spring Boot (you just didn't know it yet)"**.
It's a mini BFF that simulates loans with Price amortization, built by and for Android devs.

**Stack:** Kotlin 2.2 · Spring Boot 4.1 · Spring Data JPA · H2 (in-memory) · springdoc (Swagger) · Actuator

---

## 🚀 Run with one command (Docker, no JDK needed)

```bash
docker compose up --build
```

To start with the promo rate:

```bash
PROFILE=promo docker compose up --build
```

Open **http://localhost:8080**. Treat Docker as a black box for now: we'll open it up in a future session. 😉

## 🛠️ Run with Gradle (if you want to tinker with the code)

Requirement: **JDK 21**. You can open the project in IntelliJ or in Android Studio itself.

```bash
./gradlew bootRun                                          # regular rate
./gradlew bootRun --args='--spring.profiles.active=promo'  # promo rate
./gradlew test                                             # tests
```

> ⚠️ **Corporate machine:** if the build hangs while downloading dependencies, it's the network proxy.
> Use Docker instead, or run it from a personal machine.

---

## 🗂️ Project structure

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

## 🧭 Talk checkpoints

Fell behind? Run `git checkout cp-N` and catch up.

| Tag | What it has | Android equivalent |
|---|---|---|
| `cp-0` | Project generated at start.spring.io | New project in Android Studio |
| `cp-1` | `GET /hello` with a data class turned into JSON | The other side of a Retrofit `@GET` |
| `cp-2` | `POST /simulations`, validation, `@Service`, per-profile config | UseCase + Koin + flavors/BuildConfig |
| `cp-3` | Persistence with Spring Data JPA + H2 | Room (`@Entity` + `@Dao`) |
| `cp-4` | Swagger, Actuator, live screen, Docker | — 🎁 |

## 🔌 Endpoints

| Method | Path | Description |
|---|---|---|
| GET | `/` | Live screen: form + simulation feed |
| GET | `/hello?name=Rylder` | Hello world |
| POST | `/simulations` | Creates a simulation |
| GET | `/simulations` | Latest 10 simulations |
| GET | `/simulations?minTerm=24` | Filters by term (query generated from the method name) |
| GET | `/simulations/{id}` | Finds by id (404 if it doesn't exist) |
| GET | `/simulations/conditions` | Current rate and limit |
| GET | `/swagger` | Swagger UI |
| GET | `/actuator/health` | Health check |

```bash
curl -X POST localhost:8080/simulations \
  -H 'Content-Type: application/json' \
  -d '{"nickname":"Compose dev","requestedAmount":10000,"termMonths":24}'
```

## 📡 Live participation (remote)

To let people simulate on your instance during the call, expose localhost with a temporary tunnel:

```bash
cloudflared tunnel --url http://localhost:8080
```

Then paste the `https://….trycloudflare.com` URL in the chat. **Check first whether company policy allows tunnels.**
If it doesn't, run it from your personal machine or keep it to an on-screen demo.

---

## 🎯 Post-talk challenge

1. Create `DELETE /simulations/{id}`.
2. Add a `cpf` field with validation. (Hint: `@field:Pattern`.)
3. Swap Jackson for `kotlinx.serialization`, the same library the app uses (`spring-boot-starter-kotlin-serialization`).
4. Turn an endpoint into a `suspend fun`: Spring MVC supports coroutines.
