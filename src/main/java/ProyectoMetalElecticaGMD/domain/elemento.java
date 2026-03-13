package ProyectoMetalElecticaGMD.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotEmpty;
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
@Table(name = "elemento",
        uniqueConstraints = {
            @UniqueConstraint(name = "uk_elemento_num_parte", columnNames = {"numeropartelemento"}),
            @UniqueConstraint(name = "uk_elemento_descripcion", columnNames = {"descripcion"})}
)
public class elemento implements Serializable {

    private static final long serialversionUID = 1l;

    @Id
    @Column(name = "codigoelemento")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer codigoelemento;

    @Column(name = "numeropartelemento", nullable = false, unique = true)
    @ToString.Include
    @NotEmpty(message = "No debe estar vació este campo")
    private String numeropartelemento;

    @Column(name = "descripcion", nullable = false, unique = true)
    @ToString.Include
    @NotEmpty(message = "No debe estar vació este campo")
    private String descripcion;

    @ToString.Include
    private String unidadmedida;

    @ToString.Include
    private String medida;

    @ToString.Include
    private String material;
    
    @OneToMany(mappedBy = "elemento", cascade = {CascadeType.MERGE, CascadeType.PERSIST}, fetch = FetchType.EAGER)
    private List<gabintedetailelemento> listadetallelemento;

}
