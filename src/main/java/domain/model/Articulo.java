package domain.model;

import java.time.LocalDate;

public class Articulo {

    private String sku;
    private String nombre;
    private String marca;
    private double precioAdquisicion;
    private LocalDate fechaAdquisicion;
    private EstadoArticulo estado;
    private Categoria categoria;
    




    public Articulo(String sku, String nombre, String marca, double precioAdquisicion, LocalDate fechaAdquisicion, EstadoArticulo estado, Categoria categoria) {
        this.sku = sku;
        this.nombre = nombre;
        this.marca = marca;
        this.precioAdquisicion = precioAdquisicion;
        this.fechaAdquisicion = fechaAdquisicion;
        this.estado = estado;
        this.categoria = categoria;
    }





    public String getSku() {
        return sku;
    }



    public void setSku(String sku) {
        this.sku = sku;
    }



    public String getNombre() {
        return nombre;
    }



    public void setNombre(String nombre) {
        this.nombre = nombre;
    }




    public String getMarca() {
        return marca;
    }




    public void setMarca(String marca) {
        this.marca = marca;
    }




    public double getPrecioAdquisicion() {
        return precioAdquisicion;
    }




    public void setPrecioAdquisicion(double precioAdquisicion) {
        this.precioAdquisicion = precioAdquisicion;
    }




    public LocalDate getFechaAdquisicion() {
        return fechaAdquisicion;
    }




    public void setFechaAdquisicion(LocalDate fechaAdquisicion) {
        this.fechaAdquisicion = fechaAdquisicion;
    }




    public EstadoArticulo getEstado() {
        return estado;
    }




    public void setEstado(EstadoArticulo estado) {
        this.estado = estado;
    }




    public Categoria getCategoria() {
        return categoria;
    }




    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }





    @Override
    public String toString() {
        return "Articulo [sku=" + sku + ", nombre=" + nombre + ", marca=" + marca + ", precioAdquisicion="
                + precioAdquisicion + ", fechaAdquisicion=" + fechaAdquisicion + ", estado=" + estado + ", categoria="
                + categoria + "]";
    }




    






}
