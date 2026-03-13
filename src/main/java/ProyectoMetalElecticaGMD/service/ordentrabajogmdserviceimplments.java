package ProyectoMetalElecticaGMD.service;

import ProyectoMetalElecticaGMD.DAO.ordentrabajogmdDAO;
import ProyectoMetalElecticaGMD.domain.cliente;
import ProyectoMetalElecticaGMD.domain.gabinete;
import ProyectoMetalElecticaGMD.domain.ordentrabajogmd;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author USUARIO
 */
@Service
public class ordentrabajogmdserviceimplments implements ordentrabajogmdservice{

    @Autowired
    private ordentrabajogmdDAO otgmdao;
    
    @Override
    @Transactional(readOnly = true)
    public List<ordentrabajogmd> listarordentrabajogmd() {
        return (List<ordentrabajogmd>) otgmdao.findAll();
    }

    @Override
    @Transactional()
    public void guardarordentrabajogmd(ordentrabajogmd otgmd) {
        otgmdao.save(otgmd);
    }

    @Override
    @Transactional()
    public void eliminiarordentrabajogmd(ordentrabajogmd otgmd) {
        otgmdao.delete(otgmd);
    }

    @Override
    @Transactional(readOnly = true)
    public ordentrabajogmd buscarordentrabajogmd(ordentrabajogmd otgmd) {
        return otgmdao.findById(otgmd.getCodigoordentrabajogmd()).orElse(null);
    }
    
    @Override
    @Transactional
    public void guardarordentrabajogmdclientegabinete(cliente c,gabinete g,ordentrabajogmd otgmd){
        otgmd.setCliente(c);
        otgmd.setGabinete(g);
        System.out.println("para guadar: "+otgmd);
        guardarordentrabajogmd(otgmd);
    }

    @Override
    public List<ordentrabajogmd> consulta(Integer codigo) {
        return otgmdao.findordencomplete(codigo);
    }

    @Override
    public List<Object[]> consultadetallegeneral(Integer codigo) {
        return otgmdao.consultageneraldetalle(codigo);
    }
    //guardarordentrabajogmdclientegabinete

    @Override
    public List<Object[]> consultaOTporArea(Integer codigo, String area) {
        return otgmdao.consultaordentrabajoarea(codigo, area);
    }

    @Override
    public List<ordentrabajogmd> gestionarproceso(String descripcion) {
        return otgmdao.findByGabinete_Listadetallegabinetelemento_Elemento_Descripcion(descripcion);
    }

    @Override
    public List<ordentrabajogmd> cantidad(int codigo) {
        return otgmdao.findByGabinete_Listadetallegabinetelemento_Codigodetallegabinete(codigo);
    }
}
