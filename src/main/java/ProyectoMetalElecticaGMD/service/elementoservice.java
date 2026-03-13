/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ProyectoMetalElecticaGMD.service;

import ProyectoMetalElecticaGMD.domain.carritopieza;
import ProyectoMetalElecticaGMD.domain.elemento;
import java.util.List;

public interface elementoservice {
    public List<elemento> listarelemento();
    
    public void guardarelemento(elemento e);
    
    public void eliminarelemento(elemento e);
    
    public elemento buscarelemento(elemento e);
    
    public void validarelementonuevo(carritopieza cp);
    
}
