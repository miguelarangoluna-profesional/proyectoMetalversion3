/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoMetalElecticaGMD.domain;

/**
 *
 * @author USUARIO
 */
public enum procesosareas {
    CORTE(1,"Area de corte"),
    DOBLES(2,"Area de dobles"),
    SOLDADURA(3,"Area de soldadura"),
    PULIDORA(4,"Area de pulido"),
    LAVADO(5,"ÁREA de lavado"),
    PRIMARIO(6,"ÁREA de primario"),
    PRIMERCAPA(7,"ÁREA de primer capa"),
    SEGUNCAPA(8,"ÁREA de segunda capa");
    
    //este es un comentario
    
    private final String areaproceso;
    
    private final int area;
    
    procesosareas(int area,String proceso){
        this.area=area;
        this.areaproceso = proceso;
    }
    
    public String getproceso(){
        return this.areaproceso;
    }

    public int getArea(){
        return this.area;
    }
  

   
    
    
    
    
    
}
