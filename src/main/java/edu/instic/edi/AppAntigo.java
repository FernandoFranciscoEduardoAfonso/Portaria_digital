//package edu.instic.edi;
//
//import edu.instic.edi.controller.LoginController;
//import edu.instic.edi.controller.UsuarioController;
//import edu.instic.edi.model.entities.Login;
//import edu.instic.edi.model.entities.Usuario;
//import java.util.List;
//
//public class AppAntigo {
//    public static void main(String[] args){
//
//        System.out.println("Testar a base de dados: ");
////        DatabaseManager.reiniciarBaseDados();
//
////        UsuarioController.inserir();
//        List<Usuario> users = UsuarioController.listarTodos();
//        for(Usuario user:users)
//            System.out.println("ID: " + user.getId() + " | Nome: " + user.getNome() + " | NIF: " + user.getNif() + " | Perfil: " + user.getPerfil() + " | Acesso: " + user.getAcesso());
//
//        List<Login> logins = LoginController.listarTodos();
//        for(Login login:logins)
//            System.out.println("ID: " + login.getId() + " | Username: " + login.getUsername() + " | Senha: " + login.getSenhaHash());
//
//        LoginController.iniciarSessao("admin", "*admin#");
//        Login logado = LoginController.buscarUsuarioLogado();
//        System.out.println("Usuário logado: "+logado.getIdUsuario());
//
//        LoginController.terminarSessao();
//    }
//}
