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


    
    
}
