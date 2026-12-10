package domain.dao;

import java.util.List;

import domain.model.Articulo;

public interface ArticuloDAO {


    void añadir(Articulo articulo);
    Articulo buscarPorSku(String sku);
    List<Articulo> listarTodos();
    boolean actualizar(Articulo articulo);
    boolean eliminar(String sku);

    
}
