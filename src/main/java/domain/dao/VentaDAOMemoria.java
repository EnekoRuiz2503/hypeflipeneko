package domain.dao;

import java.util.ArrayList;
import java.util.List;

import domain.model.Venta;

public class VentaDAOMemoria implements VentaDAO{

    private final List<Venta> ventas= new ArrayList<>();

  
    @Override 

    public  void insertar(Venta venta){
        ventas.add(venta);
    }


    @Override
    
    public List<Venta> listarTodos(){
        return new java.util.ArrayList<>(ventas);
    }
    
}