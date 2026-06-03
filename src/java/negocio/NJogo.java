package negocio;

import java.util.List;
import model.Jogo;
import persistencia.JogoDAO;

public class NJogo {

    private JogoDAO dao = new JogoDAO();

    public List<Jogo> listar() {

        return dao.listar();

    }

    public void inserir(Jogo jogo) {

        dao.inserir(jogo);

    }

    public void excluir(int id) {

        dao.excluir(id);

    }

    public Jogo consultar(int id) {

        return dao.consultar(id);

    }

    public void alterar(Jogo jogo) {

        dao.alterar(jogo);

    }

}