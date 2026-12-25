package dev.manoj.staff;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.beans.factory.annotation.Value;
import static org.springframework.security.config.Customizer.withDefaults;
import static org.springframework.http.HttpMethod.GET;

@SpringBootApplication
public class StaffApp {
    public static void main(String[] args) { SpringApplication.run(StaffApp.class,args); }

    @Bean
    InMemoryUserDetailsManager accounts(@Value("${STAFF_PASSWORD}") String password) {
        if (password.isBlank()) throw new IllegalArgumentException("Set STAFF_PASSWORD");
        var encoder = new BCryptPasswordEncoder();
        return new InMemoryUserDetailsManager(
            User.withUsername("manager").password(encoder.encode(password)).roles("MANAGER").build());
    }

    @Bean
    SecurityFilterChain rules(HttpSecurity http) throws Exception {
        return http.authorizeHttpRequests(auth -> auth
            .requestMatchers(GET, "/employees/**","/departments/**").hasAnyRole("READER","MANAGER")
            .anyRequest().hasRole("MANAGER"))
            .httpBasic(withDefaults()).build();
    }
}
