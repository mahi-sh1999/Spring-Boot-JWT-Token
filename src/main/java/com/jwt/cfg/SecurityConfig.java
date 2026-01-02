package com.jwt.cfg;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.jwt.util.JwtAuthFilter;


@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	private final JwtAuthFilter jwtAuthFilter;
	
	
	public SecurityConfig(JwtAuthFilter jwtAuthFilter) {
		this.jwtAuthFilter = jwtAuthFilter;
	}


	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		
   
		//Disable CSRF (jwt is state less)
		http.csrf(csrf->csrf.disable())
		
		//make a sssion stateless
		.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
				)
		
		//3 public and secured endpoints 
		
		   // 4️⃣ Remove Basic Auth
        // .httpBasic(Customizer.withDefaults()); ❌ removed
		
		.authorizeHttpRequests(auth->auth 
				.requestMatchers("/auth/register", "/auth/login").permitAll()
		.anyRequest().authenticated()
		)
		
		
		//4. Add jwt filter
		
		.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);
		
		return  http.build();
		
		
		
		
		
		
		
	}
	
	

}
