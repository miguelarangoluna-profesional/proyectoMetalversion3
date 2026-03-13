/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ProyectoMetalElecticaGMD.service;

import ProyectoMetalElecticaGMD.domain.cliente;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public interface clienteservice {
    public List<cliente> listarcliente();
    
    public void guardarcliente(cliente c);
    
    public void eliminarcliente(cliente c);
    
    public cliente buscarcliente(cliente c);
    
}
