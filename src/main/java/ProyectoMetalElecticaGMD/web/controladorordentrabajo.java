package ProyectoMetalElecticaGMD.web;

import ProyectoMetalElecticaGMD.domain.cliente;
import ProyectoMetalElecticaGMD.domain.item;
import ProyectoMetalElecticaGMD.domain.ordentrabajo;
import ProyectoMetalElecticaGMD.service.clienteservice;
import ProyectoMetalElecticaGMD.service.ordentrabajoservice;
import jakarta.validation.Valid;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@Slf4j
public class controladorordentrabajo {

    @Autowired
    private ordentrabajoservice otservice;

    @Autowired
    private clienteservice cservice;


    @GetMapping("/listarordentrabajo")
    public String listaordentrabajo(Model modelo) {
        modelo.addAttribute("listadeordenestrabajo", otservice.listarordentrabajo());
        return "ordentrabajo/listarordentrabajo";
    }

    @GetMapping("/ventanaordentrabajo")
    public String ventanaordentrabajo() {
        return "redirect:/listarordentrabajo";  
    }

//    @GetMapping("/agregarordentrabajo")
//    public String agregarordentrabajo(ordentrabajo ot, Model modelo) {
//        modelo.addAttribute("listacliente", cservice.listarcliente());
//        modelo.addAttribute("listagabinete", iservice.listaritem());
//        return "ordentrabajo/formularioordentrabajo";
//    }
    
    @PostMapping("/guardarordentrabajo")
    public String guardaordentrabajo(@Valid @ModelAttribute("cliente") cliente c,
            BindingResult errorescliente,
            @Valid @ModelAttribute("gabinete") item i,
            BindingResult erroresgabinetes,
            ordentrabajo ot) {
        if (errorescliente.hasErrors() || erroresgabinetes.hasErrors()) {
            return "ordentrabajo/formularioordentrabajo";
        }
        System.out.println("ordentrabajo: "+ot);
        System.out.println("cliente: " + c);
        System.out.println("gabinete: " + i);
        otservice.guardarordentrabjo(ot);
//        otservice.guardarordentrabbajo(c, i);
        System.out.println("se ha guardado la orden de trabajo");
        return "redirect:/listarordentrabajo";
    }
    
//    @GetMapping("/verdetalleot/{codigo}")
//    public String detalleordentrabajo(@PathVariable ("codigo") Long codigo,Model modelo){
//        var lista = bservice.recursividabom(codigo);
//        var lista1 = bservice.pruebageneralentidad(codigo);
//        var listacliente = lista1.getLast().getCliente();
//        System.out.println("Lista cliente: "+listacliente);
//        modelo.addAttribute("listot", lista1.getLast().getOtinterna());
//        modelo.addAttribute("infocliente", cservice.listarcliente());
//        modelo.addAttribute("listacliente", lista1.getLast().getCliente());
//        modelo.addAttribute("lista1", lista1);
//        modelo.addAttribute("listarecursiva", lista);  
//        return "recursividad/listarecursiva";  
//    }
}
