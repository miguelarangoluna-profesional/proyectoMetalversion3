/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoMetalElecticaGMD.service;

import ProyectoMetalElecticaGMD.DAO.usuarioDAO;
import ProyectoMetalElecticaGMD.domain.rol;
import ProyectoMetalElecticaGMD.domain.usuario;
import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author USUARIO
 */
@Service
public class usuariodetailsservice implements UserDetailsService {

    @Autowired
    private usuarioDAO udao;
    
    @Bean
    public PasswordEncoder passwordencoder(){
        return new BCryptPasswordEncoder();
    }
    
    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        usuario us = udao.findByNombre(username);
        
        System.out.println("el nombre es: "+username);
        System.out.println("us: "+us);
        if(us==null){
            throw new UsernameNotFoundException("Usuario no encontrado");
        }   
        var rol = new ArrayList<GrantedAuthority>();
        for(rol roles: us.getListarol()){
            rol.add(new SimpleGrantedAuthority(roles.getCargo()));
        }
        return new User(us.getNombre(),us.getClave(),rol);
    }
    
}
