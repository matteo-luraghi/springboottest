package com.example.rest_service;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.LogoutConfigurer;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
class WebSecurityConfig {

  @Bean
  SecurityFilterChain securityFilterChain(HttpSecurity http) {
    http.authorizeHttpRequests(
        (requests) -> requests.requestMatchers("/", "/home", "/api/*").permitAll().anyRequest().authenticated())
        .formLogin((form) -> form.loginPage("/login").permitAll()).logout(LogoutConfigurer::permitAll);

    return http.build();
  }

  @Bean
  PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  /**
   * The UserDetailsService bean sets up an in-memory user store with a single
   * user.
   * That user is given a user name of user, a password of password, and a role of
   * USER.
   */
  @Bean
  UserDetailsService userDetailsService(PasswordEncoder encoder) {
    String password = encoder.encode("password");
    UserDetails user = User.withUsername("user").password(password).roles("USER").build();
    return new InMemoryUserDetailsManager(user);
  }
}
