/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoMetalElecticaGMD.web;

import ProyectoMetalElecticaGMD.domain.carritogabinete;
import ProyectoMetalElecticaGMD.domain.item;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

/**
 *
 * @author USUARIO
 */
@Controller
@Slf4j
@SessionAttributes({"nombreelemento", "carritogabinete"})
public class controladorgabinete {


    @ModelAttribute("carritogabinete")
    public carritogabinete crearcarritogabinete() {
        return new carritogabinete();
    }

    @ModelAttribute("nombreelemento")
    public Set<String> listaelementos() {
        return new HashSet<>();
    }

    
    @GetMapping("/limpiarlista")
    public String clearlista(
            @ModelAttribute("carritogabinete") carritogabinete cg,
            @ModelAttribute("nombreelemento") Set<String> elemento) {
        elemento.clear();
        cg.limpiar();
        return "redirect:/";
    }
    
    @GetMapping("/eliminarelemento")
    public String eliminaelementogabinete(
            @ModelAttribute ("carritogabinete") carritogabinete cg,
            @RequestParam ("codigo") int codigo
    ){
        cg.eliminarelemento(codigo);
        return "redirect:/";
    }
}
