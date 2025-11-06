package com.vianna.service;

import com.vianna.dao.UsuarioDAO;
import com.vianna.dao2versao.UsuarioDAOAutoIncrement;
import com.vianna.model.Usuario;

public class UsuarioService {

    public boolean cadastrarUsuario(Usuario usuarioCadastro) {
        System.out.println("--- [ INICIANDO JDBC PARA CADASTRO ] ---");

        UsuarioDAO usuarioDAO = new UsuarioDAO();
        boolean retorno = usuarioDAO.criarUsuario(usuarioCadastro);

        if (retorno) {
            System.out.println("OK: Usuário '" + usuarioCadastro.getNome() + "' criado com sucesso.");
        } else {
            System.out.println("FALHA: Não foi possível criar o usuário.");
        }

        return retorno;
    }

    public boolean removerUsuario(int idDeletar) {
        System.out.println("--- [ INICIANDO JDBC PARA REMOCAO ] ---");

        UsuarioDAO usuarioDAO = new UsuarioDAO();
        boolean successoDeletar = usuarioDAO.deletarUsuarioPorId(idDeletar);

        if(successoDeletar)
            System.out.println("USUARIO DELETADO COM SUCCESO ! ID:" + idDeletar);
        else
            System.out.println("USUARIO NAO ENCONTRADO PARA DELETAR!");

        return successoDeletar;
    }

    public boolean editarUsuario(int id , Usuario usuarioEdicao) {
        System.out.println("--- [ INICIANDO JDBC PARA EDITAR ] ---");

        UsuarioDAO usuarioDAO = new UsuarioDAO();
        boolean successoAlterar = usuarioDAO.alterarUsuario(id , usuarioEdicao);

        if(successoAlterar){
            System.out.println("Sucesso ao Alterar! \n Verificando Alteracoes...");
            Usuario usuarioAlterado = usuarioDAO.buscarUsuarioPorId(1);
            System.out.println(usuarioAlterado);
        }else{
            System.out.println("Nao foi possivel Alterar!");
        }
        return successoAlterar;
    }

    public Usuario buscarUsuarioPorEmail(String emailBusca) {
        System.out.println("--- [ INICIANDO JDBC PARA BUSCAR ] ---");

        UsuarioDAO usuarioDAO = new UsuarioDAO();
        Usuario usuarioRetornado = usuarioDAO.buscarUsuarioPorEmail(emailBusca);

        if (usuarioRetornado != null) {
            System.out.println("OK: Usuário encontrado!");
            System.out.println(usuarioRetornado);
        } else {
            System.out.println("FALHA: Usuário com e-mail '" + emailBusca + "' não encontrado.");
        }

        return usuarioRetornado;
    }


    public void criarTabelaUsuario(){

        System.out.println("--- [ INICIANDO JDBC PARA CRIAR TABELA SEM AUTOINCREMENT NO ID ] ---");

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        usuarioDAO.criarTabelaUsuario();
    }

    public void criarTabelaUsuarioAutoIncrement(){

        System.out.println("--- [ INICIANDO JDBC PARA CRIAR TABELA COM AUTOINCREMENT NO ID ] ---");

        UsuarioDAOAutoIncrement usuarioDAO = new UsuarioDAOAutoIncrement();

        usuarioDAO.criarTabelaUsuarioAutoIncrement();
    }
}
