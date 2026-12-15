package domain.view;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import javax.print.DocFlavor.STRING;

import domain.controller.TiendaController;
import domain.model.Articulo;
import domain.model.Categoria;

public class VistaConsola {

    private final TiendaController controlador;
    private final Scanner scanner;

    public VistaConsola(TiendaController controlador, Scanner scanner) {
        this.controlador = controlador;
        this.scanner = scanner;
    }

    // metodos

    public String leerTexto(String mensaje) {
        String texto;
        do {
            System.out.println(mensaje);
            texto = scanner.nextLine().trim();
        } while (texto.isEmpty());

        return texto;
    }

    public int leerEntero(String mensaje) {
        System.out.println(mensaje);
        while (!scanner.hasNextInt()) {
            System.out.println("Debe ser un numero entero " + mensaje);
            scanner.nextLine();

        }

        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;

    }

    public double leerDecimal(String mensaje) {
        System.out.println(mensaje);
        while (!scanner.hasNextDouble()) {
            System.out.println("Debe ser un numero con decimales " + mensaje);
            scanner.nextLine();

        }

        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor;

    }

    public void iniciar() {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Opcion 1-4, 0 para finalizar:");
            switch (opcion) {
                case 1 -> listarCategorias();
                case 2 -> registrarArticulo();
                case 3 -> listarArticulos();
                case 4 -> venderArticulo();
                case 5 -> verVentas();
                case 0 -> System.out.println("Cerrando HypeFlip. Hasta la vista!");
                default -> System.out.println("Opción no válida");

            }

        } while (opcion != 0);

    }

    private void mostrarMenu() {
        System.out.println(
                """
                         ============== HypeFlip 2.0 ===============

                        1. Ver todas las categorias
                        2. Registrar Articulo
                        3. Ver todos los articulos
                        4. Vender un Artículo
                        5. Ver Ventas


                        """);

    }

    private void listarCategorias() {
        List<Categoria> categorias = controlador.listarCategorias();
        // Mostrar los datos en una tabla
        if (categorias.isEmpty()) {
            System.out.println("Todavía no hay ninguna categoria.");
        } else {
            System.out.print("""

                    ----  Listado de Categorias ----
                    %-5s%-30s
                    """.formatted("ID", "NOMBRE"));
            for (Categoria categoria : categorias) {
                System.out.println("%3d  %-30s".formatted(categoria.getId(), categoria.getNombre()));
            }
        }
        System.out.println();
    }

    private void registrarArticulo() {
        listarCategorias();

        String sku = leerTexto("SKU:");
        String nombre = leerTexto("Nombre:");
        String marca = leerTexto("Marca:");
        Double precioAdquisicion = leerDecimal("Precio:");
        LocalDate fechaAquisicion = leerFecha("Fecha:");
        int idCategoria = leerEntero("ID de la categoría:");

        Categoria categoria = controlador.buscarCategoriaPorId(idCategoria);
        if (controlador.registrarArticulo(sku, nombre, marca, precioAdquisicion, fechaAquisicion, categoria)) {
            System.out.println("Articulo registrado correctamente");
        } else {
            System.out.println("No se pudo registrar el articulo");
        }

    }

    private LocalDate leerFecha(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje);
            try {
                LocalDate fecha = LocalDate.parse(texto);
                if (!fecha.isAfter(LocalDate.now())) {
                    return fecha;
                }
                System.out.println("La fecha no puede ser posterior a hoy.");
            } catch (DateTimeParseException e) {
                System.out.println("Formato de fecha no válido. Use AAAA-MM-DD.");
            }
        }
    }

    private void listarArticulos() {
        List<Articulo> articulos = controlador.listarArticulos();
        mostrarTablaArticulos(articulos);
    }

    private void mostrarTablaArticulos(List<Articulo> articulos) {
        if (articulos.isEmpty()) {
            System.out.println("Todavia no hay ningun artículo registrado\n");

        } else {
            System.out.println("------ Listado de Artículos -----------");
            System.out.printf("%-14s%-30s%-15s%-15s%-12s%-15s%-20s%n",
                    "SKU", "NOMBRE", "MARCA", "PRECIO", "FECHA", "ESTADO", "CATEGORIA");

            for (Articulo articulo : articulos) {
                System.out.printf("%-14s%-30s%-15s%-15.2f%-12s%-15s%-20s%n",
                        articulo.getSku(),
                        articulo.getNombre(),
                        articulo.getMarca(),
                        articulo.getPrecioAdquisicion(),
                        articulo.getFechaAdquisicion(),
                        articulo.getEstado(),
                        articulo.getCategoria().getNombre());
            }

        }
        System.out.println();
    }

        private void venderArticulo() {
        String sku = leerTexto("Ingrese el SKU del artículo a vender:");
        double precioVenta = leerDecimal("Ingrese el precio al que lo quiere vender:");
        LocalDate fechaVenta = leerFecha("Ingrese la fecha en la cual lo venderá (AAAA-MM-DD):");

        if (controlador.venderArticulo(sku, precioVenta, fechaVenta)) {
            System.out.println("Se ha vendid correctamente!");
        } else {
            System.out.println("Ha surgido un error");
        }

    }

}
