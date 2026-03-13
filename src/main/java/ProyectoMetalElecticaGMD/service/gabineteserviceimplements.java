package ProyectoMetalElecticaGMD.service;

import ProyectoMetalElecticaGMD.DAO.gabineteDAO;
import ProyectoMetalElecticaGMD.domain.gabinete;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class gabineteserviceimplements implements gabineteservice {

    @Autowired
    private gabineteDAO gdao;

    @Override
    @Transactional(readOnly = true)
    public List<gabinete> listargabinete() {
        return (List<gabinete>) gdao.findAll();
    }

    @Override
    @Transactional()
    public void guardargabinete(gabinete g) {
        gdao.save(g);
    }

    @Override
    @Transactional()
    public void eliminargabinete(gabinete g) {
        gdao.delete(g);
    }

    @Override
    @Transactional(readOnly = true)
    public gabinete buscargabinete(gabinete g) {
        return gdao.findById(g.getCodigogabinete()).orElse(null);
    }

    @Override
    public void verificarexistenciagabinete(gabinete g) {
        if (gdao.existsByPlanogabinete(g.getPlanogabinete())) {
            throw new BusinessException("¡¡El gabinete existe!!");
        }
        guardargabinete(g);
        System.out.println("Gabinete " + g + " guardado");
    }

    @Override
    @Transactional()
    public List<gabinete> consultadistinctgabinete() {
       return gdao.findGabinetesDistinct();
    }

}
