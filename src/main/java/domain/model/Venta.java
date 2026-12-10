package domain.model;

import java.time.LocalDate;

public class Venta {

    private final int id;
    private final Articulo articulo;
    private final double precioVenta;
    private final LocalDate fechaVenta;



    
    public Venta(int id, Articulo articulo, double precioVenta, LocalDate fechaVenta) {
        this.id = id;
        this.articulo = articulo;
        this.precioVenta = precioVenta;
        this.fechaVenta = fechaVenta;
    }




    public int getId() {
        return id;
    }




    public Articulo getArticulo() {
        return articulo;
    }




    public double getPrecioVenta() {
        return precioVenta;
    }




    public LocalDate getFechaVenta() {
        return fechaVenta;
    }




    @Override
    public String toString() {
        return "Venta [id=" + id + ", articulo=" + articulo + ", precioVenta=" + precioVenta + ", fechaVenta="
                + fechaVenta + "]";
    }

    

    
    
}
