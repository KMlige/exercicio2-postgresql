package dao;

import database.Conexao;
import model.Pessoa;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PessoaDAO {

    public void inserir(Pessoa p) {
        String sql = "INSERT INTO pessoa (nome, idade) VALUES (?, ?)";
        Connection conn = Conexao.conectar();

        if (conn != null) {
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, p.getNome());
                stmt.setInt(2, p.getIdade());
                stmt.executeUpdate();
                System.out.println("Pessoa inserida com sucesso!");
            } catch (SQLException e) {
            	System.out.println("Erro ao inserir.");
            } finally {
                Conexao.fecharConexao(conn);
            }
        }
    }

    public List<Pessoa> listar() {
        List<Pessoa> pessoas = new ArrayList<>();
        String sql = "SELECT * FROM pessoa";
        Connection conn = Conexao.conectar();

        if (conn != null) {
            try (PreparedStatement stmt = conn.prepareStatement(sql);
                 ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String nome = rs.getString("nome");
                    int idade = rs.getInt("idade");
                    pessoas.add(new Pessoa(id, nome, idade));
                }
            } catch (SQLException e) {
                System.err.println("Erro ao listar pessoas!");
                e.printStackTrace();
            } finally {
                Conexao.fecharConexao(conn);
            }
        }

        return pessoas;
    }

    public void atualizar(Pessoa p) {
        String sql = "UPDATE pessoa SET nome = ?, idade = ? WHERE id = ?";
        Connection conn = Conexao.conectar();

        if (conn != null) {
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setString(1, p.getNome());
                stmt.setInt(2, p.getIdade());
                stmt.setInt(3, p.getId());
                int linhasAtualizadas = stmt.executeUpdate();
                if (linhasAtualizadas > 0) {
                    System.out.println("Pessoa atualizada com sucesso!");
                } else {
                    System.out.println("Nenhuma pessoa encontrada com esse ID!");
                }
            } catch (SQLException e) {
                System.err.println("Erro ao atualizar pessoa!");
                e.printStackTrace();
            } finally {
                Conexao.fecharConexao(conn);
            }
        }
    }

    public void excluir(int id) {
        String sql = "DELETE FROM pessoa WHERE id = ?";
        Connection conn = Conexao.conectar();

        if (conn != null) {
            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, id);
                int linhasDeletadas = stmt.executeUpdate();
                if (linhasDeletadas > 0) {
                    System.out.println("Pessoa deletada com sucesso!");
                } else {
                    System.out.println("Nenhuma pessoa encontrada com esse ID!");
                }
            } catch (SQLException e) {
                System.err.println("Erro ao deletar pessoa!");
                e.printStackTrace();
            } finally {
                Conexao.fecharConexao(conn);
            }
        }
    }
}