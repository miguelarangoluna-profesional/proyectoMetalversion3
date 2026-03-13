/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoMetalElecticaGMD.service;

import ProyectoMetalElecticaGMD.DAO.usuarioDAO;
import ProyectoMetalElecticaGMD.domain.usuario;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author USUARIO
 */
@Service
public class usuarioserviceimplements implements usuarioservice{

    @Autowired
    private usuarioDAO udao;
    
    @Override
    @Transactional(readOnly = true)
    public List<usuario> listarusuario() {
        return (List<usuario>) udao.findAll();
    }

    @Override
    @Transactional()
    public void guardarusuario(usuario u) {
        udao.save(u);
    }

    @Override
    @Transactional()
    public void eliminarusuario(usuario u) {
        udao.delete(u);
    }

    @Override
    @Transactional(readOnly = true)
    public usuario buscarusuario(usuario u) {
        return udao.findById(u.getCodigousuario()).orElse(null);
    }
    
}
