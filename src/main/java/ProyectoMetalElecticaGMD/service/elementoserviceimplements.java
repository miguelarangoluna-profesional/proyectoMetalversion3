/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ProyectoMetalElecticaGMD.service;

import ProyectoMetalElecticaGMD.DAO.elementoDAO;
import ProyectoMetalElecticaGMD.domain.carritoelemento;
import ProyectoMetalElecticaGMD.domain.carritopieza;
import ProyectoMetalElecticaGMD.domain.elemento;
import ProyectoMetalElecticaGMD.domain.item;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author USUARIO
 */
@Service
public class elementoserviceimplements implements elementoservice {

    @Autowired
    private elementoDAO edao;

    @Override
    @Transactional(readOnly = true)
    public List<elemento> listarelemento() {
        return (List<elemento>) edao.findAll();
    }

    @Override
    @Transactional()
    public void guardarelemento(elemento e) {
        edao.save(e);
    }

    @Override
    @Transactional()
    public void eliminarelemento(elemento e) {
        edao.delete(e);
    }

    @Override
    @Transactional(readOnly = true)
    public elemento buscarelemento(elemento e) {
        return edao.findById(e.getCodigoelemento()).orElse(null);
    }

    @Override
    public void validarelementonuevo(carritopieza cp) {
        for (item i : cp.getcarrito()) {
            elemento e = new elemento();
            e.setNumeropartelemento(i.getCodigo());
            e.setDescripcion(i.getDescripcion());
            if (edao.existsByNumeropartelementoAndDescripcion(e.getNumeropartelemento(), e.getDescripcion())) {
                System.out.println("Elemento duplicado ");
                continue;
            } else {
                guardarelemento(e);
                System.out.println("linea 64 de la clase elementoserviceimplements metodo validarelementonuevo");
            }
        }
    }

    public carritoelemento transferirdatosalasentidades(carritopieza cp, elemento e) {
        System.out.println("dentro de la tranferirdatosalasentidades");
        cp.getcarrito().forEach(System.out::println);
        carritoelemento ce = new carritoelemento();
        List<elemento> listaelemento = new ArrayList<>();
        for (item i : cp.getcarrito()) {
            elemento el = new elemento();
            el.setDescripcion(i.getDescripcion());
            el.setNumeropartelemento(i.getCodigo());
            ce.agregar(el);
        }
        System.out.println("elemente: " + e);
        return ce;
    }

}
