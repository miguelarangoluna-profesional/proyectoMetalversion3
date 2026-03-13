/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoMetalElecticaGMD.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import java.io.Serializable;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 *
 * @author USUARIO
 */
@Entity
@Getter
@Setter
@Table(name = "ordentrabajogmd")
@ToString(onlyExplicitlyIncluded = true)
@AllArgsConstructor
@NoArgsConstructor
public class ordentrabajogmd implements Serializable{
    public static final long serialversionUID = 1l;
    
    @Id
    @Column(name = "codeordentrabajogmd")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer codigoordentrabajogmd;
    
    @ToString.Include
    @NotEmpty(message = "Debe diligenciar este campo")
    private String ordentrabajointerno;
    
   
    @ToString.Include
    private Integer cantidad;
    
    @ToString.Include
    private LocalDate fechapedido;
    
    @ToString.Include
    @NotEmpty(message = "Debe diligenciar este campo")
    private String partida;
    
    @ToString.Include
    @NotEmpty(message = "Debe diligenciar este campo")
    private String pedidocliente;
    
    @ToString.Include
    @NotEmpty(message = "Debe diligenciar este campo")
    private String colortextura;
    
    @JoinColumn(name = "cod_cliente",referencedColumnName = "codigocliente")
    @ManyToOne()
    @ToString.Include
    private cliente cliente;
    
    @JoinColumn(name = "cod_gabinete",referencedColumnName = "codigogabinete")
    @ManyToOne()
    @ToString.Include
    private gabinete gabinete;
    
    
    
}
