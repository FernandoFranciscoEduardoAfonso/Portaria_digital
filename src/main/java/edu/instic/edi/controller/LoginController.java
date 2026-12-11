package edu.instic.edi.controller;

import edu.instic.edi.dao.LoginDAO;
import edu.instic.edi.database.DbConnection;
import edu.instic.edi.model.entities.Login;
import edu.instic.edi.view.Layouts.AdminLayout;
import edu.instic.edi.view.Navegador;
import edu.instic.edi.view.components.Alerta;
import javafx.scene.control.Alert;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class LoginController {
    public static void iniciarSessao(Navegador navegador, String username, String senha){
        try ( Connection conexao = DbConnection.obterConexao();) {
            LoginDAO loginDAO = new LoginDAO();
            Login login = loginDAO.buscarPorUsername(username, conexao);

            if(login==null){
                Alerta.alerta(Alert.AlertType.CONFIRMATION,"Erro de Login", "Nome de usuário ou senha inválidos.");
                return;
            }

            if(!login.getSenhaHash().equals(senha)){
                Alerta.alerta(Alert.AlertType.CONFIRMATION,"Erro de Login", "Nome de usuário ou senha inválidos.");
                return;
            }

            loginDAO.manterLogado(login.getUsername(), conexao);
            System.out.println("Sessão iniciada");

            // Navega para o painel de Admin
            Alerta.alerta(Alert.AlertType.INFORMATION, "Sessão iniciada", "Bem-vindo, "+login.getNomeUsuario());
            if(login.getIdUsuario() == 1){
                AdminLayout adminLayout = new AdminLayout();
                navegador.navegarPara(adminLayout);
            }else{

            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void terminarSessao(){
        try ( Connection conexao = DbConnection.obterConexao();) {
            LoginDAO loginDAO = new LoginDAO();
            loginDAO.deslogar(conexao);
            System.out.println("Sessão terminada");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static Login buscarUsuarioLogado(){
        Login login = null;
        try ( Connection conexao = DbConnection.obterConexao();) {
            LoginDAO loginDAO = new LoginDAO();
            login = loginDAO.buscarLogado(conexao);
        } catch (SQLException e) {
            System.out.println("Erro ao buscar usuário logado: "+e.getMessage());
        }
        return login;
    }

    public static Login buscarPorId(int id){
        Login login = null;
       try ( Connection conexao = DbConnection.obterConexao();) {
           LoginDAO loginDAO = new LoginDAO();
           login = loginDAO.buscarPorId(1, conexao);
       } catch (SQLException e) {
           System.out.println("Erro ao buscar login: "+e.getMessage());
       }
       return login;
    }

    public static List<Login> listarTodos(){
        List<Login> lista = null;
        try ( Connection conexao = DbConnection.obterConexao();) {
            LoginDAO loginDAO = new LoginDAO();
            lista = loginDAO.listarTodos(conexao);
        } catch (SQLException e) {
            System.out.println("Erro ao buscar lista de logins: "+e.getMessage());
        }
        return lista;
    }

}
