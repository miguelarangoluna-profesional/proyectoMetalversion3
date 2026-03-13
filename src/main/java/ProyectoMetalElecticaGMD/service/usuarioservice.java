/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ProyectoMetalElecticaGMD.service;

import ProyectoMetalElecticaGMD.domain.usuario;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public interface usuarioservice {
    public List<usuario> listarusuario();
    
    public void guardarusuario(usuario u);
    
    public void eliminarusuario(usuario u);
    
    public usuario buscarusuario(usuario u);
    
    
}
