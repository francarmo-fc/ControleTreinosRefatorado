package main;

import model.Usuario;
import model.Treino;
import model.Exercicio;
import model.RegistroTreino;
import service.UsuarioService;
import service.TreinoService;
import service.ExercicioService;
import service.RegistroTreinoService;

public class Main {

    public static void main(String[] args) {

        UsuarioService usuarioService = new UsuarioService();
        TreinoService treinoService = new TreinoService();
        ExercicioService exercicioService = new ExercicioService();
        RegistroTreinoService registroService = new RegistroTreinoService();

        System.out.println("Sistema ControleTreinos Refatorado");

        // Testes de consulta
        System.out.println("\n--- Testes de consulta ---");

        try {
            System.out.println("Usuarios: " + usuarioService.listar().size());
            System.out.println("Treinos: " + treinoService.listar().size());
            System.out.println("Exercicios: " + exercicioService.listar().size());
            System.out.println("Registros: " + registroService.listar().size());

            System.out.println("Consultas realizadas com sucesso!");

        } catch (Exception e) {
            System.out.println("Erro na consulta: " + e.getMessage());
        }

        // Teste de usuario
        System.out.println("\n--- Teste de usuario ---");

        try {
            Usuario usuario = new Usuario();
            usuario.setNome("");
            usuario.setEmail("teste@email.com");

            usuarioService.cadastrar(usuario);
            System.out.println("Falha na validacao.");

        } catch (IllegalArgumentException e) {
            System.out.println("Validacao funcionando: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // Teste de treino
        System.out.println("\n--- Teste de treino ---");

        try {
            Treino treino = new Treino();
            treino.setNome("");

            treinoService.cadastrar(treino);
            System.out.println("Falha na validacao.");

        } catch (IllegalArgumentException e) {
            System.out.println("Validacao funcionando: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // Teste de exercicio
        System.out.println("\n--- Teste de exercicio ---");

        try {
            Exercicio exercicio = new Exercicio();
            exercicio.setNome("");

            exercicioService.cadastrar(exercicio);
            System.out.println("Falha na validacao.");

        } catch (IllegalArgumentException e) {
            System.out.println("Validacao funcionando: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // Teste de registro
        System.out.println("\n--- Teste de registro ---");

        try {
            RegistroTreino registro = new RegistroTreino();
            registro.setUsuarioId(0);
            registro.setTreinoId(1);

            registroService.cadastrar(registro);
            System.out.println("Falha na validacao.");

        } catch (IllegalArgumentException e) {
            System.out.println("Validacao funcionando: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.println("\nTestes finalizados.");
    }
}