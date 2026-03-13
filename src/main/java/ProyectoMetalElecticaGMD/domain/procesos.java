/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoMetalElecticaGMD.domain;

/**
 *
 * @author USUARIO
 */
public enum procesos {
    CORTE(1,"Area 1"),
    DOBLES(2,"Area 2"),
    SOLDADURA(3,"Area 3"),
    PULIDORA(4,"Area 4"),
    LAVADO(5,"Area 5"),
    PRIMARIO(6,"Area 6"),
    PRIMERCAPA(7,"Area 7"),
    SEGUNDACAPA(8,"Area 8");
    
    private final int valor;
    private final String area;
    
    procesos(int valor,String ar){
        this.valor=valor;
        this.area=ar;
    }

    public int getValor() {
        return this.valor;
    }
    
    public String getArea(){
        return this.area;
    }
    
    
}
