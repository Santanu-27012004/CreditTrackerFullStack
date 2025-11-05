package com.example.course_credit_tracker.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	    http
	        .csrf(csrf -> csrf.disable())
	        .authorizeHttpRequests(auth -> auth
	            .requestMatchers("/api/students/**").permitAll()
	            .requestMatchers("/api/admins/**").permitAll()
                .requestMatchers("/api/courses/**").permitAll()
                .requestMatchers("/api/fees/**").permitAll()
                .requestMatchers("/api/subjects/**").permitAll()



	            .anyRequest().authenticated()
	        )
	        .httpBasic(); // keep basic auth for other endpoints
	    return http.build();
	}


    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
