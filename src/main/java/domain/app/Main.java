package domain.app;

import java.time.LocalDate;
import java.util.Scanner;

import domain.controller.TiendaController;
import domain.dao.ArticuloDAO;
import domain.dao.CategoriaDAO;
import domain.dao.VentaDAO;
import domain.dao.ArticuloDAOMemoria;
import domain.dao.CategoriaDAOMemoria;
import domain.dao.VentaDAOMemoria;
import domain.view.VistaConsola;


public class Main {
    public static void main(String[] args) {

        //DAO
        CategoriaDAO categoriaDAO = new CategoriaDAOMemoria();
        ArticuloDAO articuloDAO = new ArticuloDAOMemoria();
        VentaDAO ventaDAO = new VentaDAOMemoria();

        //CONTROLADOR
        TiendaController controlador = new TiendaController(articuloDAO, categoriaDAO, ventaDAO);

        //VISTA

        VistaConsola vistaConsola = new VistaConsola(controlador, new Scanner(System.in));
        vistaConsola.iniciar();


            
        }

    }