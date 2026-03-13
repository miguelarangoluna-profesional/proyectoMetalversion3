package ProyectoMetalElecticaGMD.web;

import ProyectoMetalElecticaGMD.domain.cliente;
import ProyectoMetalElecticaGMD.domain.gabinete;
import ProyectoMetalElecticaGMD.domain.ordentrabajogmd;
import ProyectoMetalElecticaGMD.domain.procesos;
import ProyectoMetalElecticaGMD.domain.procesosareas;
import ProyectoMetalElecticaGMD.service.clienteservice;
import ProyectoMetalElecticaGMD.service.gabineteservice;
import ProyectoMetalElecticaGMD.service.ordentrabajogmdservice;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 *
 * @author USUARIO
 */
@Controller
@Slf4j
public class controladorordentrabajogmd {

    @Autowired
    private ordentrabajogmdservice otgmdservice;

    @Autowired
    private clienteservice cservice;

    @Autowired
    private gabineteservice gservice;

    @GetMapping("/listarordentrabajogmd")
    public String listarordentrabajogmd(@ModelAttribute("ordentrabajogmd") ordentrabajogmd otgmd,
            Model modelo) {
        modelo.addAttribute("listarordentrabajogmd", otgmdservice.listarordentrabajogmd());
        return "ordentrabajogmd/listarordentrabajogmd";
    }

    @GetMapping("/agregarordentrabajogmd")
    public String addordentrabajogmd(@ModelAttribute("ordentrabajogmd") ordentrabajogmd otgmd,
            Model modelo) {
        modelo.addAttribute("listacliente", cservice.listarcliente());
        modelo.addAttribute("listagabinete", gservice.listargabinete());
        return "ordentrabajogmd/formularioordentrabajogmd";
    }

    @PostMapping("/guardarordentrabajogmd")
    public String guardarordentrabajogmd(@Valid @ModelAttribute("ordentrabajogmd") ordentrabajogmd otgmd,
            BindingResult errores,
            Model modelo,
            @ModelAttribute("cliente") cliente c,
            @ModelAttribute("gabinete") gabinete g) {
        System.out.println("linea 60");
        if (errores.hasErrors()) {
            System.out.println("entro en el metodo de guardarordentrabajogmd linea 62");
            modelo.addAttribute("listacliente", cservice.listarcliente());
            modelo.addAttribute("listagabinete", gservice.listargabinete());
            return "ordentrabajogmd/formularioordentrabajogmd";
        }
        System.out.println("cliente: " + c);
        System.out.println("gabinete: " + g);
        otgmdservice.guardarordentrabajogmdclientegabinete(c, g, otgmd);
        System.out.println("*****");
        System.out.println("el cliente es: " + c);
        System.out.println("el gabinete es: " + g);
        System.out.println("la ordentrabajogmd es: " + otgmd);
        return "redirect:/listarordentrabajogmd";
    }

    //prueba usando stream
    @GetMapping("/verdetalleotgmd1/{codigo}")
    public String verdetallegmd(@PathVariable("codigo") int codigo,
            Model modelo) {
        ordentrabajogmd otgmd = new ordentrabajogmd();
        otgmd.setCodigoordentrabajogmd(codigo);
        otgmd = otgmdservice.buscarordentrabajogmd(otgmd);

        cliente c = new cliente();
        gabinete g = new gabinete();
        c = otgmd.getCliente();
        g = otgmd.getGabinete();

//        var listaa = otgmdservice.consulta(codigo);
        var lista = otgmdservice.consultadetallegeneral(codigo);

        // numero parte (29)- descripcion(28)- cantidad(21)- unidad medida(24)- material(22)- medida(23)- total pedido((2)(21))
        Map<String, List<String>> resultado = lista.stream().
                collect(Collectors.groupingBy(o -> (String) o[28],
                        Collectors.mapping(
                                o -> (String) o[30],
                                Collectors.toList())));

        resultado.forEach((nombre, areas) -> {
            System.out.println(nombre + " <------>  " + areas);
        });

        // numero parte (29)- descripcion(28)- cantidad(21)- unidad medida(24)- material(22)- medida(23)- total pedido((2)(21))-proceso(31)
        //Este es el que estoy usando y me muestra lo que quiero
//        List<List<String>> listaprueba = lista.stream().map(
//                a -> {
//                    List<String> lis = new ArrayList<>();
//                    lis.add((String) a[29]);
//                    lis.add((String) a[28]);
//                    String cantidad = String.valueOf(a[21]);
//                    int cant = (Integer) a[1] * (Integer) a[20];
//                    String canti = String.valueOf(cant);
//                    lis.add((String) a[24]);
//                    lis.add((String) a[22]);
//                    lis.add((String) a[23]);
//                    lis.add(canti);
//                    lis.add((String) a[30]);
//                    return lis;
//                }).distinct().toList();
        // numero parte (29)- descripcion(28)- cantidad(21)- unidad medida(24)- material(22)- medida(23)- total pedido((2)(21))-proceso(31)
        Map<String, List<String>> agrupado = lista.stream()
                .collect(Collectors.groupingBy(
                        a -> a[29] + "|" + a[28] + "|" + a[21] + "|" + a[24] + "|" + a[22] + "|" + a[23] + "|"
                        + ((Integer) a[1] * (Integer) a[20]),
                        Collectors.mapping(
                                a -> (String) a[30], // proceso
                                Collectors.toList()
                        )
                ));
        agrupado.forEach(((nombre, valor)
                -> {
            System.out.println("Nombre: " + nombre + " - " + valor);
        })
        );
        modelo.addAttribute("listadetallegmd", agrupado);
        modelo.addAttribute("cliente", c);
        modelo.addAttribute("gabinete", g);
        modelo.addAttribute("otgmd", otgmd);
        return "ordentrabajogmd/descripcionordentrabajogmd";
    }

    @GetMapping("/verdetalleotgmd/{codigo}")
    public String verdetallegmd1(@PathVariable("codigo") int codigo,
            Model modelo) {
        ordentrabajogmd otgmd = new ordentrabajogmd();
        otgmd.setCodigoordentrabajogmd(codigo);
        otgmd = otgmdservice.buscarordentrabajogmd(otgmd);
        cliente c = new cliente();
        gabinete g = new gabinete();
        c = otgmd.getCliente();
        g = otgmd.getGabinete();

//        var listaa = otgmdservice.consulta(codigo);
        var lista = otgmdservice.consultadetallegeneral(codigo);

        // numero parte (29)- descripcion(28)- cantidad(21)- unidad medida(24)- material(22)- medida(23)- total pedido((2)(21))
        Map<String, List<String>> resultado = lista.stream().
                collect(Collectors.groupingBy(o -> (String) o[28],
                        Collectors.mapping(
                                o -> (String) o[30],
                                Collectors.toList())));

        resultado.forEach((nombre, areas) -> {
            System.out.println(nombre + " <------>  " + areas);
        });

        // numero parte (29)- descripcion(28)- cantidad(21)- unidad medida(24)- material(22)- medida(23)- total pedido((2)(21))-proceso(31)
        Map<String, List<String>> agrupado = lista.stream()
                .collect(Collectors.groupingBy(
                        a -> a[29] + "|" + a[24] + "|" + a[20] + "|" + a[28] + "|" + a[25] + "|" + a[26] + "|"
                        + ((Integer) a[1] * (Integer) a[20]),
                        Collectors.mapping(
                                a -> (String) a[30], // proceso
                                Collectors.toList()
                        )
                ));
        agrupado.forEach(((nombre, valor)
                -> {
            System.out.println("Nombre: " + nombre + " - Valor:" + valor);
        }));
        modelo.addAttribute("proceso", procesosareas.values());
        modelo.addAttribute("codeotgmd", codigo);
        modelo.addAttribute("listadetallegmd", agrupado);
        modelo.addAttribute("cliente", c);
        modelo.addAttribute("gabinete", g);
        modelo.addAttribute("otgmd", otgmd);
        return "ordentrabajogmd/descripcionordentrabajogmd";
    }
    
    @GetMapping("/buscarporproceso/{codigo}")
    public String buscaproceso(@RequestParam("buscarporarea")String area, 
            @PathVariable int codigo,Model modelo
    ){
        ordentrabajogmd otgmd = new ordentrabajogmd();
        otgmd.setCodigoordentrabajogmd(codigo);
        otgmd = otgmdservice.buscarordentrabajogmd(otgmd);
        System.out.println("orden trabajo gmd: "+otgmd);
        var lista = otgmdservice.consultadetallegeneral(codigo);
        lista.forEach(System.out::println);
        var consultaarea = otgmdservice.consultaOTporArea(codigo, area);
        Map<String, List<String>> agrupado = consultaarea.stream()
                .collect(Collectors.groupingBy(
                        a -> a[29] + "|" + a[24] + "|" + a[20] + "|" + a[28] + "|" + a[25] + "|" + a[26] + "|"
                        + ((Integer) a[1] * (Integer) a[20]),
                        Collectors.mapping(
                                a -> (String) a[30], // proceso
                                Collectors.toList()
                        )
                ));
        agrupado.forEach(((nombre, valor)
                -> {
            System.out.println("Nombre: " + nombre + " - Valor:" + valor);
        }));
        System.out.println("Linea 222 buscarporproceso");
        cliente c = new cliente();
        gabinete g = new gabinete();
        c = otgmd.getCliente();
        g = otgmd.getGabinete();                
        modelo.addAttribute("proceso", procesosareas.values());
        modelo.addAttribute("codeotgmd", codigo);
        modelo.addAttribute("listadetallegmd", agrupado);
        modelo.addAttribute("cliente", c);
        modelo.addAttribute("gabinete", g);
        modelo.addAttribute("otgmd", otgmd);
        return "ordentrabajogmd/descripcionordentrabajogmd";
    }
    
    @GetMapping("/gestionarcontrolelemento/{codigo}/{area}/{descripcion}/{cant}/{canti}/{code}")
    public String gestionarcontrol(@PathVariable ("codigo") int codigo,
            @PathVariable ("area")String area,   
            @PathVariable("descripcion")String descripcion,
            @PathVariable("cant") int cantidad,
            @PathVariable("canti")int canti,
            @PathVariable("code")int code
    ){
        ordentrabajogmd ot = new ordentrabajogmd();
        ot.setCodigoordentrabajogmd(codigo);
        System.out.println("ot antes de consulta: "+ot);
        ot = otgmdservice.buscarordentrabajogmd(ot);
        System.out.println("ot despues consulta: "+ot);
        System.out.println("cantidad: "+cantidad+" canti "+canti+" el code es: "+code);
        System.out.println("el codigo: "+codigo);
        System.out.println("el area es: "+area);
        System.out.println("el nombre del producto es: "+descripcion);
        var lista = otgmdservice.consultadetallegeneral(codigo);
        lista.forEach(System.out::println);
        for(Object[] o:lista){
            System.out.println("o: "+(Integer)o[1]+" - "+(String)o[2]);
        }
        for(procesos o :procesos.values()){
            System.out.println("Numero: "+o.getValor());
            System.out.println("Area: "+o.getArea());
        }
        Map<String, List<String>> agrupado = lista.stream()
                .collect(Collectors.groupingBy(
                        a -> a[29] + "|" + a[24] + "|" + a[20] + "|" + a[28] + "|" + a[25] + "|" + a[26] + "|"
                        + ((Integer) a[1] * (Integer) a[20]),
                        Collectors.mapping(
                                a -> (String) a[30], // proceso
                                Collectors.toList()
                        )
                ));  
        agrupado.forEach(((nombre, valor)
                -> {
            System.out.println("Nombre: " + nombre + " - Valor:" + valor);
        }));
        return "redirect:/";  
    }
}
