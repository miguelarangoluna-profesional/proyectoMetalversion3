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
public class carritoelemento {
    private List<elemento> listaelemento= new ArrayList<>();
    
    public List<elemento> getListaelemento(){
        return listaelemento;
    }
    
    public void agregar(elemento e){
        this.listaelemento.add(e);
    }
    
    public void limpiar(){
        listaelemento.clear();
    }
    
    public boolean isEmpty(){
        return listaelemento.isEmpty();
    }
    
    public void eliminarcarritoelemento(int posicion){
       listaelemento.remove(posicion);
    }
}
