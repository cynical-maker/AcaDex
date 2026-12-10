package co.edu.sena.adso.acadex.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Seguridad por roles (RF-01 a RF-04).
 * Nota E4a: se usa sesión de Spring Security (patrón SoporteYa de la guía);
 * el diagrama de componentes proponía JWT, queda como mejora posterior (E4b).
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(); // RNF-01: nunca texto plano
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http, RedireccionPorRol redireccion) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/", "/index.html", "/login", "/registro.html",
                                 "/estilos.css", "/panel.css", "/img/**", "/error").permitAll()
                .requestMatchers("/admin/**").hasRole("ADMIN")              // RF-03 (rutas)
                .requestMatchers("/instructor/**").hasRole("INSTRUCTOR")
                .requestMatchers("/estudiante/**").hasRole("ESTUDIANTE")
                .requestMatchers("/foros/**").hasAnyRole("INSTRUCTOR", "ESTUDIANTE")
                .anyRequest().authenticated())
            .formLogin(form -> form
                .loginPage("/login")
                .usernameParameter("correo")
                .passwordParameter("password")
                .successHandler(redireccion)
                .failureUrl("/login?error")
                .permitAll())
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")); // RF-04: cerrar sesión invalida la sesión
        return http.build();
    }
}
