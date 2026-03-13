package ProyectoMetalElecticaGMD.domain;

import java.util.ArrayList;
import java.util.List;

public class carritocomponente {

    private List<itemconcantidad> item = new ArrayList<>();

    public List<itemconcantidad> getItem(){
        return item;
    }

    
    public void agregar(itemconcantidad pzc){
        this.item.add(pzc);
    }
    
    public void limpiar(){
        item.clear();
    }
    
    public boolean isEmpty(){
        return item.isEmpty();
    }
    
    public void eliminarpieza(int posicion){
        item.remove(posicion);
    }
    
    
}