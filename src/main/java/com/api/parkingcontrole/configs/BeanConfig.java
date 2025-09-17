package com.api.parkingcontrole.configs;


import com.api.parkingcontrole.MyBean;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    //classe do projeto
    @Bean
    public MyBean myBean() {
        return new MyBean();
    }

    //(classe de terceiros) para quando eu quiser que uma classe de terceiros seja gerenciado pelo spring
    // Esse pacote foi definido no pom.xml em dependencias
    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }

}
