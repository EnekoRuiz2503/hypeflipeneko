package domain.dao;

import domain.model.Categoria;

import java.util.List;

public interface CategoriaDAO {

    
    void añadir(Categoria categoria);
    Categoria buscarPorId(int id);
    List<Categoria> listarTodas();
       
    
}
