package negocio;

import java.util.ArrayList;
import model.Categoria;
import persistencia.PCategoria;

public class NCategoria {

    private PCategoria p = new PCategoria();

    public void inserir(Categoria categoria) {

        if (categoria.getNome() == null
                || categoria.getNome().trim().equals("")) {
            return;
        }

        p.inserir(categoria);

    }

    public ArrayList<Categoria> listar() {

        return p.listar();

    }

    public void excluir(int id) {

        p.excluir(id);

    }

    public Categoria consultar(int id) {

        return p.consultar(id);

    }

    public void alterar(Categoria categoria) {

        p.alterar(categoria);

    }

}