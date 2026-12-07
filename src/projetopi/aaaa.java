/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetopi;

import java.util.Scanner;

public class aaaa {
    public class Main {

    static Scanner ler = new Scanner(System.in);

    static int totalclientes = 0;
    static int totalcontatos = 0;

    static String[][] clientes = new String[0][8];
    static String[][] contatos = new String[0][5];

    public static void main(String[] args) {

        int menu;

        System.out.println("\n##### SEJA BEM-VINDO #####");

        do {
            System.out.println("\n1 - Gerenciar clientes");
            System.out.println("2 - Gerenciar contatos");
            System.out.println("3 - Relatorios");
            System.out.println("0 - Sair");

            System.out.print("Escolha: ");
            menu = Integer.parseInt(ler.nextLine());

            switch (menu) {

                case 1:
                    menuClientes();
                    break;

                case 2:
                    menuContatos();
                    break;

                case 3:
                    Relatorios();
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while (menu != 0);
    }

    // ================= CLIENTES =================

    public static void menuClientes() {

        int opcao;

        do {
            System.out.println("\n--- MENU CLIENTES ---");
            System.out.println("1 - Incluir cliente");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Consultar cliente por codigo");
            System.out.println("4 - Alterar cliente");
            System.out.println("5 - Apagar cliente");
            System.out.println("6 - Ordenar por nome");
            System.out.println("0 - Voltar");

            System.out.print("Escolha: ");
            opcao = Integer.parseInt(ler.nextLine());

            switch (opcao) {

                case 1:
                    incluirCliente();
                    break;

                case 2:
                    listarClientesTabela();
                    break;

                case 3:
                    consultarClientePorCodigo();
                    break;

                case 4:
                    alterarCliente();
                    break;

                case 5:
                    apagarCliente();
                    break;

                case 6:
                    ordenarClientesPorNome();
                    listarClientesTabela();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    public static void incluirCliente() {

        int maiorCodigo = 0;

        for (int i = 0; i < clientes.length; i++) {

            int codigo = Integer.parseInt(clientes[i][0]);

            if (codigo > maiorCodigo) {
                maiorCodigo = codigo;
            }
        }

        int novoCodigo = maiorCodigo + 1;

        String[][] novaMatriz = new String[clientes.length + 1][8];

        for (int i = 0; i < clientes.length; i++) {
            copiarLinha(clientes, i, novaMatriz, i);
        }

        clientes = novaMatriz;

        int linha = clientes.length - 1;

        clientes[linha][0] = String.valueOf(novoCodigo);

        System.out.print("Nome: ");
        clientes[linha][1] = ler.nextLine();

        System.out.print("CPF ou CNPJ: ");
        clientes[linha][2] = ler.nextLine();

        System.out.print("Data de nascimento: ");
        clientes[linha][3] = ler.nextLine();

        System.out.print("Sexo (M/F): ");
        clientes[linha][4] = ler.nextLine().toUpperCase();

        System.out.print("Cidade: ");
        clientes[linha][5] = ler.nextLine();

        System.out.print("Estado (UF): ");
        clientes[linha][6] = ler.nextLine().toUpperCase();

        System.out.print("Status (ATIVO/INATIVO): ");
        clientes[linha][7] = ler.nextLine().toUpperCase();

        totalclientes++;

        System.out.println("Cliente cadastrado!");
        System.out.println("Codigo gerado: " + novoCodigo);
    }

    public static void listarClientesTabela() {

        if (clientes.length == 0) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        System.out.println("\nCodigo | Nome | CPF/CNPJ | Nascimento | Sexo | Cidade | Estado | Status");

        for (int i = 0; i < clientes.length; i++) {

            System.out.printf("%-6s | %-20s | %-14s | %-10s | %-4s | %-15s | %-6s | %-8s%n",
                    clientes[i][0],
                    clientes[i][1],
                    clientes[i][2],
                    clientes[i][3],
                    clientes[i][4],
                    clientes[i][5],
                    clientes[i][6],
                    clientes[i][7]);
        }
    }

    public static int buscarClientePorCodigo(String codigo) {

        for (int i = 0; i < clientes.length; i++) {

            if (clientes[i][0].equals(codigo)) {
                return i;
            }
        }

        return -1;
    }

    public static void consultarClientePorCodigo() {

        System.out.print("Digite o codigo do cliente: ");
        String codigo = ler.nextLine();

        int posicao = buscarClientePorCodigo(codigo);

        if (posicao == -1) {
            System.out.println("Cliente nao encontrado!");
            return;
        }

        System.out.println("\nCliente encontrado:");

        for (int j = 0; j < 8; j++) {
            System.out.println(clientes[posicao][j]);
        }
    }

    public static void alterarCliente() {

        listarClientesTabela();

        System.out.print("Digite o codigo do cliente: ");
        String codigo = ler.nextLine();

        int posicao = buscarClientePorCodigo(codigo);

        if (posicao == -1) {
            System.out.println("Cliente nao encontrado!");
            return;
        }

        System.out.print("Novo nome: ");
        clientes[posicao][1] = ler.nextLine();

        System.out.print("Novo CPF/CNPJ: ");
        clientes[posicao][2] = ler.nextLine();

        System.out.print("Nova data de nascimento: ");
        clientes[posicao][3] = ler.nextLine();

        System.out.print("Novo sexo: ");
        clientes[posicao][4] = ler.nextLine().toUpperCase();

        System.out.print("Nova cidade: ");
        clientes[posicao][5] = ler.nextLine();

        System.out.print("Novo estado: ");
        clientes[posicao][6] = ler.nextLine().toUpperCase();

        System.out.print("Novo status: ");
        clientes[posicao][7] = ler.nextLine().toUpperCase();

        System.out.println("Cliente alterado com sucesso!");
    }

    public static void apagarCliente() {

        listarClientesTabela();

        System.out.print("Digite o codigo do cliente: ");
        String codigo = ler.nextLine();

        int posicao = buscarClientePorCodigo(codigo);

        if (posicao == -1) {
            System.out.println("Cliente nao encontrado!");
            return;
        }

        System.out.print("Confirma exclusao? (S/N): ");
        String confirmacao = ler.nextLine().toUpperCase();

        if (!confirmacao.equals("S")) {
            System.out.println("Exclusao cancelada.");
            return;
        }

        // Remover cliente

        String[][] novaMatriz = new String[clientes.length - 1][8];

        int novaPosicao = 0;

        for (int i = 0; i < clientes.length; i++) {

            if (i != posicao) {
                copiarLinha(clientes, i, novaMatriz, novaPosicao);
                novaPosicao++;
            }
        }

        clientes = novaMatriz;

        // Remover contatos relacionados ao cliente

        int quantidade = 0;

        for (int i = 0; i < contatos.length; i++) {

            if (!contatos[i][1].equals(codigo)) {
                quantidade++;
            }
        }

        String[][] novosContatos = new String[quantidade][5];

        novaPosicao = 0;

        for (int i = 0; i < contatos.length; i++) {

            if (!contatos[i][1].equals(codigo)) {
                copiarLinha(contatos, i, novosContatos, novaPosicao);
                novaPosicao++;
            }
        }

        contatos = novosContatos;

        totalclientes = clientes.length;
        totalcontatos = contatos.length;

        System.out.println("Cliente e seus contatos foram removidos!");
    }

    public static void ordenarClientesPorNome() {

        for (int i = 0; i < clientes.length - 1; i++) {

            for (int j = 0; j < clientes.length - 1 - i; j++) {

                if (compararNomeCharPorChar(
                        clientes[j][1],
                        clientes[j + 1][1]) > 0) {

                    trocarLinhas(clientes, j, j + 1);
                }
            }
        }

        System.out.println("Clientes ordenados por nome!");
    }

    public static int compararNomeCharPorChar(String nome1, String nome2) {

        String s1 = nome1.toUpperCase();
        String s2 = nome2.toUpperCase();

        int menor = Math.min(s1.length(), s2.length());

        for (int i = 0; i < menor; i++) {

            if (s1.charAt(i) != s2.charAt(i)) {
                return s1.charAt(i) - s2.charAt(i);
            }
        }

        return s1.length() - s2.length();
    }

    // ================= CONTATOS =================

    public static void menuContatos() {

        int opcao;

        do {
            System.out.println("\n--- MENU CONTATOS ---");
            System.out.println("1 - Incluir contato");
            System.out.println("2 - Listar todos os contatos");
            System.out.println("3 - Listar contatos de um cliente");
            System.out.println("4 - Alterar contato");
            System.out.println("5 - Apagar contato");
            System.out.println("0 - Voltar");

            System.out.print("Escolha: ");
            opcao = Integer.parseInt(ler.nextLine());

            switch (opcao) {

                case 1:
                    incluirContato();
                    break;

                case 2:
                    listarContatosTabela();
                    break;

                case 3:
                    listarContatosDeUmCliente();
                    break;

                case 4:
                    alterarContato();
                    break;

                case 5:
                    apagarContato();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);
    }

    public static void incluirContato() {

        System.out.print("Digite o codigo do cliente: ");
        String codigoCliente = ler.nextLine();

        int posicao = buscarClientePorCodigo(codigoCliente);

        if (posicao == -1) {
            System.out.println("Cliente nao encontrado!");
            return;
        }

        System.out.println("Cliente: " + clientes[posicao][1]);

        String tipo = escolherTipoContato();

        if (tipo == null) {
            return;
        }

        System.out.print("Digite o valor do contato: ");
        String valor = ler.nextLine();

        int maiorCodigo = 0;

        for (int i = 0; i < contatos.length; i++) {

            int codigo = Integer.parseInt(contatos[i][0]);

            if (codigo > maiorCodigo) {
                maiorCodigo = codigo;
            }
        }

        int novoCodigo = maiorCodigo + 1;

        // Aumentar matriz

        String[][] novaMatriz = new String[contatos.length + 1][5];

        for (int i = 0; i < contatos.length; i++) {
            copiarLinha(contatos, i, novaMatriz, i);
        }

        contatos = novaMatriz;

        int linha = contatos.length - 1;

        // Colunas:
        // 0 Codigo do contato
        // 1 Codigo do cliente
        // 2 Tipo
        // 3 Valor
        // 4 Status

        contatos[linha][0] = String.valueOf(novoCodigo);
        contatos[linha][1] = codigoCliente;
        contatos[linha][2] = tipo;
        contatos[linha][3] = valor;
        contatos[linha][4] = "ATIVO";

        totalcontatos++;

        System.out.println("Contato cadastrado!");
        System.out.println("Codigo do contato: " + novoCodigo);
    }

    public static String escolherTipoContato() {

        System.out.println("\n--- TIPOS DE CONTATO ---");
        System.out.println("1 - Telefone");
        System.out.println("2 - WhatsApp");
        System.out.println("3 - Email");
        System.out.println("4 - Instagram");
        System.out.println("5 - Site");
        System.out.println("6 - LinkedIn");
        System.out.println("7 - Outro");

        System.out.print("Escolha: ");

        int opcao = Integer.parseInt(ler.nextLine());

        switch (opcao) {

            case 1:
                return "Telefone";

            case 2:
                return "WhatsApp";

            case 3:
                return "Email";

            case 4:
                return "Instagram";

            case 5:
                return "Site";

            case 6:
                return "LinkedIn";

            case 7:
                return "Outro";

            default:
                System.out.println("Opcao invalida!");
                return null;
        }
    }

    public static void listarContatosTabela() {

        if (contatos.length == 0) {
            System.out.println("Nenhum contato cadastrado.");
            return;
        }

        System.out.println("\nCodCont | CodCli | Nome Cliente | Tipo | Valor | Status");

        for (int i = 0; i < contatos.length; i++) {

            String nomeCliente = "Nao encontrado";

            int posicao = buscarClientePorCodigo(contatos[i][1]);

            if (posicao != -1) {
                nomeCliente = clientes[posicao][1];
            }

            System.out.printf("%-7s | %-6s | %-20s | %-10s | %-20s | %-8s%n",
                    contatos[i][0],
                    contatos[i][1],
                    nomeCliente,
                    contatos[i][2],
                    contatos[i][3],
                    contatos[i][4]);
        }
    }

    public static void listarContatosDeUmCliente() {

        System.out.print("Digite o codigo do cliente: ");
        String codigo = ler.nextLine();

        int posicao = buscarClientePorCodigo(codigo);

        if (posicao == -1) {
            System.out.println("Cliente nao encontrado!");
            return;
        }

        System.out.println("\nCliente: " + clientes[posicao][1]);

        boolean encontrou = false;

        for (int i = 0; i < contatos.length; i++) {

            if (contatos[i][1].equals(codigo)) {

                if (contatos[i][4].equals("ATIVO")) {

                    System.out.println(
                            "Codigo: " + contatos[i][0]
                            + " | Tipo: " + contatos[i][2]
                            + " | Valor: " + contatos[i][3]
                            + " | Status: " + contatos[i][4]);

                    encontrou = true;
                }
            }
        }

        if (!encontrou) {
            System.out.println("Esse cliente nao possui contatos ativos!");
        }
    }

    public static int buscarContatoPorCodigo(String codigo) {

        for (int i = 0; i < contatos.length; i++) {

            if (contatos[i][0].equals(codigo)) {
                return i;
            }
        }

        return -1;
    }

    public static void alterarContato() {

        System.out.print("Digite o codigo do contato: ");
        String codigo = ler.nextLine();

        int posicao = buscarContatoPorCodigo(codigo);

        if (posicao == -1) {
            System.out.println("Contato nao encontrado!");
            return;
        }

        System.out.println("Tipo atual: " + contatos[posicao][2]);
        System.out.println("Valor atual: " + contatos[posicao][3]);

        String tipo = escolherTipoContato();

        if (tipo == null) {
            return;
        }

        System.out.print("Digite o novo valor: ");
        String valor = ler.nextLine();

        contatos[posicao][2] = tipo;
        contatos[posicao][3] = valor;

        System.out.println("Contato alterado com sucesso!");
    }

    public static void apagarContato() {

        System.out.print("Digite o codigo do contato: ");
        String codigo = ler.nextLine();

        int posicao = buscarContatoPorCodigo(codigo);

        if (posicao == -1) {
            System.out.println("Contato nao encontrado!");
            return;
        }

        if (contatos[posicao][4].equals("INATIVO")) {
            System.out.println("Contato ja esta inativo!");
            return;
        }

        System.out.println("Tipo: " + contatos[posicao][2]);
        System.out.println("Valor: " + contatos[posicao][3]);

        System.out.print("Deseja apagar? (S/N): ");
        String confirmacao = ler.nextLine().toUpperCase();

        if (confirmacao.equals("S")) {

            contatos[posicao][4] = "INATIVO";

            System.out.println("Contato apagado com sucesso!");

        } else {
            System.out.println("Operacao cancelada!");
        }
    }

    // ================= FUNCOES AUXILIARES =================

    public static void copiarLinha(
            String[][] origem,
            int linhaOrigem,
            String[][] destino,
            int linhaDestino) {

        for (int j = 0; j < origem[linhaOrigem].length; j++) {
            destino[linhaDestino][j] = origem[linhaOrigem][j];
        }
    }

    public static void trocarLinhas(
            String[][] matriz,
            int linha1,
            int linha2) {

        String[] temporaria = matriz[linha1];

        matriz[linha1] = matriz[linha2];

        matriz[linha2] = temporaria;
    }

    public static void Relatorios() {

        totalclientes = clientes.length;

        totalcontatos = 0;

        int ativos = 0;
        int inativos = 0;

        for (int i = 0; i < contatos.length; i++) {

            if (contatos[i][4].equals("ATIVO")) {
                ativos++;
            } else {
                inativos++;
            }

            totalcontatos++;
        }

        System.out.println("\n===== RELATORIOS =====");

        System.out.println("Total de clientes: " + totalclientes);

        System.out.println("Total de contatos: " + totalcontatos);

        System.out.println("Contatos ativos: " + ativos);

        System.out.println("Contatos inativos: " + inativos);
    }
}

}
