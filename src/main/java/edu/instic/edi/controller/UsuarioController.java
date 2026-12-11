package edu.instic.edi.controller;

import edu.instic.edi.dao.UsuarioDAO;
import edu.instic.edi.database.DbConnection;
import edu.instic.edi.model.entities.Usuario;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class UsuarioController {
    public static void inserir(){
        Usuario usuario = new Usuario("Fernando Eduardo", "020133521KS059", "aluno", "sem_acesso", null);
        try ( Connection conexao = DbConnection.obterConexao();) {
            UsuarioDAO usuarioDAO = new UsuarioDAO();
            usuarioDAO.inserir(usuario, conexao);

            System.out.println("Usuário adicionado");
        } catch (SQLException e) {
            System.out.println("Erro ao inserir usuário: "+e.getMessage());
        }
    }

    public static Usuario buscarPorId(int id){
        Usuario usuario = null;
       try ( Connection conexao = DbConnection.obterConexao();) {
           UsuarioDAO usuarioDAO = new UsuarioDAO();
           usuario = usuarioDAO.buscarPorId(1, conexao);
       } catch (SQLException e) {
           System.out.println("Erro ao buscar usuário: "+e.getMessage());
       }
       return usuario;
    }

    public static List<Usuario> listarTodos(){
        List<Usuario> lista = null;
        try ( Connection conexao = DbConnection.obterConexao();) {
            UsuarioDAO usuarioDAO = new UsuarioDAO();
            lista = usuarioDAO.listarTodos(conexao);
        } catch (SQLException e) {
            System.out.println("Erro ao buscar lista de usuários: "+e.getMessage());
        }
        return lista;
    }

}
