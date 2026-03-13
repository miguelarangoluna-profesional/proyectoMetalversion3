package ProyectoMetalElecticaGMD.DAO;

import ProyectoMetalElecticaGMD.domain.elemento;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author USUARIO
 */

public interface elementoDAO extends JpaRepository<elemento, Integer>{
    
    boolean existsByNumeropartelemento(String numberelemento);
    
    boolean existsByDescripcion(String descripcion);
 
    boolean existsByNumeropartelementoAndDescripcion(String numeroelemento, String descripcion);
    
}
