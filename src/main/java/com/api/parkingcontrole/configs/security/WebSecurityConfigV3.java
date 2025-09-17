package com.api.parkingcontrole.configs.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractAuthenticationFilterConfigurer;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * https://www.baeldung.com/spring-deprecated-websecurityconfigureradapter
 * A partir da versão do spring security 5.7 é recomendado que se utilize a seguinte estrutura recomendada pelo spring
 * //https://spring.io/blog/2022/02/21/spring-security-without-the-websecurityconfigureradapter
 */


@Configuration
@EnableWebSecurity
public class WebSecurityConfigV3 {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        //Sem lambda
        /*       return http
                .authorizeHttpRequests(new Customizer<AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry>() {
                    @Override
                    public void customize(AuthorizeHttpRequestsConfigurer<HttpSecurity>.AuthorizationManagerRequestMatcherRegistry registry) {
                        registry.requestMatchers("/parking-spot/**").permitAll();
                        registry.requestMatchers("/parking-spot").hasRole("USER");
                        registry.requestMatchers("/parking-spot/**").hasRole("ADMIN");
                        registry.anyRequest().authenticated();
                    }
                })
                .build();*/

        //Com lambda
        return http
                .httpBasic(Customizer.withDefaults())
                .sessionManagement(httpSecuritySessionManagementConfigurer -> httpSecuritySessionManagementConfigurer
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                //Desabilitar o csrf para que possamos ter acesso aos métodos, put, post e delete. Para utilizar o csrf será necessário utilizar um token
                //fornecido pelo próprio csfr para que possa ser habilitado os métodos contrutivos e destrutivos. No caso do postman não tem como fazer isso
                //de forma nativa. Pesquisar sobre o interception
                .csrf(AbstractHttpConfigurer::disable)

                .authorizeHttpRequests(registry -> {
                    registry.requestMatchers(HttpMethod.DELETE, "/parking-spot/**").hasRole("ADMIN");
                    registry.requestMatchers(HttpMethod.POST, "/parking-spot").hasRole("ADMIN");
                    registry.requestMatchers(HttpMethod.GET, "/parking-spot/**").hasAnyRole("USER", "ADMIN");

                    //registry.requestMatchers("/parking-spot/**").permitAll();
                    //registry.requestMatchers("/parking-spot").hasRole("USER");
                    //registry.requestMatchers("/parking-spot/**").hasRole("ADMIN");

                    //Sempre autenticado
                    registry.anyRequest().authenticated();
                })
                .formLogin(AbstractAuthenticationFilterConfigurer::permitAll)

                .build();


    }


    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


}