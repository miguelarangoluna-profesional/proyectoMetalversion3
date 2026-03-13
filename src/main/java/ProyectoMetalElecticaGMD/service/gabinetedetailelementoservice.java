/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ProyectoMetalElecticaGMD.service;

import ProyectoMetalElecticaGMD.domain.carritoentidadrelacionelementogabinete;
import ProyectoMetalElecticaGMD.domain.entidadrelacionelementogabinete;
import ProyectoMetalElecticaGMD.domain.gabinete;
import ProyectoMetalElecticaGMD.domain.gabintedetailelemento;
import java.util.List;

/**
 *
 * @author USUARIO
 */
public interface gabinetedetailelementoservice {
    public List<gabintedetailelemento> listagabinetedetailelemento();
    
    public void guardargabinetedetailelemento (gabintedetailelemento gde);
    
    public void eliminargabinedetailelemento (gabintedetailelemento gde);
    
    public gabintedetailelemento buscargabinetedetailelemento(gabintedetailelemento gde);
    
    public carritoentidadrelacionelementogabinete buscaelementoyagregaentidadrelacionelementogabinete(int codigoelemento, entidadrelacionelementogabinete erge,carritoentidadrelacionelementogabinete carrito);

    public void verificaexistenciadegabinete(gabinete g,carritoentidadrelacionelementogabinete eger);

    public List<gabintedetailelemento> consultaporplanogabinete(String planogabinete);
    
    public List<gabintedetailelemento> detalledelgabinete(int codigo);
    
    public List<Object[]> consultaespecial(Integer codigo);
    
    public List<String> procesosporgabinete(Integer codigo);
    
    public List<String>consultadetalleproceso(int codigo);
    
    public List<gabintedetailelemento> consultaporareadelproceso(String proceso);

    public List<gabintedetailelemento> consultaporcodigo(Integer codigo);

    public List<gabintedetailelemento> consultadetallgabineteporplanogabinete(String planogabinete);
}
