/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoMetalElecticaGMD.web;

import ProyectoMetalElecticaGMD.domain.cliente;
import ProyectoMetalElecticaGMD.service.clienteservice;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/**
 *
 * @author USUARIO
 */
@Controller
@Slf4j
public class controladorcliente {
    
    @Autowired
    private clienteservice cservice;
    
    @GetMapping("/ventanacliente")
    public String ventancliente(@ModelAttribute ("cliente") cliente c,Model modelo){
        modelo.addAttribute("listadecliente", cservice.listarcliente());
        return "cliente/listarcliente";
    }
    
    @GetMapping("/listarcliente")
    public String listcliente(Model modelo,@ModelAttribute ("cliente") cliente c){
        modelo.addAttribute("listadecliente", cservice.listarcliente());
        return "cliente/listarcliente";
    }
    
    @GetMapping("/agregarcliente")
    public String registrarcliente(cliente c, Model modelo){
        modelo.addAttribute("cliente", new cliente());
        return "cliente/formulariocliente";
    }
    
    @PostMapping("/guardarcliente")
    public String savecliente(@Valid @ModelAttribute ("cliente") cliente c, BindingResult errores){
        System.out.println("el cliente es: "+c);
        if(errores.hasErrors()){
            return "cliente/formulariocliente";
        }
        cservice.guardarcliente(c);
        System.out.println("el cliente: "+c+ " se guardo exitosamente");
        return "redirect:/listarcliente";
    }
    
    @GetMapping("/eliminarcliente")
    public String delcliente(cliente c){
        cservice.eliminarcliente(c);
        System.out.println("cliente "+c);
        return "redirect:/listarcliente";
    }
    
    @GetMapping("/editarcliente/{codigocliente}")
    public String editcliente(cliente c,Model modelo){
        System.out.println("los datos del cliente: "+c.getCodigocliente());
        c = cservice.buscarcliente(c);
        modelo.addAttribute("cliente", c);
        return "cliente/formulariocliente";
    }
    
}
