/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoMetalElecticaGMD.web;

import ProyectoMetalElecticaGMD.domain.elemento;
import ProyectoMetalElecticaGMD.service.elementoservice;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/**
 *
 * @author USUARIO
 */
@Controller
@Slf4j
public class controladorelemento {
    
    @Autowired
    private elementoservice eservice;
    
    @GetMapping("/listadeelementos")
    public String listarelementos(Model modelo){
        modelo.addAttribute("listaelementos", eservice.listarelemento());
        return "elemento/listaelemento";
    }
    
    @PostMapping("/listadeelementos1")
    public String listacargaexcel(Model modelo){
        modelo.addAttribute("listaelementos", eservice.listarelemento());
        return "elemento/listaelemento";
    }
    
    @GetMapping("/ventanaelemento")
    public String ventanaelemento(){
        return "redirect:/listadeelementos";
    }
    
    @GetMapping("/registrarelementos")
    public String addelemento(Model modelo){
        modelo.addAttribute("elemento",new elemento());
        return "elemento/formularioelemento";
    }
    
    @PostMapping("/guardarelemento")
    public String saveelemento(@Valid @ModelAttribute ("elemento") elemento e,BindingResult error){
        if(error.hasErrors()){
            return "elemento/formularioelemento";
        }
        eservice.guardarelemento(e);
        System.out.println("Elemento \n "+e+ " \n guardado: exitosamente!!!!");
        return "redirect:/listadeelementos";
    }
    
    @GetMapping("/editarelemento/{codigoelemento}")
    public String editelement( @ModelAttribute("elemento")elemento e,
            Model modelo){
        e = eservice.buscarelemento(e);
        System.out.println("estas en el metod de editarelemento del atributo: codigoelemento "+e);
        modelo.addAttribute("elemento",e);
        return "elemento/formularioelemento";
    }
    
    @GetMapping("/eliminaelemento")
    public String delelemento(elemento e){
        System.out.println("elemento a eliminar "+e.getCodigoelemento());
        eservice.eliminarelemento(e);
        return "redirect:/listadeelementos";
    }
}
