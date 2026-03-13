package com.fsad.SpringDI_Skill4;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StudentConfig {

    @Bean
    public Student student() {

        // default values (Spring creates object)
        return new Student(0,"Default","None",0);
    }

}