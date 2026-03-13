/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoMetalElecticaGMD.service;

import ProyectoMetalElecticaGMD.DAO.gabineteDAO;
import ProyectoMetalElecticaGMD.DAO.gabinetedetailelementoDAO;
import ProyectoMetalElecticaGMD.domain.carritoentidadrelacionelementogabinete;
import ProyectoMetalElecticaGMD.domain.elemento;
import ProyectoMetalElecticaGMD.domain.entidadrelacionelementogabinete;
import ProyectoMetalElecticaGMD.domain.gabinete;
import ProyectoMetalElecticaGMD.domain.gabintedetailelemento;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author USUARIO
 */
@Service
public class gabinetedetailelementoserviceimplements implements gabinetedetailelementoservice{

    @Autowired
    private gabinetedetailelementoDAO gdedao;
    
    @Autowired
    private gabineteDAO gdao;
    
    @Autowired
    private gabineteservice gservice;
    
    @Autowired
    private elementoservice eservice;
    
    @Override
    @Transactional(readOnly = true)
    public List<gabintedetailelemento> listagabinetedetailelemento() {
        return (List<gabintedetailelemento>) gdedao.findAll();
    }

    @Override
    @Transactional()
    public void guardargabinetedetailelemento(gabintedetailelemento gde) {
        gdedao.save(gde);
    }

    @Override
    @Transactional()
    public void eliminargabinedetailelemento(gabintedetailelemento gde) {
        gdedao.delete(gde);
    }

    @Override
    @Transactional(readOnly = true)
    public gabintedetailelemento buscargabinetedetailelemento(gabintedetailelemento gde) {
        return gdedao.findById(gde.getCodigodetallegabinete()).orElse(null);
    }

    @Override
    public carritoentidadrelacionelementogabinete buscaelementoyagregaentidadrelacionelementogabinete(int codigoelemento, 
            entidadrelacionelementogabinete erge,
            carritoentidadrelacionelementogabinete carrito) {
        elemento e = new elemento();
        e.setCodigoelemento(codigoelemento);
        e = eservice.buscarelemento(e);
        System.out.println("elemento e: "+e);
        erge.setElemento(e);
        carrito.agregar(erge);
        return carrito;
    }

    @Override
    public void verificaexistenciadegabinete(gabinete g,carritoentidadrelacionelementogabinete carrito) {
        if(gdao.existsByPlanogabinete(g.getPlanogabinete())){
            throw new BusinessException("¡¡¡¡ El gabinete existe !!!");
        }
        gdao.save(g);
        System.out.println("gabinete guardado es: "+g);
        System.out.println("se guardo el gabinete: "+g);
        for(entidadrelacionelementogabinete er : carrito.getcarrito()){
            gabintedetailelemento gde = new gabintedetailelemento();
            gde.setCantidad(er.getCantidad());
            gde.setElemento(er.getElemento());
            gde.setGabinete(g);
//            gde.setUnidadmedida(er.getUnidadmedida());
//            gde.setMedida(er.getMedida());
            gde.setProceso(er.getProcesos());
//            gde.setMaterial(er.getMaterial());
            gdedao.save(gde);
        }
        
    }

    @Override
    @Transactional()
    public List<gabintedetailelemento> consultaporplanogabinete(String planogabinete) {
        return gdedao.findDistinctByGabinete_Planogabinete(planogabinete);
    }

    @Override
    @Transactional(readOnly = true)
    public List<gabintedetailelemento> detalledelgabinete(int codigo) {
        return gdedao.findByGabinete_Codigogabinete(codigo);
    }

    @Override
    @Transactional()
    public List<Object[]> consultaespecial(Integer codigo) {
        return gdedao.consultaespecial(codigo);
    }

    @Override
    public List<String> procesosporgabinete(Integer codigo) {
        return gdedao.procesosPorGabinete(codigo);
    }

    @Override
    public List<String> consultadetalleproceso(int codigo) {
        return gdedao.listarProcesosDetalle(codigo);
    }

    @Override
    public List<gabintedetailelemento> consultaporareadelproceso(String proceso) {
        return gdedao.findByProceso(proceso);
    }

    @Override
    public List<gabintedetailelemento> consultaporcodigo(Integer codig) {
        return gdedao.findByCodigodetallegabinete(codig);
    }

    @Override
    public List<gabintedetailelemento> consultadetallgabineteporplanogabinete(String planogabinete) {
        return gdedao.findByGabinete_Planogabinete(planogabinete);
    }

    
    
    
    
}
