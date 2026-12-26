# Campus Parking Management System

A Java 17 + Spring Boot Maven project covering the Set 2 parking assessment.

## Requirements
- JDK 17 or later
- Maven 3.6+
- Eclipse / IntelliJ IDEA (optional)

## Import into Eclipse
1. Extract `campus-parking-maven.zip`.
2. Open Eclipse.
3. Select **File → Import → Maven → Existing Maven Projects**.
4. Browse to the extracted `campus-parking` folder.
5. Select `pom.xml`, then click **Finish**.
6. Wait for Maven dependencies to download.

## Run the application
Run `ParkingApplication.java` as **Java Application** or use:

```bash
mvn spring-boot:run
```

## API examples

Successful request:
`GET http://localhost:8080/parking/zones/1/availability`

Response:
```json
{
  "zoneId": 1,
  "total": 100,
  "free": 40
}
```

Missing zone:
`GET http://localhost:8080/parking/zones/99/availability` → 404

Invalid zone:
`GET http://localhost:8080/parking/zones/0/availability` → 400

Malformed ID:
`GET http://localhost:8080/parking/zones/abc/availability` → 400

## C01 free slots example

`ParkingUtil.freeSpots(6, List.of(1, 3, 3, 5))` returns `[2, 4, 6]`.

## Run tests

```bash
mvn test
```

## Assessment mapping
- C01: `util/ParkingUtil.java` and `ParkingUtilTest.java`
- C02: `controller/ParkingController.java`, service interface/implementation, and DTO
- C03: `sql/schema-and-query.sql`

Note: The REST API uses sample in-memory data so it can run immediately without configuring PostgreSQL. The SQL file separately contains the PostgreSQL-compatible schema, query, and index requested in C03.
