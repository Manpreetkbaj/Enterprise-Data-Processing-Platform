# System Design

## Goal
Design an enterprise platform supporting both high-volume batch ETL and near-real-time streaming ingestion.

## Key decisions
- Spring Batch for restartable file processing with checkpoints.
- Kafka for asynchronous streaming ingestion and replay.
- PostgreSQL as operational store.
- Snowflake-style fact/dimension model for analytics.
- Rejected-record table for bad-data isolation.
- Idempotency using business-key uniqueness.
- Validation before transformation.
- Separate operational and analytical workloads.

## Scaling
Batch jobs scale by partitioning files or ranges. Kafka scales by partitions and consumer groups.
PostgreSQL remains the operational system of record while analytical history is exported to Snowflake.

## Failure handling
- Invalid rows: reject store
- Duplicate records: idempotent success
- Kafka transient errors: retry/DLQ in production
- Batch failure: restart from checkpoint
- Warehouse load: staged loads + merge

## Production extensions
Schema Registry, Avro, Debezium CDC, Snowpipe, S3/GCS landing zones, OpenTelemetry, Terraform and Kubernetes.
