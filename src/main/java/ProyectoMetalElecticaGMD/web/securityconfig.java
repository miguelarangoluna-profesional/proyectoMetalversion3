package ProyectoMetalElecticaGMD.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 *
 * @author USUARIO //
 */
@Configuration
@EnableWebSecurity
public class securityconfig {

    private final UserDetailsService usedetailservice;
    private final PasswordEncoder passwordencoder;

    @Autowired
    public securityconfig(UserDetailsService userdetailservice, PasswordEncoder passwordencoder) {
        this.usedetailservice = userdetailservice;
        this.passwordencoder = passwordencoder;
    }

    @Bean
    public SecurityFilterChain secutiryfilterchain(HttpSecurity http) throws Exception {
        http.
                authorizeHttpRequests(autorizacion -> autorizacion.
                requestMatchers("/login", "/resources").permitAll().
                requestMatchers("/imagenes/**", "/css/**", "/js/**").permitAll().
                requestMatchers("/principal/index").hasRole("administrador").
                requestMatchers("/").hasAnyRole("administrador", "operario").
                anyRequest().authenticated()).
                formLogin(formlogin -> formlogin.
                loginPage("/login").
                defaultSuccessUrl("/", true).
                permitAll()).logout(logout -> logout.
                logoutUrl("/logout").
                logoutSuccessUrl("/login?logout")).
                exceptionHandling(exception -> exception.
                accessDeniedPage("/errores/403")
                );
        return http.build();
    }
}
