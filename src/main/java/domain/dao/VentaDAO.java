package domain.dao;

import domain.model.Venta;

import java.util.List;

public interface VentaDAO {

 
    void insertar(Venta venta);
    List<Venta> listarTodos();
    
}
