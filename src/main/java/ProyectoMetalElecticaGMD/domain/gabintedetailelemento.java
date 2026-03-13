package ProyectoMetalElecticaGMD.domain;

import jakarta.persistence.*;
import jakarta.persistence.Id;
import java.io.Serializable;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString(onlyExplicitlyIncluded = true)
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "gabinete_detalle_elemento")
public class gabintedetailelemento implements Serializable{
    private static final long serialversionUID = 1l;
    
    @Id
    @Column(name = "codigodetallegabinete")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer codigodetallegabinete;
        
    private int cantidad;
    
//    private String material;
//    
//    private String unidadmedida;
//    
//    private String medida;
    
    @ElementCollection
    @CollectionTable(name = "gabinetedetalleproceso",joinColumns = @JoinColumn(name="codigodetallegabinete"))
    @Column(name = "proceso")
    private List<String> proceso;
        
    @JoinColumn(name = "cod_gabinete",referencedColumnName = "codigogabinete")
    @ManyToOne()
    private gabinete gabinete;
    
    @JoinColumn(name = "cod_elemento",referencedColumnName = "codigoelemento")
    @ManyToOne()
    private elemento elemento;
    
}
