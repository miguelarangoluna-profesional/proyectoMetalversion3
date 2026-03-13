package ProyectoMetalElecticaGMD.DAO;

import ProyectoMetalElecticaGMD.domain.gabinete;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;



public interface gabineteDAO extends JpaRepository<gabinete, Integer>{
    boolean existsByPlanogabinete(String pg);
    
    @Query("SELECT DISTINCT g.gabinete FROM gabintedetailelemento g")
    List<gabinete> findGabinetesDistinct();
    
    
    
    
}
