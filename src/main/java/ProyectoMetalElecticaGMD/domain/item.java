package ProyectoMetalElecticaGMD.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Setter
@Getter
@ToString(onlyExplicitlyIncluded = true)
@AllArgsConstructor
@NoArgsConstructor
public class item implements Serializable{
    private static final long serialversionUID=1l;
    
    @Id
    @Column(name = "codigoitem")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @ToString.Include
    private Integer codigoitem;
    
    @ToString.Include
    @Column(name = "codigo",unique = true, nullable=false)
    private String codigo;
    
    @ToString.Include
    private String tipo;
    
    @ToString.Include
    private String descripcion;
    
    @ToString.Include
    private boolean estado=true;
    
    @ToString.Include
    private String numeroparte;
    
    @ToString.Include
    private int cantidad;
    
    @ToString.Include
    private String unidadmedida;
    
    @ToString.Include
    private String material;
    
    @ToString.Include
    private String medida;
    
    @ToString.Include
    private String planogabinete;
    
    @ToString.Include
    private List<String> procesos;
   
    
}