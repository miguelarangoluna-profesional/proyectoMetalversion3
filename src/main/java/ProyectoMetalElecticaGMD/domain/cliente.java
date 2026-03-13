package ProyectoMetalElecticaGMD.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.List;
import lombok.*;


@Entity
@Getter
@Setter
@ToString(onlyExplicitlyIncluded = true)
@AllArgsConstructor
@NoArgsConstructor
public class cliente implements Serializable{
    private static final long serialverionUID=1l;
    
    @Id
    @Column(name = "codigocliente")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer codigocliente;
    
    @ToString.Include
    @NotBlank(message = "no debe estar este campo vacio")
    private String rfc;
    
    @ToString.Include
    @NotEmpty(message = "no debe estar vacio este campo")
    private String nombreestablecimiento;
    
    @ToString.Include
    @NotBlank(message = "no debe estar este campo vacio")
    private String contacto;
    
    @ToString.Include
    @NotBlank(message = "no debe estar este campo vacio")
    private String direccion;
    
    @ToString.Include
    private Long celular;
    
    @OneToMany(mappedBy = "cliente")
    List<ordentrabajo> ordenestrabajo;
    
    
    
    
    
}