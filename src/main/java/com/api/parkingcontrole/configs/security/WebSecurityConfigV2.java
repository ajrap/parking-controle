package com.api.parkingcontrole.configs.security;

import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


/**
 * A partir da versão do spring security 5.7 é recomendado que se utilize a seguinte estrutura recomendada pelo spring
 * //https://spring.io/blog/2022/02/21/spring-security-without-the-websecurityconfigureradapter
 */
/**
//@Configuration
public class WebSecurityConfigV2 {


    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .httpBasic()
                .and()
                .authorizeHttpRequests()
                .antMatchers(HttpMethod.GET, "/parking-spot/**").permitAll()
                .antMatchers(HttpMethod.POST, "/parking-spot").hasRole("USER")
                .antMatchers(HttpMethod.DELETE, "/parking-spot/**").hasRole("ADMIN")
                .anyRequest().authenticated()
                .and()
                //disabilitando a proteção contra a vulnerabilidade CSRF, entretanto existe uma documentação informando em que momento utiliar essa proteção
                //https://docs.spring.io/spring-security/reference/features/exploits/csrf.html
                //verificar como habilitar no postman para testar. Video da michelli spring security 2022 - 46:31
                //instalar o interceptor no postman - learning.postman.com/docs/sending-requests/capturing-request-data/interceptor/#installing-interceptor
                //gerador de UUID para testes - https://www.uuidgenerator.net/
                //mas no próprio postgre é possível fazer isso dentro da instrução de insert.
                .csrf().disable();
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


}

 */