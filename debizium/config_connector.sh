#!/bin/bash
echo "=== SOLUÇÃO DEFINITIVA DEBEZIUM ==="

echo "1. Deletando connectors antigos..."
curl -X DELETE http://localhost:8083/connectors/postgres-connector 2>/dev/null || true
curl -X DELETE http://localhost:8083/connectors/inventory-connector 2>/dev/null || true
curl -X DELETE http://localhost:8083/connectors/pg-cdc-connector 2>/dev/null || true
curl -X DELETE http://localhost:8083/connectors/postgres-cdc-connector 2>/dev/null || true
curl -X DELETE http://localhost:8083/connectors/debezium-postgres-connector 2>/dev/null || true

echo "2. Configurando PostgreSQL..."
docker exec postgres psql -U postgres -d inventory -c "SELECT pg_create_logical_replication_slot('debezium_slot', 'pgoutput');" 2>/dev/null || echo "Slot já existe"
docker exec postgres psql -U postgres -d inventory -c "CREATE PUBLICATION dbz_publication FOR TABLE public.customers;" 2>/dev/null || echo "Publicação já existe"

echo "3. Criando novo connector..."
curl -X POST -H "Content-Type: application/json" \
  http://localhost:8083/connectors/ \
  -d '{
    "name": "debezium-postgres-connector",
    "config": {
      "connector.class": "io.debezium.connector.postgresql.PostgresConnector",
      "database.hostname": "postgres",
      "database.port": "5432",
      "database.user": "postgres",
      "database.password": "postgres",
      "database.dbname": "inventory",
      "topic.prefix": "fullstack-demo-server",
      "table.include.list": "public.customers",
      "plugin.name": "pgoutput",
      "slot.name": "debezium_slot", 
      "publication.name": "dbz_publication",
      "snapshot.mode": "initial"
    }
  }'

echo "4. Aguardando 25 segundos para inicialização completa..."
sleep 25

echo "5. Status final:"
curl -s http://localhost:8083/connectors/debezium-postgres-connector/status | jq '{connector_state: .connector.state, task_state: .tasks[0].state}'

echo "6. Tópicos criados:"
docker exec kafka kafka-topics --bootstrap-server kafka:9092 --list

echo "7. Logs do Connect:"
docker logs connect --tail 10
