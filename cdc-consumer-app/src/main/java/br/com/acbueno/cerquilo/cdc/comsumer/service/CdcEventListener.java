package br.com.acbueno.cerquilo.cdc.comsumer.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class CdcEventListener {

	private final ObjectMapper objectMapper = new ObjectMapper();
	private static final String TOPIC_NAME = "fullstack-demo-server.public.customers";

	@KafkaListener(topics = TOPIC_NAME, groupId = "cdc-consumer-group")
	public void handleCdcEvent(String eventMessage) {
		try {
			JsonNode rootNode = objectMapper.readTree(eventMessage);
			JsonNode payload = rootNode.get("payload");

			if (payload == null)
				return;

			String operation = payload.get("op").asText(); // 'c', 'u', 'd'

			System.out.println("\n========================================");
			System.out.println(">>> CONSUMER: Evento CDC Recebido: " + operation.toUpperCase());

			JsonNode targetData = (operation.equals("c") || operation.equals("u")) ? payload.get("after")
					: payload.get("before");
			if (targetData != null) {
				System.out.println("  Registro Afetado:");
				System.out.println("    ID: " + targetData.get("id").asText());
				System.out.println("    Nome: " + targetData.get("name").asText());
				System.out.println("    Email: " + targetData.get("email").asText());

				String status = switch (operation) {
				case "c" -> "NOVO CLIENTE CRIADO.";
				case "u" -> "CLIENTE ATUALIZADO.";
				case "d" -> "CLIENTE DELETADO.";
				default -> "OPERAÇÃO DESCONHECIDA.";
				};
				System.out.println("  Status: " + status);

			}
		} catch (Exception e) {
			System.err.println("Erro ao processar evento Kafka: " + e.getMessage());
		}
	}

}
