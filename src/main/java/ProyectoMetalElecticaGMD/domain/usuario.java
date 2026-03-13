/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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
import java.io.Serializable;
import java.util.List;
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
@Table(name = "usuario")
@ToString(onlyExplicitlyIncluded = true)
@NoArgsConstructor
@AllArgsConstructor
public class usuario implements Serializable{
    private static final long serialversionUID = 1l;
    
    
    @Id
    @Column(name = "codigousuario")
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Integer codigousuario;
    
    private String nombre;
    
    private String clave;
    
    private String correo;
            
            
    
    
    @OneToMany(mappedBy = "usuario",cascade = {CascadeType.MERGE,CascadeType.PERSIST},fetch = FetchType.EAGER)
    public List<rol> listarol;
    
    
    
}
