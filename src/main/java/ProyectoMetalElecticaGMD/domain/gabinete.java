package ProyectoMetalElecticaGMD.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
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
@Table(name = "gabinete",
        uniqueConstraints = {
            @UniqueConstraint(name = "uk_gabinete_plano", columnNames = {"planogabinete"})
        })
public class gabinete implements Serializable {

    private static final long serialversionUID = 1l;

    @Id
    @Column(name = "codigogabinete")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer codigogabinete;

    @ToString.Include  
    @Column(name = "planogabinete", unique = true, nullable = false)
    private String planogabinete;

    @ToString.Include    
    private LocalDate fechacreacion;

    @ToString.Include
    private String colortextura;
   
    
    @OneToMany(mappedBy = "gabinete",cascade = {CascadeType.MERGE,CascadeType.PERSIST},fetch = FetchType.EAGER)
    private List<gabintedetailelemento> listadetallegabinetelemento;
}
