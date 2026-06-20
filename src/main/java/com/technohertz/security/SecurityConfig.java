package com.technohertz.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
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
public class SecurityConfig {

    @Bean
    public UserDetailsService userDetailsService() {

        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder().encode("admin123"))
                .roles("ADMIN")
                .build();

        UserDetails manager = User.builder()
                .username("manager")
                .password(passwordEncoder().encode("manager123"))
                .roles("MANAGER")
                .build();

        UserDetails user = User.builder()
                .username("user")
                .password(passwordEncoder().encode("user123"))
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(
                admin,
                manager,
                user
        );
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf().disable()
                .authorizeRequests()

                // POST -> ADMIN
                .antMatchers(HttpMethod.POST, "/ems/employees/**")
                .hasRole("ADMIN")

                // PUT -> ADMIN, MANAGER
                .antMatchers(HttpMethod.PUT, "/ems/employees/**")
                .hasAnyRole("ADMIN", "MANAGER")

                // DELETE -> ADMIN
                .antMatchers(HttpMethod.DELETE, "/ems/employees/**")
                .hasRole("ADMIN")

                // GET -> ADMIN, MANAGER, USER
                .antMatchers(HttpMethod.GET, "/ems/employees/**")
                .hasAnyRole("ADMIN", "MANAGER", "USER")

                .anyRequest()
                .authenticated()

                .and()
                .httpBasic();

        return http.build();
    }
}