/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ProyectoMetalElecticaGMD.service;

import ProyectoMetalElecticaGMD.domain.cliente;
import ProyectoMetalElecticaGMD.domain.item;
import ProyectoMetalElecticaGMD.domain.ordentrabajo;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public interface ordentrabajoservice {
   public List<ordentrabajo> listarordentrabajo();
   
   public void guardarordentrabjo (ordentrabajo  o);
   
   public void eliminarordentrabao (ordentrabajo o);
   
   public ordentrabajo buscarordentrabajo(ordentrabajo o);
   
   public void guardarordentrabbajo(cliente c, item i);
   
}
