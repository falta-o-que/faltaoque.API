package com.tcc.faltaoque.config.security;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.config.Customizer;
import org.springframework.http.HttpMethod;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.context.annotation.Bean;
import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

	private final SecurityFilter securityFilter;

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
		httpSecurity
			.csrf(csrf -> csrf.disable())
			.sessionManagement(session -> session
				.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
			.authorizeHttpRequests(auth -> auth
				.requestMatchers("/swagger-ui.html", "/swagger-ui/**","/v3/api-docs/**").permitAll()
				.requestMatchers(HttpMethod.GET, "/colors").permitAll()
				.requestMatchers(HttpMethod.POST, "/auth/*").permitAll()
				.requestMatchers(HttpMethod.GET,
					"/users/me",
					"/users/pantries",
					"/pantries/{id}/grocery-lists").hasAnyRole("USER", "ADMIN")
				.requestMatchers(HttpMethod.PUT, "/users").hasAnyRole("USER", "ADMIN")
				.requestMatchers(HttpMethod.DELETE, "/users").hasAnyRole("USER", "ADMIN")
				.requestMatchers("/purchases/**", "/products/**").hasAnyRole("USER", "ADMIN")
				.requestMatchers(HttpMethod.GET,
					"/users", "/users/{id}",
					"/pantries",
					"/pantries-invites",
					"/locations",
					"/products",
					"/purchases",
					"/grocery-lists", "/grocery-lists/{id}").hasRole("ADMIN")
				.requestMatchers(HttpMethod.POST, "/grocery-lists").hasAnyRole("USER", "ADMIN")
				.requestMatchers(HttpMethod.PUT, "/grocery-lists/{id}").hasAnyRole("USER", "ADMIN")
				.requestMatchers(HttpMethod.DELETE, "/grocery-lists/{id}").hasAnyRole("USER", "ADMIN")
				.requestMatchers(HttpMethod.POST, "/categories").hasRole("ADMIN")
				.requestMatchers(HttpMethod.PUT, "/categories/*").hasRole("ADMIN")
				.requestMatchers(HttpMethod.DELETE, "/categories/*").hasRole("ADMIN")
				.requestMatchers(HttpMethod.POST, "/colors").hasRole("ADMIN")
				.requestMatchers(HttpMethod.PUT, "/colors/*").hasRole("ADMIN")
				.requestMatchers(HttpMethod.DELETE, "/colors/*").hasRole("ADMIN")
				.anyRequest().authenticated())
			.addFilterBefore(securityFilter, UsernamePasswordAuthenticationFilter.class)
			.httpBasic(Customizer.withDefaults());
		return httpSecurity.build();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) {
		return config.getAuthenticationManager();
	}

}
