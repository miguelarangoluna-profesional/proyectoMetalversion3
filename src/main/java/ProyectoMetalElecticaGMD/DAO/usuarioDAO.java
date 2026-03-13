/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ProyectoMetalElecticaGMD.DAO;

import ProyectoMetalElecticaGMD.domain.usuario;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author USUARIO
 */
public interface usuarioDAO extends JpaRepository<usuario,Integer>{
    public usuario findByNombre(String nombre);
 

}


