package com.abhishek.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.abhishek.service.CustomeUserService;

@Configuration
@EnableWebSecurity
public class Secuirty {
	
	@Autowired
	CustomeUserService customeUserService;

	

	@Bean
	public CorsConfigurationSource corsConfigurationSource() {

	    CorsConfiguration config = new CorsConfiguration();
	    config.setAllowedOrigins(List.of("http://localhost:4200"));
	    config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
	    config.setAllowedHeaders(List.of("*"));
	    config.setAllowCredentials(true);

	    UrlBasedCorsConfigurationSource source =
	            new UrlBasedCorsConfigurationSource();
	    source.registerCorsConfiguration("/**", config);

	    return source;
	}

	
	
	@Bean
	public SecurityFilterChain chain(HttpSecurity http) throws Exception {

	    http.cors(Customizer.withDefaults())

	    .csrf(csrf -> csrf.disable())

	        .authorizeHttpRequests(auth -> {
	            auth.requestMatchers("/auth/**", "/emp/login")
	                .permitAll()
	                .anyRequest()
	                .authenticated();
	        })

	        .formLogin(form -> form.disable())

	        .httpBasic(Customizer.withDefaults())

	        // this is for backend access
	        .sessionManagement(session ->
	            session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
	        );

	    return http.build();
	}

	
	@Bean
	public BCryptPasswordEncoder encoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	
	
	//Authentication
//	@Bean
//	public DaoAuthenticationProvider authenticateUser()
//	{
//		DaoAuthenticationProvider provider=new DaoAuthenticationProvider(customeUserService);
//		provider.setPasswordEncoder(encoder());
//		
//		return provider;
//	}
	
	
	@Bean
	public AuthenticationManager authManager(HttpSecurity http)
	{
		AuthenticationManagerBuilder auth = http.getSharedObject(AuthenticationManagerBuilder.class);
		
		auth.userDetailsService(customeUserService).
		passwordEncoder(encoder());
		return auth.build();
	}
	
}
