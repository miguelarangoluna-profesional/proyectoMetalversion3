package ProyectoMetalElecticaGMD.domain;

public class itemconcantidad {

    private Integer codigoitem;
    private String codigo;
    private String tipo;
    private String descripcion;
    private boolean estado;
    private int cantidad;

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Integer getCodigoitem() {
        return codigoitem;
    }

    public void setCodigoitem(Integer codigoitem) {
        this.codigoitem = codigoitem;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "piezacomponente{" + "codigoitem=" + codigoitem + ", codigo=" + codigo + ", tipo=" + tipo + ", descripcion=" + descripcion + ", estado=" + estado + ", cantidad=" + cantidad + '}';
    }

}
