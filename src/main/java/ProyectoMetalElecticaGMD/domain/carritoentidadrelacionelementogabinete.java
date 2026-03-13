/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoMetalElecticaGMD.domain;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public class carritoentidadrelacionelementogabinete {
    
    private List<entidadrelacionelementogabinete> carrito = new ArrayList<>();
    
    public List<entidadrelacionelementogabinete> getcarrito(){
        return carrito;
    }
    
    public void agregar(entidadrelacionelementogabinete ereg){
        this.carrito.add(ereg);
    }
    
    public void limpiar(){
        carrito.clear();
    }
    
    public boolean isEmpty(){
        return carrito.isEmpty();
    }
    
    public void eliminarseleccion(int posicion){
        carrito.remove(posicion);
    }
    
    public void editarcarrito(int posicion, entidadrelacionelementogabinete erge){
        carrito.set(posicion, erge);
    }
    
    
}
