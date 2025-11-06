package com.vianna;

import com.vianna.model.Usuario;
import com.vianna.service.UsuarioService;

public class Main {
    public static void main(String[] args) {

        System.out.println("--- [1. INICIANDO SERVICE] ---");
        UsuarioService usuarioService = new UsuarioService();

        // ----------------------------------------------------------------



        System.out.println("\n[2. CRIANDO NOVO USUÁRIO]");

        Usuario usuarioCadastro = new Usuario(1 ,
                "jose" ,
                "jose@gmail.com" ,
                "123456"
        );

        usuarioService.cadastrarUsuario(usuarioCadastro);


        // ----------------------------------------------------------------


        System.out.println("\n[3. BUSCANDO USUÁRIO POR EMAIL]");

        String emailBusca = "jose@gmail.com";

        usuarioService.buscarUsuarioPorEmail(emailBusca);



        // ----------------------------------------------------------------



        System.out.println("\n[4. ALTERANDO USUARIO]");

        Usuario alterarUsuario = new  Usuario(
                "Josefino Claudio" ,
                null ,
                null
        );
        int idOriginal = 1;
        usuarioService.editarUsuario( idOriginal , alterarUsuario);



        // ----------------------------------------------------------------


        System.out.println("\n[4. DELETANDO USUARIO]");

        int idDeletar = 1;

        usuarioService.removerUsuario(idDeletar);



        // -----------------------------------(OPCIONAL - Descomente)-------------------


        // Selecione um e Descomente.

        //        usuarioService.criarTabelaUsuario();
        //        usuarioService.criarTabelaUsuarioAutoIncrement();
    }
}