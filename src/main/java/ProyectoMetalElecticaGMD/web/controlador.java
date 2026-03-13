package ProyectoMetalElecticaGMD.web;

import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
@Slf4j
public class controlador {
    
    @GetMapping("/")
    public String principal(Authentication user){
        System.out.println("user "+user.getName());
        return "principal/index";
    }
    
    @GetMapping("/login")
    public String login(){
        return "login"; 
    }
}
