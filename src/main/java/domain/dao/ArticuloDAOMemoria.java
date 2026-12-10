package domain.dao;

import domain.model.Articulo;

import java.util.List;



public class ArticuloDAOMemoria  implements ArticuloDAO {

    private final List<Articulo> articulos = new java.util.ArrayList<>();

    @Override
    public void añadir(Articulo articulo) {
        articulos.add(articulo);
    }

    @Override
    public List<Articulo> listarTodos() {
        return new java.util.ArrayList<>(articulos);
    }


    @Override
    public Articulo buscarPorSku(String sku) {
        for (Articulo articulo : articulos) {
            if (articulo.getSku().equals(sku)) {
                return articulo;
            }
        }
        return null;
    }

    @Override
    public boolean actualizar(Articulo articulo) {
        for (int i = 0; i < this.articulos.size(); i++) {
            if (articulos.get(i).getSku().equals(articulo.getSku())) {
                articulos.set(i, articulo);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean eliminar(String sku) {
        for (int i = 0; i < this.articulos.size(); i++) {
            if (articulos.get(i).getSku().equals(sku)) {
                articulos.remove(i);
                return true;
            }
        }
        return false;
    }


}
