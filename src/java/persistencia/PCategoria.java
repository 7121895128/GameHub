package persistencia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.Categoria;
import util.Conexao;

public class PCategoria {

    public ArrayList<Categoria> listar() {

        ArrayList<Categoria> lista = new ArrayList<>();

        try {

            Connection con = Conexao.getConnection();

            String sql = "SELECT * FROM categoria ORDER BY nome";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Categoria c = new Categoria();

                c.setId(rs.getInt("id"));
                c.setNome(rs.getString("nome"));

                lista.add(c);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return lista;

    }

    public void inserir(Categoria categoria) {

        try {

            Connection con = Conexao.getConnection();

            String sql =
                    "INSERT INTO categoria(nome) VALUES(?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, categoria.getNome());

            ps.execute();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    public void excluir(int id) {

        try {

            Connection con = Conexao.getConnection();

            String sql =
                    "DELETE FROM categoria WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.execute();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    public Categoria consultar(int id) {

        Categoria categoria = null;

        try {

            Connection con = Conexao.getConnection();

            String sql =
                    "SELECT * FROM categoria WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                categoria = new Categoria();

                categoria.setId(rs.getInt("id"));
                categoria.setNome(rs.getString("nome"));

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return categoria;

    }

    public void alterar(Categoria categoria) {

        try {

            Connection con = Conexao.getConnection();

            String sql =
                    "UPDATE categoria SET nome=? WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1, categoria.getNome());
            ps.setInt(2, categoria.getId());

            ps.execute();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}