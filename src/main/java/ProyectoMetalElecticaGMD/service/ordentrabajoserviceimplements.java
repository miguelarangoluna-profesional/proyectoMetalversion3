package ProyectoMetalElecticaGMD.service;

import ProyectoMetalElecticaGMD.DAO.ordentrabajoDAO;
import ProyectoMetalElecticaGMD.domain.cliente;
import ProyectoMetalElecticaGMD.domain.item;
import ProyectoMetalElecticaGMD.domain.ordentrabajo;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ordentrabajoserviceimplements implements ordentrabajoservice{

    @Autowired
    private ordentrabajoDAO odao;
    
    
    @Override
    @Transactional(readOnly = true)
    public List<ordentrabajo> listarordentrabajo() {
        return (List<ordentrabajo>) odao.findAll();
    }

    @Override
    @Transactional()
    public void guardarordentrabjo(ordentrabajo o) {
        odao.save(o);
    }

    @Override
    @Transactional()
    public void eliminarordentrabao(ordentrabajo o) {
        odao.delete(o);
    }

    @Override
    @Transactional(readOnly = true)
    public ordentrabajo buscarordentrabajo(ordentrabajo o) {
        return odao.findById(o.getCodigoordentrabajo()).orElse(null);
    }
    
    
    @Override
    public void guardarordentrabbajo(cliente c, item i) {
        ordentrabajo ot = new ordentrabajo();
        ot.setCliente(c);
        ot.setGabinete(i);
        guardarordentrabjo(ot);
    }
    
    
    //Generar partidad para obtener los dos ultimos digitos del año
    //los dos ultimos digitos del mess 
    //asignar un consecutivo del 1-999
    public void generarpartida(){
        LocalDate fecha = LocalDate.now();
        Month mes = fecha.getMonth();
        int mes1 = fecha.getMonthValue();
        int ano = fecha.getYear();
        
    }
}
