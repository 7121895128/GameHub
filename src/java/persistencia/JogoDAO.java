package persistencia;

import java.util.ArrayList;
import java.util.List;

import model.Categoria;
import model.Jogo;

public class JogoDAO {

    private static List<Jogo> jogos = new ArrayList<>();

    static {

        Categoria rpg = new Categoria(1, "RPG");
        Categoria fps = new Categoria(2, "FPS");

        jogos.add(
                new Jogo(
                        1,
                        "Elden Ring",
                        "RPG de mundo aberto",
                        rpg
                )
        );

        jogos.add(
                new Jogo(
                        2,
                        "Counter Strike 2",
                        "FPS competitivo",
                        fps
                )
        );

    }

    public List<Jogo> listar() {

        return jogos;

    }

    public void inserir(Jogo jogo) {

        int novoId = jogos.size() + 1;

        jogo.setId(novoId);

        jogos.add(jogo);

    }

    public void excluir(int id) {

        for (int i = 0; i < jogos.size(); i++) {

            if (jogos.get(i).getId() == id) {

                jogos.remove(i);

                break;

            }

        }

    }

    public Jogo consultar(int id) {

        for (Jogo jogo : jogos) {

            if (jogo.getId() == id) {

                return jogo;

            }

        }

        return null;

    }

    public void alterar(Jogo jogoAlterado) {

        for (Jogo jogo : jogos) {

            if (jogo.getId() == jogoAlterado.getId()) {

                jogo.setNome(jogoAlterado.getNome());
                jogo.setDescricao(jogoAlterado.getDescricao());

                break;

            }

        }

    }

}