/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoMetalElecticaGMD.web;

import ProyectoMetalElecticaGMD.domain.ordentrabajogmd;
import ProyectoMetalElecticaGMD.service.elementoservice;
import ProyectoMetalElecticaGMD.service.servicioexcel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 *
 * @author USUARIO
 */
@Controller
@Slf4j
public class controladorcargueexcel {
    
    @Autowired
    private servicioexcel cargarexcel;
    
    @Autowired
    private elementoservice eservice;
    
    @GetMapping("/cargueelemento")
    public String cargueexcel( ordentrabajogmd otgmd,
            Model modelo,
            RedirectAttributes redirigir){
        redirigir.addFlashAttribute("mensaje","Esta redirigiendo");
//        modelo.addAttribute("mensaje", modelo);
        return "cargue/cargarexcel";
    }
    
    @PostMapping("/cargarexcel")
    public String carguexcel(@RequestParam("archivo") MultipartFile archivo,Model modelo){
        if(archivo.isEmpty()){
            System.out.println("El archivo es: "+archivo);
            throw new RuntimeException("Archivo vacío");
        }
        System.out.println("el archivo es: "+archivo.getName());
        System.out.println("nombre del archivo: "+archivo.getOriginalFilename());
        cargarexcel.procesarexcel(archivo);
        modelo.addAttribute("listaelementos", eservice.listarelemento());
        return "elemento/listaelemento";
//        return "forward:/listadeelementos1";
    }
}
