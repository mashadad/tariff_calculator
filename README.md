# Tariff Calculator

A microservice that calculates the cost of cargo delivery. The price depends on
the weight and the volume of the packages in the shipment and on the distance
between the departure and destination points.

## Technologies

- Java 17
- Spring Boot 3
- Maven 3
- JUnit 5, AssertJ, Mockito
- JaCoCo (test coverage)
- Checkstyle (Google Java Style)
- Swagger (springdoc-openapi)

## API

### Calculate the delivery price

`POST /api/v1/calculate/`

Request:

```json
{
  "packages": [
    {
      "weight": 4564,
      "length": 345,
      "width": 589,
      "height": 234
    }
  ],
  "currencyCode": "RUB",
  "departure": {
    "latitude": 55.446008,
    "longitude": 65.339151
  },
  "destination": {
    "latitude": 55.027532,
    "longitude": 73.398660
  }
}
```

| Field | Description | Constraints |
|-------|-------------|-------------|
| `packages` | Packages of the shipment | At least one package |
| `packages[].weight` | Package weight, grams | Required, 0 to 150 000 |
| `packages[].length`, `width`, `height` | Package dimensions, millimeters | Required, 0 to 1500 |
| `currencyCode` | Three-letter currency code | Required, must be in the list of available currencies |
| `departure`, `destination` | Coordinates of the departure and destination points | Required |
| `latitude` | Latitude, degrees | Required, 45 to 65 (configurable) |
| `longitude` | Longitude, degrees | Required, 30 to 96 (configurable) |

Response:

```json
{
  "totalPrice": 2081.01,
  "minimalPrice": 350,
  "currencyCode": "RUB"
}
```

An invalid request returns HTTP 400 with an error description:

```json
{
  "status": "error",
  "message": "Package length cannot be longer than 1500 mm!"
}
```

### Pricing rules

1. **Price by weight.** The total weight of all packages in kilograms is multiplied
   by the cost of one kilogram.
2. **Price by volume.** Each package dimension is rounded up to a multiple of 50 mm
   (for example, 345 × 589 × 234 mm becomes 350 × 600 × 250 mm). The volume of each
   package is calculated in cubic meters with four decimal places
   (350 × 600 × 250 / 1 000 000 000 = 0.0525 m³). The total volume is multiplied by
   the cost of one cubic meter.
3. **Base price.** The higher of the weight and volume prices, but not less than the
   minimal price.
4. **Distance.** The great-circle distance between the points is calculated with the
   haversine formula modified for antipodes. The base price is charged for every
   450 km, but not for less than 450 km:
   `price = base price × distance / 450`, if the distance is longer than 450 km.
5. The result is rounded up to 1 kopeck.

| Base price | Distance | Delivery price |
|------------|----------|----------------|
| 345 | 500 km | 500 / 450 × 345 = 383.333… → **383.34** |
| 788.23 | 200 km | 200 < 450, base price → **788.23** |

## Configuration

All rates and limits are set in
[application.yml](app/src/main/resources/application.yml) and can be changed
without recompiling the code:

```yaml
currency:
  available:
    - "RUB"
cost:
  rub:
    perKg: 400            # cost of 1 kg
    perCubicMeter: 30000  # cost of 1 m³
    minimal: 350          # minimal delivery price
coordinates:
  latitude:
    min: 45
    max: 65
  longitude:
    min: 30
    max: 96
```

## Running locally

### Requirements

JDK 17 or newer.

### From IntelliJ IDEA

Open the project and wait for indexing to finish. Create a run configuration or run
the `main` method of
[app/src/main/java/ru/fastdelivery/Main.java](app/src/main/java/ru/fastdelivery/Main.java).

### Using Docker

Build the project:

```shell
./mvnw clean package
```

Build the image:

```shell
docker build -t ru.fastdelivery:latest .
```

Run the container:

```shell
docker run -p 8081:8080 ru.fastdelivery:latest
```

### Using the JAR

Build the project:

```shell
./mvnw clean package
```

Run the JAR file:

```shell
java -jar app/target/app-1.0-SNAPSHOT.jar
```

## Testing

Run the tests with the Maven Wrapper. The code style check (Checkstyle) and the
coverage report (JaCoCo) run in the same phase.

Linux/macOS:

```shell
./mvnw clean test
```

Windows:

```shell
./mvnw.cmd clean test
```

Reports:

- Checkstyle: [target/site/checkstyle-aggregate.html](target/site/checkstyle-aggregate.html)
- Test coverage: `<module>/target/site/jacoco/index.html`

## Swagger

When the application is running, you can send requests from the Swagger UI:

http://localhost:8080/swagger-ui/index.html

## Project structure

The application follows Clean Architecture and is split into Maven modules,
each responsible for its own area:

- [app](app) — the application entry point, bean wiring and reading values from
  [application.yml](app/src/main/resources/application.yml).
- [domain](domain) — business objects and rules: package, weight, dimensions,
  volume, geographic point, distance, currency, price. Each object validates itself
  when created. The module does not depend on Spring Boot or on other modules.
- [useCase](useCase) — business processes that use domain objects: price
  calculation by weight, by volume and by distance. The module depends only on
  `domain` and does not depend on Spring Boot.
- [web](web) — controllers and request/response DTOs. The only module that talks
  to the outside world. Depends on Spring Boot, `domain` and `useCase`.

> [!NOTE]
> Dependencies between modules must not be changed.