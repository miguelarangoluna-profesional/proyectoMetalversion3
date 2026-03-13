package ProyectoMetalElecticaGMD.web;

import ProyectoMetalElecticaGMD.domain.carritoentidadrelacionelementogabinete;
import ProyectoMetalElecticaGMD.domain.elemento;
import ProyectoMetalElecticaGMD.domain.entidadrelacionelementogabinete;
import ProyectoMetalElecticaGMD.domain.gabinete;
import ProyectoMetalElecticaGMD.domain.gabintedetailelemento;
import ProyectoMetalElecticaGMD.domain.procesosareas;
import ProyectoMetalElecticaGMD.service.elementoservice;
import ProyectoMetalElecticaGMD.service.gabinetedetailelementoservice;
import ProyectoMetalElecticaGMD.service.gabineteservice;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@Slf4j
@SessionAttributes({"carritoelementogabinete"})
public class controladorelementoprueba {

    @Autowired
    private elementoservice eservice;

    @Autowired
    private gabinetedetailelementoservice gdeservice;

    @Autowired
    private gabineteservice gservice;

    @ModelAttribute("carritoelementogabinete")
    private carritoentidadrelacionelementogabinete carritopruebapieza() {
        return new carritoentidadrelacionelementogabinete();
    }

    @GetMapping("/ventanaelementopieza")
    public String ventaelement(Model modelo) {
        var listaitem = gdeservice.listagabinetedetailelemento();
        var listagabinete = gservice.consultadistinctgabinete();
        listagabinete.forEach(System.out::println);
        listaitem.forEach(System.out::println);
        if (listaitem.isEmpty()) {
            System.out.println("se encuentra vacia");
        }
        System.out.println(" esta en el metodo gabinete");
        for(gabinete g: listagabinete){
            System.out.println("el gabinete es: "+g);
        }
        
        
        modelo.addAttribute("listarelaciongabinetelemento", listagabinete);
        return "pruebapieza/listapieza";
    }

    @GetMapping("/agregartestelemento")
    public String additem(Model modelo) {
        modelo.addAttribute("listprocesos", procesosareas.values());
        modelo.addAttribute("listaelemento", eservice.listarelemento());
        modelo.addAttribute("entidadrelacionelementogabinete", new entidadrelacionelementogabinete());
        return "pruebapieza/formulariopieza";
    }

    @PostMapping("/adicionarelementoprueba")
    public String addpienza1(@ModelAttribute("entidadrelacionelementogabinete") entidadrelacionelementogabinete ereg,
            @ModelAttribute("carritoelementogabinete") carritoentidadrelacionelementogabinete carrito,
            @RequestParam("numeroparte") int numeroparte,
            Model modelo) {
        var listaproceso = procesosareas.values();
        System.out.println("los componentes seleccionados son: " + ereg);
        System.out.println("codigo numero de parte " + numeroparte);
        System.out.println("los procesos de la entidad son: " + ereg.getProcesos());
        carrito = gdeservice.buscaelementoyagregaentidadrelacionelementogabinete(numeroparte, ereg, carrito);
        carrito.getcarrito().forEach(System.out::println);
        modelo.addAttribute("listprocesos", listaproceso);
        modelo.addAttribute("listapiezas", carrito.getcarrito());
        modelo.addAttribute("gabinete", new gabinete());
        modelo.addAttribute("listaelemento", eservice.listarelemento());
        return "pruebapieza/formulariopieza";
    }

    @PostMapping("/guardarelementodetalleprueba")
    public String guardaelementodetalleprueba(@ModelAttribute("gabinete") gabinete g,
            @ModelAttribute("carritoelementogabinete") carritoentidadrelacionelementogabinete carrito,
            SessionStatus status) {
        System.out.println("el gabinete tiene: " + g);
        gdeservice.verificaexistenciadegabinete(g, carrito);
        System.out.println("elemento a guardar seleccionados: " + g);
        status.setComplete();
        carrito.getcarrito().forEach(System.out::println);
        return "redirect:/ventanaelementopieza";
    }

    @GetMapping("/editarseleccionelementoprueba/{codigo}")
    public String editseleccion1(@PathVariable int codigo,
            @ModelAttribute("carritoelementogabinete") carritoentidadrelacionelementogabinete carpi,
            Model modelo) {
        System.out.println("el codigo recibido es: " + codigo);
        var listaproceso = procesosareas.values();
        carpi.getcarrito().forEach(System.out::println);
        System.out.println("el carrito seleccionado tiene los siguientes datos: \n" + carpi.getcarrito().get(codigo));
        modelo.addAttribute("listaelemento", eservice.listarelemento());
        modelo.addAttribute("listprocesos", listaproceso);
        modelo.addAttribute("entidadrelacionelementogabinete", carpi.getcarrito().get(codigo));
        modelo.addAttribute("indexseleccion", codigo);
        return "pruebapieza/editarformulariopieza";
    }

    @PostMapping("/guardamodificacionelementoprueba/{codigo}")
    public String actualizapiezaseleccion1(@ModelAttribute("entidadrelacionelementogabinete") entidadrelacionelementogabinete erge,
            @ModelAttribute("carritoelementogabinete") carritoentidadrelacionelementogabinete listaitem,
            @PathVariable int codigo,
            Model modelo) {
        var listaproceso = procesosareas.values();
        System.out.println("los componentes a guardas son: " + erge);
        System.out.println("los elemento de la entidad son: " + erge.getElemento());
        listaitem.editarcarrito(codigo, erge);

        modelo.addAttribute("listprocesos", listaproceso);
        modelo.addAttribute("listapiezas", listaitem.getcarrito());
        modelo.addAttribute("gabinete", new gabinete());
        modelo.addAttribute("listaelemento", eservice.listarelemento());
        return "pruebapieza/formulariopieza";
    }

    @GetMapping("/eliminarseleccionprueba")
    public String deleteseleccion1(@ModelAttribute("carritoelementogabinete") carritoentidadrelacionelementogabinete cp,
            @RequestParam int codigo,
            @ModelAttribute("entidadrelacionelementogabinete") entidadrelacionelementogabinete erge,
            Model modelo) {
        cp.eliminarseleccion(codigo);
        var listaproceso = procesosareas.values();
        modelo.addAttribute("listprocesos", listaproceso);
        modelo.addAttribute("listapiezas", cp.getcarrito());
        modelo.addAttribute("gabinete", new gabinete());
        modelo.addAttribute("listaelemento", eservice.listarelemento());
        return "pruebapieza/formulariopieza";
    }

    @GetMapping("/limpiarelementoprueba")
    public String clearcarrito1(
            @ModelAttribute("carritoelementogabinete") carritoentidadrelacionelementogabinete cp,
            @ModelAttribute("entidadrelacionelementogabinete") entidadrelacionelementogabinete i,
            Model modelo
    ) {
        var listaproceso = procesosareas.values();
        modelo.addAttribute("listaelemento", eservice.listarelemento());
        modelo.addAttribute("listprocesos", listaproceso);
        cp.limpiar();
        return "pruebapieza/formulariopieza";
    }

    @GetMapping("/detallegabinete/{codigog}")
    public String detallegabine(@PathVariable("codigog") int code,
            Model modelo) {
        System.out.println("el codigo del gabinete es: " + code);
        gabinete g = new gabinete();
        g.setCodigogabinete(code);
        g = gservice.buscargabinete(g);
        var l = gdeservice.detalledelgabinete(code);
        var l1 = gdeservice.consultaespecial(code);
        var l2 = gdeservice.procesosporgabinete(code);
        var lista = gdeservice.consultadetalleproceso(code);
        lista.forEach(System.out::println);
        List<Object[]> listaobjetos = lista.stream().
                map(linea -> {
                    String[] p = linea.split(",");
                    return new Object[]{p[0], Integer.parseInt(p[1]), p[2], p[3], p[4]
                    };
                }).toList();

        Map<String, List<Object[]>> agrupado = listaobjetos.stream().
                collect(Collectors.groupingBy(f -> f[3] + "|" + f[4] + "|" + f[1] + "|" + f[2]));

        List<Object[]> tablaFinal = agrupado.entrySet().stream()
                .map(entry -> {
                    List<Object[]> filas = entry.getValue();
                    Object[] primera = filas.get(0);

                    String areas = filas.stream()
                            .map(f -> (String) f[0]) // área
                            .distinct()
                            .collect(Collectors.joining(","));

                    return new Object[]{
                        primera[1], // cantidad
                        primera[2], // plano gabinete
                        primera[3], // plano elemento
                        primera[4], // descripción
                        areas // ÁREAS CONCATENADAS
                    };
                })
                .toList();

        listaobjetos.forEach(System.out::println);
        modelo.addAttribute("gabinete", g);
        modelo.addAttribute("detalleg", gdeservice.detalledelgabinete(code));
//        modelo.addAttribute("listadetalle", listaobjetos);
        modelo.addAttribute("listadetalle", tablaFinal);
        return "pruebapieza/detalledeconsulta";
    }

    @GetMapping("/detallegabineteprueba/{codigog}")
    public String detallegabineprueba(@PathVariable("codigog") int code,
            Model modelo) {
        String proceso = "CORTE";
        var listagabinete = gdeservice.detalledelgabinete(code);
        System.out.println("*************");
        listagabinete.forEach(System.out::println);
        System.out.println("*************");
        String planogabinete = "";
        for (gabintedetailelemento ga : listagabinete) {
            planogabinete = ga.getGabinete().getPlanogabinete();
        }

        var listaga = gdeservice.consultadetallgabineteporplanogabinete(planogabinete);
//        List<String> procesos = listaga.stream().
//                map(ga -> ga.getUnidadmedida().toUpperCase()).
//                toList();
        int cant = 9;
        List<gabintedetailelemento> listadetalle = listaga.stream().
                map(g -> {
                    gabintedetailelemento ga = new gabintedetailelemento();
                    ga.setCantidad(cant * g.getCantidad());

                    return ga;
                }).toList();
        for (gabintedetailelemento g : listadetalle) {
            System.out.println("g " + g.getCantidad());
        }
//        List<List<String>> proc = listaga.stream().
//                map(ga -> {
//                    List<String> li = new ArrayList<>();
//                    li.add(ga.getMaterial());
//                    li.add(ga.getMedida());
//                    Integer canti = ga.getCantidad() * 3;
//                    String can = String.valueOf(canti);
//                    li.add(canti.toString());
//                    li.add(ga.getUnidadmedida());
//                    return li;
//                }).
//                toList();

//        for (List<String> liss : proc) {
//            System.out.println("liss: " + liss);
//        }
//        System.out.println("*************");
//        if (procesos.isEmpty()) {
//            System.out.println("la lista esta vacia");
//        } else {
//            System.out.println("la lista no esta vacia");
//            for (String s : procesos) {
//                System.out.println("valores de s: " + s);
//            }
//        }
//        System.out.println("*************");
        var lis = gdeservice.detalledelgabinete(code);
//        modelo.addAttribute("listadetalle1", gdeservice.consultaporcodigo(code));
//        modelo.addAttribute("listadetail",gdeservice.listagabinetedetailelemento());
        modelo.addAttribute("listadetalle", gdeservice.consultaporareadelproceso(proceso));
        modelo.addAttribute("area", proceso);
        var listaaa = gdeservice.consultaporcodigo(code);
        listaaa.forEach(System.out::println);
        return "pruebapieza/detalledeconsultaprueba";
    }
}
