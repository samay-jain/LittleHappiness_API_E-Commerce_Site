package com.endava.littlehappiness.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Getter;

@Component
@Getter
class ConfigurationProperties {

	@Value("${configs.cors.origin}")
	private String url;

	@Value("${configs.cors.methods}")
	private String restMethods;

	@Value("${configs.cors.contentType}")
	private String contentType;

	@Value("${configs.cors.authorization}")
	private String authorization;

	@Value("${roles.all.loginRoute}")
	private String loginRoute;

	@Value("${roles.all.registrationRoute}")
	private String registrationRoute;

	@Value("${roles.all.categoryRoute}")
	private String categoryRoute;

	@Value("${roles.all.productRoute}")
	private String productRoute;
	
	@Value("${bcryptPasswordEncoder.strength}")
	private int bcryptPasswordEncoderStrength;
	
	@Value("${argon2Configs.saltLength}")
	private int saltLength;
	
	@Value("${argon2Configs.hashLength}")
	private int hashLength;
	
	@Value("${argon2Configs.parallelism}")
	private int parallelism;
	
	@Value("${argon2Configs.memoryCostMin}")
	private int memoryCostMin;
	
	@Value("${argon2Configs.memoryCostMax}")
	private int memoryCostMax;
	
	@Value("${argon2Configs.iterations}")
	private int iterations;
}
