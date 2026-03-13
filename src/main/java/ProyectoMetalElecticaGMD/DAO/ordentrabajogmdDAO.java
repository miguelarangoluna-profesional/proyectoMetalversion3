package ProyectoMetalElecticaGMD.DAO;

import ProyectoMetalElecticaGMD.domain.ordentrabajogmd;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


public interface ordentrabajogmdDAO extends JpaRepository<ordentrabajogmd, Integer>{
    
    @Query("""
          Select distinct ot
           from ordentrabajogmd ot
           join fetch ot.cliente
           join fetch ot.gabinete g
           join fetch g.listadetallegabinetelemento gde
           join fetch gde.elemento
           left join  fetch gde.proceso
           where ot.codigoordentrabajogmd = :codigo
           """)    
//    Optional<ordentrabajogmd> findordencompleta (@Param("codigo")Integer codigo);
    List<ordentrabajogmd> findordencomplete(@Param ("codigo") Integer codigo);
    
    
    @Query(value = """
                   select * from ordentrabajogmd otgmd
                   inner join cliente c on c.codigocliente = otgmd.cod_cliente
                   inner join gabinete g on g.codigogabinete  = otgmd.cod_gabinete
                   inner join gabinete_detalle_elemento gde on gde.cod_gabinete = g.codigogabinete 
                   inner join elemento e on e.codigoelemento  = gde.cod_elemento 
                   inner join gabinetedetalleproceso gdp on gdp.codigodetallegabinete = gde.codigodetallegabinete 
                   where otgmd.codeordentrabajogmd = :codigo
                   """,nativeQuery = true)
    List<Object[]> consultageneraldetalle(@Param("codigo")Integer codigo);
    
    @Query(value = """
                   select * from ordentrabajogmd otgmd
                   inner join cliente c on c.codigocliente = otgmd.cod_cliente
                   inner join gabinete g on g.codigogabinete  = otgmd.cod_gabinete
                   inner join gabinete_detalle_elemento gde on gde.cod_gabinete = g.codigogabinete 
                   inner join elemento e on e.codigoelemento  = gde.cod_elemento 
                   inner join gabinetedetalleproceso gdp on gdp.codigodetallegabinete = gde.codigodetallegabinete 
                   where otgmd.codeordentrabajogmd = :codigo and gdp.proceso= :area
                   """,nativeQuery = true)
    List<Object[]> consultaordentrabajoarea(@Param("codigo")Integer codigo,@Param("area") String area);
    
    
    public List<ordentrabajogmd> findByGabinete_Listadetallegabinetelemento_Elemento_Descripcion(String descripcion);
    
    public List<ordentrabajogmd> findByGabinete_Listadetallegabinetelemento_Codigodetallegabinete(int codigo);
    
}
