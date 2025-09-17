package com.api.parkingcontrole.configs.security;


import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

//@Configuration
//@EnableWebSecurity --> para quando eu quiser desabilitar a configuração padrão do spring security e usar apenas as configurações explícitas no meu código

/**
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {

    final
    UserDetailsServiceImpl userDetailsServiceImpl;

    public WebSecurityConfig(UserDetailsServiceImpl userDetailsServiceImpl) {
        this.userDetailsServiceImpl = userDetailsServiceImpl;
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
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
               .csrf().disable();
    }

    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        /**
         * Não vamos mais utilizar a autenticação em memória e sim via JPA
        auth.inMemoryAuthentication()
                .withUser("andre")
                .password(passwordEncoder().encode("123456"))
                .roles("ADMIN");



        auth.userDetailsService(userDetailsServiceImpl)
                .passwordEncoder(passwordEncoder());
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }




}
 */