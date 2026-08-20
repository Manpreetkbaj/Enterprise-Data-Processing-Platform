# Enterprise Data Processing Platform

Production-style Java 21 data engineering project combining **Spring Batch + Kafka + PostgreSQL + Snowflake-ready SQL patterns**.

## What it demonstrates

- Batch ingestion of CSV transaction files
- Streaming ingestion through Kafka
- Validation and rejection handling
- Transformation and normalization
- Idempotent upserts
- Reconciliation metrics
- Data-quality endpoints
- Spring Batch jobs and listeners
- Kafka consumers
- PostgreSQL persistence
- Snowflake-style dimensional export SQL
- Docker Compose
- Unit tests
- GitHub Actions CI
- Detailed system design

## Architecture

```text
Batch Files ---> Spring Batch ---> Validation ---> Transform ---> PostgreSQL
                                      |
                                      +----> Reject Store

Kafka Topic ---> Streaming Consumer -> Validation -> Transform -> PostgreSQL

PostgreSQL ---> Reconciliation / Quality API
                     ---> Snowflake-ready export SQL
```

See `SYSTEM_DESIGN.md` and `docs/data-model.md`.
