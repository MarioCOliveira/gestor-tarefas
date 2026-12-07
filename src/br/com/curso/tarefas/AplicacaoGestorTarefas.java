package br.com.curso.tarefas;

import java.math.BigDecimal;
import java.time.LocalDate;

import br.com.curso.tarefas.dominio.GestorTarefas;
import br.com.curso.tarefas.dominio.Responsavel;
import br.com.curso.tarefas.dominio.Tarefa;
import br.com.curso.tarefas.dominio.TarefaComum;
import br.com.curso.tarefas.dominio.TarefaUrgente;

public class AplicacaoGestorTarefas {

    public static void main(String[] args) {
        System.out.println("=== GESTOR DE TAREFAS ===");
        System.out.println("Modelo orientado a objetos inicializado.");
        System.out.println();
        String operacao = "CONSULTAR";
        Responsavel responsavel = new Responsavel();
        responsavel.cadastrar("F12345", "Marina Souza");

        System.out.println("- um novo responsável foi criado:");
        System.out.println("Responsável: " + responsavel.obterNome());
        System.out.println("Matrícula: " + responsavel.obterMatricula());
        System.out.println("Ativo: " + responsavel.estaAtivo());
        System.out.println();

        TarefaComum tarefaRevisarRequisitos = new TarefaComum();
        tarefaRevisarRequisitos.cadastrarTarefaComum(
                "TAR-001",
                "Revisar requisitos",
                "Conferir os requisitos do projeto",
                3,
                LocalDate.of(2026, 10, 10),
                new BigDecimal("150.00"),
                responsavel);

        TarefaComum tarefaImplementarTela = new TarefaComum();
        tarefaImplementarTela.cadastrarTarefaComum(
                "TAR-002",
                "Implementar a tela inicial",
                "Criar a estrutura visual inicial",
                2,
                LocalDate.of(2026, 10, 12),
                new BigDecimal("300.00"),
                responsavel);

        TarefaUrgente tarefaValidarAplicacao = new TarefaUrgente();
        tarefaValidarAplicacao.cadastrarTarefaUrgente(
                "TAR-003",
                "Corrigir falha de validação",
                "Corrigir a falha antes da publicação",
                1,
                LocalDate.of(2026, 10, 8),
                new BigDecimal("500.00"),
                responsavel,
                "Publicação bloqueada");

        System.out.println("- Três novas tarefas foram criadas");
        System.out.println("  > " + tarefaRevisarRequisitos.obterTitulo());
        System.out.println("  > " + tarefaImplementarTela.obterTitulo());
        System.out.println("  > " + tarefaValidarAplicacao.obterTitulo());
        System.out.println();

        GestorTarefas gestor = new GestorTarefas();

        gestor.adicionarTarefa(tarefaRevisarRequisitos);
        gestor.adicionarTarefa(tarefaImplementarTela);
        gestor.adicionarTarefa(tarefaValidarAplicacao);
        System.out.println("Foram adicionadas tarefas ao Gestor!");
        System.out.println(
                "Quantidade de tarefas: " + gestor.obterQuantidadeTarefas());

        gestor.exibirResumo();
        System.out.println();

        Tarefa encontrada = gestor.buscarPorCodigo("TAR-002");

        if (encontrada != null) {
            System.out.println("Encontrada: " + encontrada.obterTitulo());
        }

        Tarefa inexistente = gestor.buscarPorCodigo("TAR-999");

        if (inexistente == null) {
            System.out.println("Tarefa TAR-999 não encontrada.");
            System.out.println();
        }

        gestor.exibirTarefasDoResponsavel("F12345");

        Tarefa tarefaSelecionada = tarefaRevisarRequisitos;

        Tarefa prioritaria = gestor.buscarMaiorPrioridade();

        if (prioritaria != null) {
            tarefaSelecionada = tarefaValidarAplicacao;

            System.out.println("Próxima tarefa: " + prioritaria.obterTitulo());
            System.out.println();
        }

        responsavel.desativar();
        System.out.println(" > Início da tarefa " + tarefaSelecionada.obterTitulo());
        System.out.println();

        boolean iniciou = tarefaSelecionada.iniciar();

        if (iniciou) {
            System.out.println("Tarefa iniciada.");
        } else {
            System.out.println("Tarefa não iniciada: responsável inativo.");
        }

        responsavel.ativar();
        iniciou = tarefaSelecionada.iniciar();
        System.out.println();
        System.out.println(" > Início da tarefa " + tarefaSelecionada.obterTitulo());

        if (iniciou) {
            System.out.println("Tarefa iniciada.");
        } else {
            System.out.println("Tarefa não iniciada: responsável inativo.");
        }

        for (int hora = 1; hora <= 3; hora++) {
            boolean registrou = tarefaSelecionada.registrarHoraTrabalhada();

            if (registrou) {
                System.out.println(
                        "Hora registrada: "
                                + tarefaSelecionada.obterHorasRealizadas());
            }
        }

        System.out.println();
        System.out.println(tarefaSelecionada.obterSituacao());

        System.out.println(
                "Tarefas pendentes: " + gestor.contarPendentes()
        );

        gestor.iniciarTarefasPendentes();
        System.out.println("Início das tarefas pendentes!");
        gestor.exibirResumo();

        tarefaSelecionada = tarefaImplementarTela;

        System.out.println();
        System.out.println(" > Início da tarefa " + tarefaSelecionada.obterTitulo());
        System.out.println();

        iniciou = tarefaSelecionada.iniciar();

        if (iniciou) {
            System.out.println("Tarefa iniciada.");
        } else {
            System.out.println("Tarefa não iniciada: responsável inativo.");
        }
        System.out.println();

        while (!tarefaSelecionada.estaConcluida()) {
            tarefaSelecionada.registrarHoraTrabalhada();

            System.out.println(
                    tarefaSelecionada.obterTitulo()
                            + ": "
                            + tarefaSelecionada.obterHorasRealizadas()
                            + " hora(s)");
        }

        tarefaSelecionada = tarefaValidarAplicacao;

        if (tarefaSelecionada.estaConcluida()){
            tarefaSelecionada = tarefaRevisarRequisitos;

        }

        System.out.println();
        System.out.println(" > Início da tarefa " + tarefaSelecionada.obterTitulo());

        System.out.println();

        int tentativa = 1;
        boolean tarefaIniciada;

        do {
            tarefaIniciada = tarefaSelecionada.iniciar();
            System.out.println("Tentativa de início: " + tentativa);
            tentativa++;
        } while (!tarefaIniciada && tentativa <= 3);

        boolean concluiu = tarefaSelecionada.concluir();

        if (concluiu) {
            System.out.println("Validação concluída.");
        }

        switch (operacao) {
            case "INICIAR":
                System.out.println("Operação escolhida: iniciar tarefa.");
                break;
            case "CONCLUIR":
                System.out.println("Operação escolhida: concluir tarefa.");
                break;
            case "CONSULTAR":
                System.out.println("Operação escolhida: consultar tarefa.");
                break;
            default:
                System.out.println("Operação desconhecida.");
        }
        System.out.println();
        System.out.println("MEU Resumo final das atividades:");
        System.out.println("Objetos criados:");
        System.out.println("- um responsável: " + responsavel.obterNome());
        System.out.println(
                "- tarefa: " + tarefaRevisarRequisitos.obterCodigo() + " - " + tarefaRevisarRequisitos.obterTitulo());
        System.out.println(
                "- tarefa: " + tarefaImplementarTela.obterCodigo() + " - " + tarefaImplementarTela.obterTitulo());
        System.out.println(
                "- tarefa: " + tarefaValidarAplicacao.obterCodigo() + " - " + tarefaValidarAplicacao.obterTitulo());

        System.out.println();
        System.out.println("=== RESUMO FINAL ===");
        System.out.println(
                tarefaRevisarRequisitos.obterCodigo()
                        + " - "
                        + tarefaRevisarRequisitos.obterTitulo()
                        + " - "
                        + tarefaRevisarRequisitos.obterSituacao());

        System.out.println(
                tarefaImplementarTela.obterCodigo()
                        + " - "
                        + tarefaImplementarTela.obterTitulo()
                        + " - "
                        + tarefaImplementarTela.obterSituacao());

        System.out.println(
                tarefaValidarAplicacao.obterCodigo()
                        + " - "
                        + tarefaValidarAplicacao.obterTitulo()
                        + " - "
                        + tarefaValidarAplicacao.obterSituacao());
        System.out.println();
        System.out.println("As três tarefas são objetos distintos da classe Tarefa.");

    }

}
