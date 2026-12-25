# Scala Kafka Data Streams

Ereignisgetriebene Datenverarbeitung mit Scala 3 und Apache Kafka.

## Überblick
Dieses Projekt ist eine Referenzimplementierung für Kafka-basierte Datenpipelines mit
Fokus auf Zustellgarantien, Fehlertoleranz und Betriebsfähigkeit.

Mein Hintergrund liegt in Java, Microservices auf GCP und Live-Zahlungsverarbeitung.
Diese Erfahrung bringe ich hier mit Scala ein, meiner neuesten Sprache.

## Technologien
Scala 3 · Apache Kafka 4.4 (KRaft) · sbt · Docker Compose

## Architektur
    ProducerApp ──> fancy-topic (3 Partitionen) ──> ConsumerApp (consumer-group1)

## Schnellstart
Voraussetzungen: JDK 17+, sbt, Docker

    docker compose up -d
    docker exec kafka /opt/kafka/bin/kafka-topics.sh --bootstrap-server localhost:9092 \
      --create --topic fancy-topic --partitions 3

    # Terminal 1
    sbt "runMain io.github.mbarekdevlab.kafka.consumer.ConsumerApp"
    # Terminal 2
    sbt "runMain io.github.mbarekdevlab.kafka.producer.ProducerApp"

## Designentscheidungen
| Entscheidung | Begründung | Trade-off |
|---|---|---|
| Synchrones Senden | Jede Nachricht ist bestätigt, bevor die nächste folgt | Geringerer Durchsatz |
| Keine automatische Topic-Erstellung | Partitionierung wird bewusst festgelegt | Zusätzlicher Setup-Schritt |
| Shutdown per `wakeup()` | Geordnetes Verlassen der Consumer Group | Eigener Shutdown-Hook |
| Java-DSL für Kafka Streams (geplant) | Scala-Modul seit Kafka 4.3 veraltet (KIP-1244) | Weniger idiomatisches Scala |

## Aktueller Stand und Grenzen
- Lokale Umgebung mit einem Broker ohne Replikation
- Automatisches Offset-Commit

## Roadmap
- [ ] **Qualität:** End-to-End-Tests und CI mit GitHub Actions
- [ ] **Stream Processing:** Validierung, Routing und Dead-Letter-Topic
- [ ] **Zustellgarantien:** Exactly-once-Verarbeitung
- [ ] **Resilienz:** Cluster mit drei Brokern und Ausfalltests
- [ ] **Betrieb:** Schema Registry, Consumer-Lag- und Durchsatz-Monitoring

## Tests
    sbt test
