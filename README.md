# Uppgift 3 – Integrationstester mot FakeStore API

> *Denna README är AI-genererad från github copilot*

## Beskrivning

Det här projektet innehåller integrationstester mot det öppna REST-API:et [FakeStore API](https://fakestoreapi.com). Testerna verifierar att API:et svarar korrekt och returnerar förväntad data.

## Tekniker

- **Java 21**
- **JUnit Jupiter 5.10.2**
- **Jackson Databind 2.17.2**
- **Maven 3.9+**

## Köra testerna

Se till att `JAVA_HOME` pekar på JDK 21, sedan:

```bash
mvn clean test
```

## CI/CD

Testerna körs automatiskt via GitHub Actions vid varje push.
