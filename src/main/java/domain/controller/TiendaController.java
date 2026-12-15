package domain.controller;


import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import domain.dao.ArticuloDAO;
import domain.dao.CategoriaDAO;
import domain.dao.VentaDAO;
import domain.model.Articulo;
import domain.model.Categoria;
import domain.model.EstadoArticulo;
import domain.model.Venta;

public class TiendaController {

    private final ArticuloDAO articuloDAO;
    private final CategoriaDAO categoriaDAO;
    private final VentaDAO ventaDAO;




    public TiendaController(ArticuloDAO articuloDAO, CategoriaDAO categoriaDAO, VentaDAO ventaDAO) {
        this.articuloDAO = articuloDAO;
        this.categoriaDAO = categoriaDAO;
        this.ventaDAO = ventaDAO;
    }


    

    public List<Categoria> listarCategorias(){
        return categoriaDAO.listarTodas();
    
    }

    public boolean registrarArticulo(String sku, String nombre, String marca, double precioAdquisicion, LocalDate fechaAdquisicion,Categoria categoria){// categoria deberia de ser int idCategoria preguntar a Iñigo
        if(sku==null || sku.isBlank() || nombre == null || nombre.isBlank() || marca == null || marca.isBlank()){
            return false;
        }

        
        if (precioAdquisicion < 0 || fechaAdquisicion == null || fechaAdquisicion.isAfter(LocalDate.now())){

            return false;
        }
        if(articuloDAO.buscarPorSku(sku) != null){
            return false;
        }
        Articulo nuevoArticulo = new Articulo(sku, nombre, marca, precioAdquisicion,fechaAdquisicion,EstadoArticulo.STOCK, categoria);
        articuloDAO.añadir(nuevoArticulo);
        return true;

    }

    public List<Articulo> listarArticulos(){
        return articuloDAO.listarTodos();
    }

    public Categoria buscarCategoriaPorId(int id) {
        return categoriaDAO.buscarPorId(id);


    }
    


    public boolean venderArticulo(String sku, double precioVenta, LocalDate fechaVenta){
        Articulo articulo = articuloDAO.buscarPorSku(sku);
        if(articulo == null || articulo.getEstado() == EstadoArticulo.SOLD){
            return false;
        }
        if(precioVenta < 0){
            return false;
        }
        if(fechaVenta == null || fechaVenta.isAfter(LocalDate.now()) || fechaVenta.isBefore(articulo.getFechaAdquisicion())){
            return false;
        }

        return true;

    }

    public List<Venta> verVentas(){
        return ventaDAO.listarTodos();
    }

    
}
