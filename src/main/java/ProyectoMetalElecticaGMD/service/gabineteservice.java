/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ProyectoMetalElecticaGMD.service;

import ProyectoMetalElecticaGMD.domain.gabinete;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public interface gabineteservice {
    public List<gabinete> listargabinete();
    
    public void guardargabinete (gabinete g);
    
    public void eliminargabinete(gabinete g);
    
    public gabinete buscargabinete(gabinete g);
    
    public void verificarexistenciagabinete(gabinete g);
    
    public List<gabinete> consultadistinctgabinete();
}
