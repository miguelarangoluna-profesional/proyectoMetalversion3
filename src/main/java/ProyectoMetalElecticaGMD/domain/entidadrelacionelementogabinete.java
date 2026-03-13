package ProyectoMetalElecticaGMD.domain;

import java.util.List;

public class entidadrelacionelementogabinete {
    private elemento elemento;
    
    private item item;
    
    private cliente cliente;
    
    private int cantidad;
    
//    private String unidadmedida;
//    
//    private String medida;
//    
//    private String material;
    
    private List<String> procesos;

    public elemento getElemento() {
        return elemento;
    }

    public void setElemento(elemento elemento) {
        this.elemento = elemento;
    }

    public item getItem() {
        return item;
    }

    public void setItem(item item) {
        this.item = item;
    }

    public cliente getCliente() {
        return cliente;
    }

    public void setCliente(cliente cliente) {
        this.cliente = cliente;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

//    public String getUnidadmedida() {
//        return unidadmedida;
//    }

//    public void setUnidadmedida(String unidadmedida) {
//        this.unidadmedida = unidadmedida;
//    }
//
//    public String getMedida() {
//        return medida;
//    }

//    public void setMedida(String medida) {
//        this.medida = medida;
//    }
//
//    public String getMaterial() {
//        return material;
//    }
//
//    public void setMaterial(String material) {
//        this.material = material;
//    }

    public List<String> getProcesos() {
        return procesos;
    }

    public void setProcesos(List<String> procesos) {
        this.procesos = procesos;
    }

//    @Override
//    public String toString() {
//        return "entidadrelacionelementogabinete{" + "elemento=" + elemento + ", item=" + item + ", cliente=" + cliente + ", cantidad=" + cantidad + ", unidadmedida=" + unidadmedida + ", medida=" + medida + ", material=" + material + ", procesos=" + procesos + '}';
//    }

    @Override
    public String toString() {
        return "entidadrelacionelementogabinete{" + "elemento=" + elemento + ", item=" + item + ", cliente=" + cliente + ", cantidad=" + cantidad + ", procesos=" + procesos + '}';
    }


    
}
