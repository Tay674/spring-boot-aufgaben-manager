package com.example.demo.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http
		.csrf(csrf -> csrf.disable())
		.headers(headers -> headers.frameOptions(frame -> frame.disable()))
		.authorizeHttpRequests(auth->auth
				.requestMatchers("/register", "/register.html", "/h2-console/**").permitAll()
				.requestMatchers("/swagger-ui/**","/v3/api-docs/**").permitAll()
				.anyRequest().authenticated()
		)
		.formLogin(Customizer.withDefaults());
		
		return http.build();

	}
	
	
	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	

}
