/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoMetalElecticaGMD.text;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 *
 * @author USUARIO
 */
public class test1 {
    
    public static void main(String[] args) {
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        
        String clave = "1234";
        
        String claveEncriptada= encoder.encode(clave);
        System.out.println("Clave original: "+clave);
        System.out.println("Clave encriptada: "+claveEncriptada);
    }
    
    
}
