package ProyectoMetalElecticaGMD.domain;

import java.util.ArrayList;
import java.util.List;


public class carritopieza {

    private List<item> carrito = new ArrayList<>();
    
    public List<item> getcarrito(){
        return carrito;
    }
    
    public void agregar(item i){
        this.carrito.add(i);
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
    
    public void editarcarritopieza(int posicion,item i){
        carrito.set(posicion, i);
    }
}
