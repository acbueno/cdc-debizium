package br.com.acbueno.cerquilo.cdc.comsumer;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class CdcConsumerAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(CdcConsumerAppApplication.class, args);
	}
	
	@Bean
    public CommandLineRunner checkKafkaConfig(Environment env) {
        return args -> {
            System.out.println("=== KAFKA CONFIG ===");
            System.out.println("Bootstrap: " + env.getProperty("spring.kafka.bootstrap-servers"));
            System.out.println("Group ID: " + env.getProperty("spring.kafka.consumer.group-id"));
            System.out.println("====================");
        };
    }

}
