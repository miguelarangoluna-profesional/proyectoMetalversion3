/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ProyectoMetalElecticaGMD.DAO;

import ProyectoMetalElecticaGMD.domain.gabinete;
import ProyectoMetalElecticaGMD.domain.gabintedetailelemento;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

/**
 *
 * @author USUARIO
 */
public interface gabinetedetailelementoDAO extends JpaRepository<gabintedetailelemento, Integer> {

    public List<gabintedetailelemento> findDistinctByGabinete_Planogabinete(String plano);

    @Query("SELECT DISTINCT g.gabinete FROM gabintedetailelemento g")
    List<gabinete> findGabinetesDistinct();

    public List<gabintedetailelemento> findByGabinete_Codigogabinete(int codigo);

    @Query(value = """
                   select distinct gdp.*
                   from gabinete_detalle_elemento gde
                   join gabinetedetalleproceso gdp
                     on gdp.codigodetallegabinete = gde.codigodetallegabinete
                   where gde.cod_gabinete =:codigo;
                   """, nativeQuery = true)
    public List<Object[]> consultaespecial(@Param("codigo") Integer codigo);

    @Query("""
           select distinct p
           from gabintedetailelemento gde
           join gde.proceso p
           where gde.gabinete.codigogabinete = :codigo
            """)
    List<String> procesosPorGabinete(Integer codigo);

    
    
    @Query(value="""
           select distinct
                  gdp.proceso,
                  gde.cantidad,
                  g.planogabinete,
           	  e.numeropartelemento,
                  e.descripcion
           from gabinete_detalle_elemento gde
           join gabinetedetalleproceso gdp
             on gdp.codigodetallegabinete = gde.codigodetallegabinete
           join gabinete g
             on g.codigogabinete = gde.cod_gabinete
           join elemento e
             on e.codigoelemento = gde.cod_elemento
           where g.codigogabinete = :codigo
           order by e.numeropartelemento desc, g.planogabinete desc;
""", nativeQuery = true)
    public List<String> listarProcesosDetalle(@Param ("codigo") Integer codigo);
    
    
    public List<gabintedetailelemento> findByProceso(String proces);
    
    public List<gabintedetailelemento> findByCodigodetallegabinete(Integer codigo);
    
    public List<gabintedetailelemento> findByGabinete_Planogabinete(String planogabinete);

}
