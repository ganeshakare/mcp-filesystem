package com.mcp.app;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

import java.util.Arrays;

@SpringBootApplication
public class McpAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(McpAppApplication.class, args);
	}

/*	@Bean
	ApplicationRunner runner(ApplicationContext context) {

		return args -> {

			System.out.println("========== MCP Beans ==========");

			Arrays.stream(context.getBeanDefinitionNames())
					.filter(n -> n.toLowerCase().contains("mcp"))
					.sorted()
					.forEach(System.out::println);

			System.out.println("===============================");
		};
	}*/
}
