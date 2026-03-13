package ProyectoMetalElecticaGMD.web;

import ProyectoMetalElecticaGMD.service.ordentrabajogmdservice;
import jakarta.servlet.http.HttpSession;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@Slf4j
public class controladorstream {

    @Autowired
    private ordentrabajogmdservice otgmdservice;
    
    @Autowired
    private controladorcomponent cbean;
    
    @Autowired
    private controladorconfiguration cconfiguration;

    @GetMapping("/pruebastream")
    public String pruebastream(Model modelo,
            RedirectAttributes redireccionar,
            HttpSession session
    ) {
        int codigo = 102;
        var lista = otgmdservice.consultadetallegeneral(codigo);
        lista.forEach(System.out::println);
        for (Object[] o : lista) {
            System.out.println("valor: " + (String) o[28]);
        }
        System.out.println("Practica 1: Convertir a lista");
        List<List<String>> practica1 = lista.stream().map(
                a -> {
                    List<String> m = new ArrayList<>();
                    m.add((String) a[24]);
                    return m;
                }).toList();

        practica1.forEach(System.out::println);
        System.out.println("Practica 2: Retornar con un String ");
        List<String> practica2 = lista.stream().map(
                (Object[] a) -> {
                    String n = new String();
                    n = (String) a[28];
                    System.out.println("Tiene los siguientes datos: " + n.toString().toUpperCase());
                    return n;
                }).toList();

        practica2.forEach(System.out::println);

        System.out.println("Practica 3: Convierte Object a String ");
        List<String> practica3 = lista.stream().
                map(Object::toString).toList();
        practica3.forEach(System.out::println);

        System.out.println("Practica 4: Map<String,List<String>>");
        // numero parte (29)- descripcion(28)- cantidad(21)- unidad medida(24)- material(22)- medida(23)- total pedido((2)(21))-proceso(31)
        Map<String, List<String>> practica4 = lista.stream().
                collect(Collectors.groupingBy(a -> a[28] + " -|- " + a[31],
                        Collectors.mapping(
                                b -> (String) b[28], Collectors.toList()
                        )));

        practica4.forEach((nombre, valor) -> {
            System.out.println(nombre + " - - " + valor);
        });

        List<Object[]> lis = List.of(
                new Object[]{"PG-1001", 15, "Carlos Ruiz", 1250.50, "TecnoIndustrial SAS",
                    "Laura Méndez", "laura@tecnoindustrial.com",
                    "Calle 45 #12-30", "contacto@tecnoindustrial.com", 3200000.00},
                new Object[]{"PG-1002", 8, "Miguel Torres", 980.75, "Automatiza Ltda",
                    "Andrés López", "andres@automatiza.com",
                    "Carrera 10 #20-15", "ventas@automatiza.com", 2800000.00},
                new Object[]{"PG-1003", 20, "Ana Gómez", 1575.20, "Soluciones Eléctricas SA",
                    "María Pérez", "maria@solelectrica.com",
                    "Av. Industrial 102", "info@solelectrica.com", 3500000.00},
                new Object[]{"PG-1004", 5, "Jorge Ramírez", 2100.00, "ControlPro SAS",
                    "Pedro Castillo", "pedro@controlpro.com",
                    "Zona Franca Bodega 8", "soporte@controlpro.com", 4000000.00},
                new Object[]{"PG-1005", 12, "Laura Díaz", 875.40, "InduTech Colombia",
                    "Camila Rojas", "camila@indutech.com",
                    "Calle 80 #25-60", "admin@indutech.com", 2950000.00},
                new Object[]{"PG-1006", 18, "Ricardo León", 1340.90, "Sistemas Integrados SAS",
                    "Felipe Vargas", "felipe@sisintegrados.com",
                    "Parque Industrial Norte", "contacto@sisintegrados.com", 3100000.00},
                new Object[]{"PG-1007", 9, "Natalia Herrera", 990.00, "ElectroMecánica Andina",
                    "Diana Torres", "diana@ema.com",
                    "Carrera 50 #18-90", "ventas@ema.com", 2700000.00},
                new Object[]{"PG-1008", 25, "Sebastián Castro", 1780.30, "Paneles y Gabinetes SAS",
                    "Juan Ortiz", "juan@panelesygabinetes.com",
                    "Calle 100 #7-45", "info@panelesygabinetes.com", 4200000.00},
                new Object[]{"PG-1008", 30, "Sergio Arango", 1780.30, "Paneles y Gabinetes SAS",
                    "Juan Ortiz", "juan@panelesygabinetes.com",
                    "Calle 100 #7-45", "info@panelesygabinetes.com", 3700000.00},
                new Object[]{"PG-1009", 7, "Paula Mendoza", 1125.75, "Industria Modular Ltda",
                    "Sofía Reyes", "sofia@indmodular.com",
                    "Av. Central 55-40", "contacto@indmodular.com", 2600000.00},
                new Object[]{"PG-1010", 30, "David Sánchez", 1950.60, "Gabinetes Inteligentes SA",
                    "Alejandro Cruz", "alejandro@gabinteligentes.com",
                    "Zona Industrial Sur", "ventas@gabinteligentes.com", 4500000.00}
        );

        List<String> practica5 = lis.stream().
                map(a -> {
                    String b = new String();
                    b = (String) a[0] + (String) a[2];
                    return b;
                }).toList();
        System.out.println("lista practica5");
        practica5.forEach(System.out::println);

        Map<String, List<String>> practica6 = lis.stream().
                collect(
                        Collectors.groupingBy(n -> n[0] + "|" + n[1] + "|" + (Integer) n[1] * 2,
                                Collectors.mapping(b -> (String) b[2],
                                        Collectors.toList())));

        System.out.println("opcion 1");
        practica6.forEach((nombre, valor) -> {
            System.out.println(nombre + valor);
        });
        System.out.println("opcion 2");
        practica6.entrySet().forEach(System.out::println);

        String mensaje = "miguel,arcadio,arango,luna";

        System.out.println("mensaje: " + mensaje);
        String[] mens = mensaje.split(",");

        System.out.println("tamaño de la practica6 es: " + practica6.size());

        System.out.println("el mensaje es: " + mens[0] + " " + mens[1] + " " + mens[2] + " " + mens[3]);

        String texto = "   Hola Miguel Arango   ";
        String resultadotrim = texto.trim();
        String resultadostrip = texto.strip();
        System.out.println("Texto: " + texto);
        System.out.println("Trimp: " + resultadotrim);
        System.out.println("strip: " + resultadostrip);

        Random random = new Random();

        int numero = random.nextInt();
        System.out.println("numero " + numero);
        modelo.addAttribute("numero", numero);
        session.setAttribute("porcentajesession", "esta es una session");
        modelo.addAttribute("listaprueba", practica6);
//        modelo.addAttribute("porcentaje",20);
        redireccionar.addFlashAttribute("mensaje", "Estuvo en stream");
        return "recursividad/listaspruebastream";
    }

    @GetMapping("/pruebagrafica")
    public String prueba(Model modelo) {
        List<Integer> lista = Arrays.asList(120, 125, 130, 135, 140, 145, 150, 155, 160, 165, 170, 175, 180, 185, 190, 195, 200);
        List<String> listaletra = Arrays.asList("Miguel", "David", "Javier", "Victor", "Sergio");
        List<Object[]> listaobjeto = Arrays.asList(
                new Object[]{"Miguel Arcadio","Arango Luna",120}, 
                new Object[]{"David Daniel","Sanchez Pava",1800000}, 
                new Object[]{"Javier Ignacio","Arango luna",1234});
        var listac = otgmdservice.listarordentrabajogmd();
        listac.forEach(System.out::println);
        List<String> lis = listac.stream().
                map(a -> a.getCliente().getNombreestablecimiento()).
                collect(Collectors.toList());
        lis.forEach(System.out::println);
        Map<String, List<String>> matrislista = listaletra.stream().
                collect(Collectors.groupingBy(o -> o.substring(0, 1)));
        Map<String, List<Integer>> listaob = listaobjeto.stream().
                collect(Collectors.groupingBy(o -> (String) o[1] + "|" + (String) o[0],
                        Collectors.mapping(b ->(Integer) b[2], Collectors.toList())));
        listaob.forEach((nombre, valor) -> {
            System.out.println(nombre + " : " + valor);
        });
        
        System.out.println(cbean.saludar());
        System.out.println(cbean.bienvenido());
        System.out.println("La multiplicaion es: "+cconfiguration.multiplicacion());

//      Collectors.mapping( a -> (String) a[0],Collectors.toList())));
        modelo.addAttribute("listaotgmd", listac);
        modelo.addAttribute("datosproduccion", lista);
        return "recursividad/grafica";
    }
}
