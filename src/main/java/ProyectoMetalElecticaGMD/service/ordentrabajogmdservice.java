package ProyectoMetalElecticaGMD.service;

import ProyectoMetalElecticaGMD.domain.cliente;
import ProyectoMetalElecticaGMD.domain.gabinete;
import ProyectoMetalElecticaGMD.domain.ordentrabajogmd;
import java.util.List;
import java.util.Optional;

public interface ordentrabajogmdservice {
    public List<ordentrabajogmd> listarordentrabajogmd();
    
    public void guardarordentrabajogmd(ordentrabajogmd otgmd);
    
    public void eliminiarordentrabajogmd(ordentrabajogmd otgmd);
    
    public ordentrabajogmd buscarordentrabajogmd(ordentrabajogmd otgmd);
    
    public void guardarordentrabajogmdclientegabinete(cliente c,gabinete g,ordentrabajogmd otgmd);
    
    public List<ordentrabajogmd> consulta(Integer codigo);
    
    public List<Object[]> consultadetallegeneral(Integer codigo);
    
    public List<Object[]> consultaOTporArea(Integer codigo, String area);
    
    public List<ordentrabajogmd> gestionarproceso(String descripcion);
    
    public List<ordentrabajogmd> cantidad(int codigo);
}
