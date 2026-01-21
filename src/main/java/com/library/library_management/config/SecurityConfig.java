package com.library.library_management.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

//import org.springframework.web.cors.CorsConfiguration;
//import org.springframework.web.cors.CorsConfigurationSource;
//import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.library.library_management.filter.JwtRequestFilter;
import com.library.library_management.service.service_implementations.UserDetailsServiceImpl;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

//	@Autowired                                //cannot be final using field injection
//	private JwtRequestFilter jwtFilter;
//	@Autowired
//	private UserDetailsServiceImpl userDetailsService;
	
	private final JwtRequestFilter jwtFilter;
	private UserDetailsServiceImpl userDetailsServiceImpl;

    @Autowired
	public SecurityConfig(JwtRequestFilter jwtRequestFilter, UserDetailsServiceImpl userDetailsServiceImpl) {
		this.jwtFilter = jwtRequestFilter;
		this.userDetailsServiceImpl = userDetailsServiceImpl;
    }

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.cors(Customizer.withDefaults()).csrf(csrf -> csrf.disable())
				.authorizeHttpRequests(
						auth -> auth.requestMatchers("/api/auth/**").permitAll()
						.requestMatchers("/category/**","/author/**").hasRole("LIBRARIAN")
						.requestMatchers("/student/**","/loan/**").hasRole("STUDENT")
						.requestMatchers("/book/**").hasAnyRole("STUDENT","LIBRARIAN").anyRequest().authenticated())
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
				.httpBasic(httpBasic -> httpBasic.disable()).formLogin(form -> form.disable());
		return http.build();
	}

//	@Bean
//	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//		http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
//				.httpBasic(httpBasic -> httpBasic.disable()).formLogin(form -> form.disable());
//		return http.build();
//	}

//	@Bean
//	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
//		return config.getAuthenticationManager();
//	}
	
	@Bean
	public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
		AuthenticationManagerBuilder builder = http.getSharedObject(AuthenticationManagerBuilder.class);
		builder.userDetailsService(userDetailsServiceImpl).passwordEncoder(passwordEncoder());
		return builder.build();
	}


	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}	
}

//@Bean
//public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//	http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
//			.httpBasic(httpBasic -> httpBasic.disable()).formLogin(form -> form.disable());
//	return http.build();
//}

//@Bean
//public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//	http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
//			.httpBasic(httpBasic -> httpBasic.disable()).formLogin(form -> form.disable());
//	return http.build();
//}

//@Bean
//public CorsConfigurationSource corsConfigurationSource() {
//	CorsConfiguration configuration = new CorsConfiguration();
//	configuration.setAllowedOrigins(List.of("http://localhost:3000"));
//	configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
//	configuration.setAllowedHeaders(List.of("*"));
//	configuration.setAllowCredentials(true);
//
//	UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
//	source.registerCorsConfiguration("/**", configuration);
//	return source;
//}


//@Bean
//public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
//	http.cors(Customizer.withDefaults()).csrf(csrf -> csrf.disable())
//			.authorizeHttpRequests(
//					auth -> auth.requestMatchers("/api/auth/**").permitAll()
//					.requestMatchers("/category/**","/book/**","/author/**").hasRole("LIBRARIAN")
//					.requestMatchers("/student/**","/loan/**").hasRole("STUDENT").anyRequest().authenticated())
//			.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//			.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
//			.httpBasic(httpBasic -> httpBasic.disable()).formLogin(form -> form.disable());
//	return http.build();
//}


