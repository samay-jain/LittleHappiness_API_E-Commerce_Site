package com.endava.littlehappiness.config;

import org.flywaydb.core.Flyway;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FlywayConfig {
	@Value("${spring.flyway.url}")
	private String dbUrl;

	@Value("${spring.datasource.username}")
	private String dbUser;

	@Value("${spring.datasource.password}")
	private String dbPassword;

	@Value("${spring.datasource.properties.schema}")
	private String schema;

	@Value("${spring.flyway.locations}")
	private String location;

	@Bean
	public Flyway flyway() {
		Flyway flyway = Flyway.configure().dataSource(dbUrl, dbUser, dbPassword).schemas(schema).locations(location)
				.load();

		// This actually runs the migrations
		flyway.migrate();

		return flyway;
	}
}
