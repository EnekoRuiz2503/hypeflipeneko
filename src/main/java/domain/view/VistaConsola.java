package domain.view;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Scanner;


import javax.swing.plaf.synth.SynthStyle;



import domain.controller.TiendaController;
import domain.model.Articulo;
import domain.model.Categoria;
import domain.model.Venta;




public class VistaConsola {

    private final TiendaController controlador;
    private final Scanner scanner;




    public VistaConsola(TiendaController controlador, Scanner scanner) {
        this.controlador = controlador;
        this.scanner = scanner;
    }


    // metodos

    public String leerTexto(String mensaje){
        String texto;
        do{
            System.out.println(mensaje);
            texto=scanner.nextLine().trim();
        }while(texto.isEmpty());
        
        return texto;
    }

    public int leerEntero(String mensaje){
        System.out.println(mensaje);
        while(!scanner.hasNextInt()){
            System.out.println("Debe ser un numero entero " + mensaje);
            scanner.nextLine();

        }

        int valor = scanner.nextInt();
        scanner.nextLine();
        return valor;

    }

    public double leerDecimal(String mensaje){
        System.out.println(mensaje);
        while(!scanner.hasNextDouble()){
            System.out.println("Debe ser un numero con decimales " + mensaje);
            scanner.nextLine();

        }

        double valor = scanner.nextDouble();
        scanner.nextLine();
        return valor ;

    }





    public void iniciar(){
        int opcion;
        do{
            mostrarMenu();
            opcion = leerEntero("Opcion 1-X , 0 para finalizar:");
            switch (opcion) {
                case 1 -> listarCategorias();
                case 2 -> registrarArticulo();
                case 3 -> listarArticulos();
                case 0 -> System.out.println("Cerrando HypeFlip. Hasta la vista!");
                default -> System.out.println("Opción no válida");

            }

        }while (opcion !=0);

    }

    private void mostrarMenu(){
        System.out.println(
            """
             ============== HypeFlip 2.0 ===============
             
            1. Ver todas las categorias
            2. Registrar Articulo
            3. Ver todos los articulos




            """);


    }



    
    private void listarCategorias() {
        List<Categoria> categorias = controlador.listarCategorias();
        // Mostrar los datos en una tabla
        if (categorias.isEmpty()){
            System.out.println("Todavía no hay ninguna categoria.");
        } else {
            System.out.print("""

                ----  Listado de Categorias ----
                %-5s%-30s
                """.formatted("ID","NOMBRE"));
            for(Categoria categoria : categorias){
                System.out.println("%3d  %-30s".formatted(categoria.getId(), categoria.getNombre()));
            }
        }
        System.out.println();
    }




    private void registrarArticulo(){



    }


    private void listarArticulos(){
        List<Articulo> articulos = controlador.listaArticulos();

        if(articulos.isEmpty()){
            System.out.println(
                """
                
                ---- Listado de Articulos ----
                %-14s%-30s%-15s%-15s%-10s%-15s%-10s

                """.formatted("SKU", "NOMBRE", "MARCA", "CATEGORIA", "PRECIO", "FECHA", "ESTADO"));

        for(Articulo articulo :articulos){



            
        }


        }




    }
    
}
