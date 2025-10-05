# Spring Boot + Kafka + USGS Earthquakes

La aplicación descarga el feed público de USGS  
`https://earthquake.usgs.gov/earthquakes/feed/v1.0/summary/all_hour.geojson`,  
publica cada evento en **Apache Kafka** y consume del mismo tópico para mostrar los mensajes por consola.

USGS → Spring Boot (Productor) → Kafka topic: earthquakes → Spring Boot (Consumidor) → Consola



---

## 1) Descripción

- El servicio obtiene periódicamente los eventos de terremotos.
- Cada evento se **serializa en JSON** y se publica en el tópico Kafka configurado.
- Un consumidor en la misma aplicación **lee** del tópico y **registra** los mensajes en la consola.

---

## 2) Requisitos

- **Java 17+** (JDK 17)
- **Maven 3.9+**
- **Docker** y **Docker Compose**
- (Opcional) **Kafdrop** para inspección visual del clúster: `http://localhost:9000`

Comprobación rápida:
```bash
java -version
mvn -v
docker --version
docker compose version
```
## 3) Ejecucion


## 1) Levantar Kafka (y Kafdrop opcional)

docker compose up -d
docker compose ps
### Verificar zookeeper, kafka y kafdrop en estado "Up"

Kafdrop (opcional) quedará en: http://localhost:9000.

## 2) Ejecutar la aplicación

### Opcion 1
mvn spring-boot:run

### Opcion 2
mvn -U clean package
java -jar target/springboot-kafka-earthquakes-0.0.1-SNAPSHOT.jar

## 3) Salida esperada en consola

Se observarán líneas periódicas (según app.fetch.interval-ms) similares a:

[CONSUMED] {"id":"nc75244966","magnitude":0.51,"place":"8 km NW of The Geysers, CA","time_iso":"2025-10-05T05:27:40.950Z","url":"https://earthquake.usgs.gov/earthquakes/eventpage/nc75244966"}


