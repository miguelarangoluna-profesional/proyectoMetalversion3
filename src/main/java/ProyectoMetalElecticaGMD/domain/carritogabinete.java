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
public class carritogabinete {
    
    public List<itemconcantidad> item = new ArrayList<>();

    public List<itemconcantidad> getItem() {
        return item;
    }
    
    public void agregarelemento(itemconcantidad eg){
        this.item.add(eg);
    }
    
    public void limpiar(){
        item.clear();
    }
    
    public void eliminarelemento(int posicion){
        item.remove(posicion);
    }
    
}
