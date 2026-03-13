/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoMetalElecticaGMD.web;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 *
 * @author USUARIO
 */
@Configuration
public class controladorconfiguration {

    
    @Bean
    public String suma() {
        return "operacion suma";
    }

    @Bean
    public String resta() {
        return "Operacion resta";
    }

    @Bean
    public String multiplicacion() {
        return "operacion multiplicacion";
    }

    @Bean
    public String division() {
        return "operacion division";
    }

}
