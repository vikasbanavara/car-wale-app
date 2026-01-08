package com.vikas.security.car_wale_app;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    // User Creation
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
        
        // InMemoryUserDetailsManager setup with two users
    	/*
    	 * Note : 
    	 * Password needs to be encoded
    	 */
        UserDetails admin = User.withUsername("Dimple")
                .password(encoder.encode("asdf"))  
                .roles("ADMIN", "USER")
                .build();

        UserDetails user = User.withUsername("Simran")
                .password(encoder.encode("asdf"))  
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(admin, user);
    }

    // Configuring HttpSecurity
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) 
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth/home").permitAll() 
                .requestMatchers("/auth/user/**").hasRole("USER") 
                .requestMatchers("/auth/admin/**").hasAnyRole("ADMIN","MERCHANT").anyRequest().authenticated()
                
            )
            //.formLogin(withDefaults()); // <-- Use withDefaults() for form-based login
            .httpBasic(Customizer.withDefaults());
        return http.build();
    }

    // Password Encoding
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
