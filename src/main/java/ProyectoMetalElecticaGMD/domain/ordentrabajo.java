package ProyectoMetalElecticaGMD.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;
import lombok.*;

/**
 *
 * @author USUARIO
 */
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(onlyExplicitlyIncluded = true)
public class ordentrabajo implements Serializable{
    private static final long Serialversionuid=1l;
    
    @Id
    @Column(name = "codigoordentrabajo")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @ToString.Include
    private Integer codigoordentrabajo;
    
    @Column(name = "descripcionot", unique = true, nullable = false)
    private String descripcionot;
    
    private String partida;
    
    private Integer cantidad;
    
    private String proceso;
    
    @ManyToOne()
    @JoinColumn(name = "cod_cliente")
    @ToString.Include
    private cliente cliente;


    @ManyToOne()
    @JoinColumn(name = "cod_gabinete_item_id")
    @ToString.Include
    private item gabinete;
    
}
