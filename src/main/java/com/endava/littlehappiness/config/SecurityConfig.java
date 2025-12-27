package com.endava.littlehappiness.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;

import com.endava.littlehappiness.config.filters.JwtFilter;

import lombok.RequiredArgsConstructor;

/**
 * This class configures the security settings for the application, including
 * authentication, authorization, CORS configuration, and JWT-based
 * authentication. It defines the security filter chain and other security beans
 * such as the authentication manager and provider.
 * 
 * It uses Spring Security to secure the application, allowing only authorized
 * users to access specific routes and configuring JWT authentication for
 * state-less sessions.
 */

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

	private final UserDetailsService userDetailsService;
	private final JwtFilter jwtFilter;
	private final ConfigurationProperties configProps;
	private final PasswordEncoderConfig passwordEncoderConfig;

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		List<String> methodList = List.of(configProps.getRestMethods().split(","));
		List<String> corsOriginUrls = List.of(configProps.getUrl().split(","));
		return http.csrf(AbstractHttpConfigurer::disable).cors(cors -> cors.configurationSource(request -> {
			var corsConfig = new CorsConfiguration();
			corsConfig.setAllowedOrigins(corsOriginUrls);
			corsConfig.setAllowedMethods(methodList);
			corsConfig.setAllowedHeaders(List.of(configProps.getContentType(), configProps.getAuthorization()));
			return corsConfig;
		})).authorizeHttpRequests(
				request -> request.requestMatchers(configProps.getLoginRoute(), configProps.getRegistrationRoute(),
						configProps.getCategoryRoute(), configProps.getProductRoute()).permitAll()
//                		.requestMatchers("/user").hasRole("Customer")
						.anyRequest().authenticated())
				.httpBasic(Customizer.withDefaults())
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class).build();
	}

	@Bean
	AuthenticationProvider authenticationProvider() {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
		provider.setPasswordEncoder(passwordEncoderConfig.getDefaultPasswordEncoder());
		provider.setUserDetailsService(userDetailsService);
		return provider;
	}

	@Bean
	AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
	}
}
