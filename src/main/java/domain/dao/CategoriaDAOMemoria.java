package domain.dao;


import java.util.ArrayList;
import java.util.List;

import domain.model.Categoria;


public class CategoriaDAOMemoria implements CategoriaDAO {

    private final List<Categoria> categorias = new ArrayList<>();

    

    @Override
    public void añadir(Categoria categoria) {
        categorias.add(categoria);
    }

    @Override
    public Categoria buscarPorId(int id) {
        for(Categoria categoria : categorias){
        
        if(categoria.getId() == id){
            return categoria;
        }
        
    }
        return null;
    }

    @Override
    public List<Categoria> listarTodos() {
        return new java.util.ArrayList<>(categorias);
    }






    
}
