/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projetopi;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class ProjetoPIFinal {
    public static String[][] menuClientes(Scanner leia, String[][] clientes, String[][] contatos) {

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
            System.out.print("Escolha uma opcao: ");

            opcao = Integer.parseInt(leia.nextLine());

            switch (opcao) {

                case 1:
                    clientes = incluirCliente(leia, clientes);
                    break;

                case 2:
                    listarClientesTabela(clientes);
                    break;

                case 3:
                    consultarClientePorCodigo(leia, clientes);
                    break;

                case 4:
                    alterarCliente(leia, clientes);
                    break;

                case 5:
                    String codigoExcluido = apagarCliente(leia, clientes);

                    if (codigoExcluido != null) {
                        clientes = removerLinhaCliente(clientes, codigoExcluido);
                        removerContatosDoCliente(contatos, codigoExcluido);

                        System.out.println("Cliente e seus contatos foram removidos/desativados!");
                    }
                    break;

                case 6:
                    ordenarClientesPorNome(clientes);
                    System.out.println("Clientes ordenados por nome!");
                    listarClientesTabela(clientes);
                    break;

                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);

        return clientes;
    }

  

    public static String[][] aumentarMatrizClientes(String[][] clientes) {

        String[][] novaMatriz = new String[clientes.length + 1][8];

        for (int i = 0; i < clientes.length; i++) {
            copiarLinha(clientes, i, novaMatriz, i);
        }

        return novaMatriz;
    }

    public static String[][] incluirCliente(Scanner leia, String[][] clientes) {

        int maiorCodigo = 0;

        for (int i = 0; i < clientes.length; i++) {

            if (clientes[i][0] != null) {
                int codAtual = Integer.parseInt(clientes[i][0]);

                if (codAtual > maiorCodigo) {
                    maiorCodigo = codAtual;
                }
            }
        }

        int novoCodigo = maiorCodigo + 1;

        clientes = aumentarMatrizClientes(clientes);

        int novaLinha = clientes.length - 1;

        clientes[novaLinha][0] = String.valueOf(novoCodigo);

        System.out.print("Nome: ");
        clientes[novaLinha][1] = leia.nextLine();

        System.out.print("CPF ou CNPJ: ");
        clientes[novaLinha][2] = leia.nextLine();

        System.out.print("Data de nascimento: ");
        clientes[novaLinha][3] = leia.nextLine();

        System.out.print("Sexo (M/F): ");
        clientes[novaLinha][4] = leia.nextLine().toUpperCase();

        System.out.print("Cidade: ");
        clientes[novaLinha][5] = leia.nextLine();

        System.out.print("Estado (UF): ");
        clientes[novaLinha][6] = leia.nextLine().toUpperCase();

        clientes[novaLinha][7] = "ATIVO";

        System.out.println("Cliente cadastrado com sucesso!");
        System.out.println("Codigo gerado: " + novoCodigo);

        return clientes;
    }

    public static void listarClientesTabela(String[][] clientes) {

        if (clientes.length == 0) {
            System.out.println("\nNenhum cliente cadastrado.");
            return;
        }

        System.out.println("\nCodigo | Nome                 | CPF/CNPJ       | Nascimento | Sexo | Cidade          | Estado | Status");
        System.out.println("--------------------------------------------------------------------------------------------------------");

        for (int i = 0; i < clientes.length; i++) {

            System.out.printf("%-6s | %-20s | %-14s | %-10s | %-4s | %-15s | %-6s | %-8s\n",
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

    public static int buscarClientePorCodigo(String[][] clientes, String codigoBusca) {

        for (int i = 0; i < clientes.length; i++) {

            if (clientes[i][0] != null && clientes[i][0].equals(codigoBusca)) {
                return i;
            }
        }

        return -1;
    }

    public static void consultarClientePorCodigo(Scanner leia, String[][] clientes) {

        if (clientes.length == 0) {
            System.out.println("\nNenhum cliente cadastrado.");
            return;
        }

        System.out.print("\nDigite o codigo do cliente para consultar: ");
        String codigo = leia.nextLine();

        int indice = buscarClientePorCodigo(clientes, codigo);

        if (indice == -1) {
            System.out.println("Cliente nao encontrado.");
        } else {

            System.out.println("\nCliente encontrado:");

            System.out.println("Codigo | Nome                 | CPF/CNPJ       | Nascimento | Sexo | Cidade          | Estado | Status");

            System.out.printf("%-6s | %-20s | %-14s | %-10s | %-4s | %-15s | %-6s | %-8s\n",
                    clientes[indice][0],
                    clientes[indice][1],
                    clientes[indice][2],
                    clientes[indice][3],
                    clientes[indice][4],
                    clientes[indice][5],
                    clientes[indice][6],
                    clientes[indice][7]);
        }
    }

    public static void alterarCliente(Scanner leia, String[][] clientes) {

        if (clientes.length == 0) {
            System.out.println("\nNenhum cliente cadastrado.");
            return;
        }

        listarClientesTabela(clientes);

        System.out.print("\nQual cliente deseja alterar? Digite o codigo: ");
        String codigo = leia.nextLine();

        int indice = buscarClientePorCodigo(clientes, codigo);

        if (indice == -1) {
            System.out.println("Cliente nao encontrado.");
            return;
        }

        System.out.println("\nCliente encontrado!");

        System.out.print("Deseja alterar este cliente? (S/N): ");
        String confirmacao = leia.nextLine().toUpperCase();

        if (confirmacao.equals("S")) {

            System.out.println("Digite os novos dados:");

            System.out.print("Nome: ");
            clientes[indice][1] = leia.nextLine();

            System.out.print("CPF/CNPJ: ");
            clientes[indice][2] = leia.nextLine();

            System.out.print("Data de nascimento: ");
            clientes[indice][3] = leia.nextLine();

            System.out.print("Sexo (M/F): ");
            clientes[indice][4] = leia.nextLine().toUpperCase();

            System.out.print("Cidade: ");
            clientes[indice][5] = leia.nextLine();

            System.out.print("Estado (UF): ");
            clientes[indice][6] = leia.nextLine().toUpperCase();

            System.out.print("Status (ATIVO/INATIVO): ");
            clientes[indice][7] = leia.nextLine().toUpperCase();

            System.out.println("Cliente alterado com sucesso!");

        } else {
            System.out.println("Alteracao cancelada.");
        }
    }

    public static String apagarCliente(Scanner leia, String[][] clientes) {

        if (clientes.length == 0) {
            System.out.println("\nNenhum cliente cadastrado.");
            return null;
        }

        listarClientesTabela(clientes);

        System.out.print("\nQual cliente deseja apagar? Digite o codigo: ");
        String codigo = leia.nextLine();

        int indice = buscarClientePorCodigo(clientes, codigo);

        if (indice == -1) {
            System.out.println("Cliente nao encontrado.");
            return null;
        }

        System.out.print("Confirma exclusao? (S/N): ");
        String confirmacao = leia.nextLine().toUpperCase();

        if (confirmacao.equals("S")) {
            return codigo;
        } else {
            System.out.println("Exclusao cancelada.");
            return null;
        }
    }

    public static String[][] removerLinhaCliente(String[][] clientes, String codigoExcluido) {

        String[][] novaMatriz = new String[clientes.length - 1][8];

        int novaPos = 0;

        for (int i = 0; i < clientes.length; i++) {

            if (clientes[i][0] != null && !clientes[i][0].equals(codigoExcluido)) {

                copiarLinha(clientes, i, novaMatriz, novaPos);
                novaPos++;
            }
        }

        return novaMatriz;
    }


    public static void removerContatosDoCliente(String[][] contatos, String codigoCliente) {

        for (int i = 0; i < contatos.length; i++) {

            if (contatos[i][1] != null && contatos[i][1].equals(codigoCliente)) {
                contatos[i][4] = "INATIVO";
            }
        }
    }

    public static void ordenarClientesPorNome(String[][] clientes) {

        for (int i = 0; i < clientes.length - 1; i++) {

            for (int j = 0; j < clientes.length - 1 - i; j++) {

                if (compararNomeCharPorChar(clientes[j][1], clientes[j + 1][1]) > 0) {
                    trocarLinhas(clientes, j, j + 1);
                }
            }
        }
    }

    public static int compararNomeCharPorChar(String nome1, String nome2) {

        String s1 = nome1.toUpperCase();
        String s2 = nome2.toUpperCase();

        int menorTamanho = s1.length();

        if (s2.length() < menorTamanho) {
            menorTamanho = s2.length();
        }

        for (int i = 0; i < menorTamanho; i++) {

            char c1 = s1.charAt(i);
            char c2 = s2.charAt(i);

            if (c1 != c2) {
                return c1 - c2;
            }
        }

        return s1.length() - s2.length();
    }

   

    public static void copiarLinha(String[][] origem, int linhaOrigem, String[][] destino, int linhaDestino) {

        for (int j = 0; j < origem[linhaOrigem].length; j++) {
            destino[linhaDestino][j] = origem[linhaOrigem][j];
        }
    }

    public static void limparLinha(String[][] matriz, int linha) {

        for (int j = 0; j < matriz[linha].length; j++) {
            matriz[linha][j] = null;
        }
    }

    public static void trocarLinhas(String[][] matriz, int linha1, int linha2) {

        String[] temp = new String[matriz[linha1].length];

        for (int j = 0; j < matriz[linha1].length; j++) {

            temp[j] = matriz[linha1][j];
            matriz[linha1][j] = matriz[linha2][j];
            matriz[linha2][j] = temp[j];
        }
    }



    public static String[][] aumentarMatrizContatos(String[][] contatos) {

        String[][] novaMatriz = new String[contatos.length + 1][5];

        for (int i = 0; i < contatos.length; i++) {

            for (int j = 0; j < 5; j++) {
                novaMatriz[i][j] = contatos[i][j];
            }
        }

        return novaMatriz;
    }

    public static int buscarContatoPorCodigo(String[][] contatos, String codigo) {

        for (int i = 0; i < contatos.length; i++) {

            if (contatos[i][0] != null && contatos[i][0].equals(codigo)) {
                return i;
            }
        }

        return -1;
    }

    public static String[][] incluirContato(Scanner leia, String[][] clientes, String[][] contatos) {

        System.out.print("\nDigite o codigo do cliente: ");
        String codigoCliente = leia.nextLine();

        int posicaoCliente = buscarClientePorCodigo(clientes, codigoCliente);

        if (posicaoCliente == -1) {
            System.out.println("Cliente nao encontrado!");
            return contatos;
        }

        if (clientes[posicaoCliente][7].equals("INATIVO")) {
            System.out.println("Nao e possivel cadastrar contato para um cliente inativo!");
            return contatos;
        }

        System.out.println("Cliente encontrado: " + clientes[posicaoCliente][1]);

        System.out.println("\nDigite o tipo do contato:");
        System.out.println("1 - Telefone");
        System.out.println("2 - WhatsApp");
        System.out.println("3 - Email");
        System.out.println("4 - Instagram");
        System.out.println("5 - Site");
        System.out.println("6 - LinkedIn");
        System.out.println("7 - Outro");

        int opcao = Integer.parseInt(leia.nextLine());

        String tipo = "";

        switch (opcao) {

            case 1:
                tipo = "Telefone";
                break;

            case 2:
                tipo = "WhatsApp";
                break;

            case 3:
                tipo = "Email";
                break;

            case 4:
                tipo = "Instagram";
                break;

            case 5:
                tipo = "Site";
                break;

            case 6:
                tipo = "LinkedIn";
                break;

            case 7:
                tipo = "Outro";
                break;

            default:
                System.out.println("Opcao invalida!");
                return contatos;
        }

        System.out.print("Digite o valor do contato: ");
        String valor = leia.nextLine();

        // Gerar codigo proprio para o contato.

        int maiorCodigo = 0;

        for (int i = 0; i < contatos.length; i++) {

            if (contatos[i][0] != null) {

                int codigoAtual = Integer.parseInt(contatos[i][0]);

                if (codigoAtual > maiorCodigo) {
                    maiorCodigo = codigoAtual;
                }
            }
        }

        int novoCodigo = maiorCodigo + 1;

        // Aumentar a matriz para criar uma nova linha.

        contatos = aumentarMatrizContatos(contatos);

        int novaLinha = contatos.length - 1;

        // Preencher as cinco colunas.

        contatos[novaLinha][0] = String.valueOf(novoCodigo);
        contatos[novaLinha][1] = codigoCliente;
        contatos[novaLinha][2] = tipo;
        contatos[novaLinha][3] = valor;
        contatos[novaLinha][4] = "ATIVO";

        System.out.println("Contato cadastrado com sucesso!");
        System.out.println("Codigo do contato: " + novoCodigo);

        return contatos;
    }

    public static void listarContatosTabela(String[][] clientes, String[][] contatos) {

        if (contatos.length == 0) {
            System.out.println("\nNenhum contato cadastrado.");
            return;
        }

        System.out.println("\nCodCont | CodCli | Nome Cliente         | Tipo       | Valor                | Status");
        System.out.println("------------------------------------------------------------------------------------------");

        boolean encontrou = false;

        for (int i = 0; i < contatos.length; i++) {

            if (contatos[i][0] != null) {

                String nomeCliente = "Nao encontrado";

                int posicaoCliente = buscarClientePorCodigo(clientes, contatos[i][1]);

                if (posicaoCliente != -1) {
                    nomeCliente = clientes[posicaoCliente][1];
                }

                System.out.printf("%-7s | %-6s | %-20s | %-10s | %-20s | %-8s\n",
                        contatos[i][0],
                        contatos[i][1],
                        nomeCliente,
                        contatos[i][2],
                        contatos[i][3],
                        contatos[i][4]);

                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum contato cadastrado.");
        }
    }

    public static void listarContatosDeUmCliente(Scanner leia, String[][] clientes, String[][] contatos) {

        System.out.print("\nDigite o codigo do cliente: ");
        String codigo = leia.nextLine();

        int posicaoCliente = buscarClientePorCodigo(clientes, codigo);

        if (posicaoCliente == -1) {
            System.out.println("Cliente nao encontrado!");
            return;
        }

        System.out.println("\nCliente: " + clientes[posicaoCliente][1]);

        boolean encontrou = false;

        for (int i = 0; i < contatos.length; i++) {

            if (contatos[i][1] != null && contatos[i][1].equals(codigo)) {

                if (!encontrou) {
                    System.out.println("\nCodCont | CodCli | Tipo | Valor | Status");
                    System.out.println("-----------------------------------------");
                }

                System.out.println(
                        contatos[i][0] + " | "
                        + contatos[i][1] + " | "
                        + contatos[i][2] + " | "
                        + contatos[i][3] + " | "
                        + contatos[i][4]
                );

                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Esse cliente nao possui contatos cadastrados!");
        }
    }

    public static void alterarContato(Scanner leia, String[][] contatos) {

        if (contatos.length == 0) {
            System.out.println("Nenhum contato cadastrado.");
            return;
        }

        System.out.print("\nDigite o codigo do contato que deseja alterar: ");
        String codigoContato = leia.nextLine();

        int posicao = buscarContatoPorCodigo(contatos, codigoContato);

        if (posicao == -1) {
            System.out.println("Contato nao encontrado!");
            return;
        }

        if (contatos[posicao][4].equals("INATIVO")) {
            System.out.println("Esse contato esta inativo!");
            return;
        }

        System.out.println("\nContato encontrado!");
        System.out.println("Codigo do contato: " + contatos[posicao][0]);
        System.out.println("Codigo do cliente: " + contatos[posicao][1]);
        System.out.println("Tipo atual: " + contatos[posicao][2]);
        System.out.println("Valor atual: " + contatos[posicao][3]);

        System.out.println("\nDigite o novo tipo do contato:");
        System.out.println("1 - Telefone");
        System.out.println("2 - WhatsApp");
        System.out.println("3 - Email");
        System.out.println("4 - Instagram");
        System.out.println("5 - Site");
        System.out.println("6 - LinkedIn");
        System.out.println("7 - Outro");

        int opcao = Integer.parseInt(leia.nextLine());

        String tipo = "";

        switch (opcao) {

            case 1:
                tipo = "Telefone";
                break;

            case 2:
                tipo = "WhatsApp";
                break;

            case 3:
                tipo = "Email";
                break;

            case 4:
                tipo = "Instagram";
                break;

            case 5:
                tipo = "Site";
                break;

            case 6:
                tipo = "LinkedIn";
                break;

            case 7:
                tipo = "Outro";
                break;

            default:
                System.out.println("Opcao invalida!");
                return;
        }

        System.out.print("Digite o novo valor do contato: ");
        String valor = leia.nextLine();

        contatos[posicao][2] = tipo;
        contatos[posicao][3] = valor;

        System.out.println("Contato alterado com sucesso!");
    }

    public static void apagarContato(Scanner leia, String[][] contatos) {

        if (contatos.length == 0) {
            System.out.println("Nenhum contato cadastrado.");
            return;
        }

        System.out.print("\nDigite o codigo do contato que deseja apagar: ");
        String codigoContato = leia.nextLine();

        int posicao = buscarContatoPorCodigo(contatos, codigoContato);

        if (posicao == -1) {
            System.out.println("Contato nao encontrado!");
            return;
        }

        if (contatos[posicao][4].equals("INATIVO")) {
            System.out.println("Esse contato ja esta inativo!");
            return;
        }

        System.out.println("\nContato encontrado!");
        System.out.println("Codigo: " + contatos[posicao][0]);
        System.out.println("Codigo do cliente: " + contatos[posicao][1]);
        System.out.println("Tipo: " + contatos[posicao][2]);
        System.out.println("Valor: " + contatos[posicao][3]);

        System.out.println("\nDeseja realmente apagar esse contato?");
        System.out.println("1 - Sim");
        System.out.println("2 - Nao");

        int opcao = Integer.parseInt(leia.nextLine());

        if (opcao == 1) {

            contatos[posicao][4] = "INATIVO";

            System.out.println("Contato apagado com sucesso!");

        } else if (opcao == 2) {

            System.out.println("Operacao cancelada!");

        } else {

            System.out.println("Opcao invalida!");
        }
    }

    public static String[][] menuContatos(Scanner leia, String[][] clientes, String[][] contatos) {

        int opcao;

        do {
            System.out.println("\n### MENU CONTATOS ###");
            System.out.println("1 - Incluir contato");
            System.out.println("2 - Listar contatos (Todos os clientes)");
            System.out.println("3 - Listar contatos de um cliente");
            System.out.println("4 - Alterar contato");
            System.out.println("5 - Apagar contato");
            System.out.println("0 - Voltar");

            System.out.print("Escolha uma opcao: ");
            opcao = Integer.parseInt(leia.nextLine());

            switch (opcao) {

                case 1:
                    contatos = incluirContato(leia, clientes, contatos);
                    break;

                case 2:
                    listarContatosTabela(clientes, contatos);
                    break;

                case 3:
                    listarContatosDeUmCliente(leia, clientes, contatos);
                    break;

                case 4:
                    alterarContato(leia, contatos);
                    break;

                case 5:
                    apagarContato(leia, contatos);
                    break;

                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);

        return contatos;
    }


    public static void relatorios(String[][] clientes, String[][] contatos) {

        int totalClientes = clientes.length;

        int totalContatos = 0;
        int contatosAtivos = 0;
        int contatosInativos = 0;

        for (int i = 0; i < contatos.length; i++) {

            if (contatos[i][0] != null) {

                totalContatos++;

                if (contatos[i][4].equals("ATIVO")) {
                    contatosAtivos++;
                } else {
                    contatosInativos++;
                }
            }
        }

        System.out.println("\n===== RELATORIOS =====");

        System.out.println("Total de clientes: " + totalClientes);
        System.out.println("Total de contatos: " + totalContatos);
        System.out.println("Contatos ativos: " + contatosAtivos);
        System.out.println("Contatos inativos: " + contatosInativos);
    }

    public static void main(String[] args) {

        Scanner leia = new Scanner(System.in);

        String[][] clientes = new String[0][8];
        String[][] contatos = new String[0][5];
        clientes = carregarClientesCSV();
        contatos = carregarContatosCSV();
        int menu;

        System.out.println("\n##### SEJA BEM-VINDOOOOOOOOOOOO #####");

        do {
            System.out.println("\n1 - Gerenciar clientes");
            System.out.println("2 - Gerenciar contatos");
            System.out.println("3 - Relatorios");
            System.out.println("0 - Sair");

            System.out.print("Escolha: ");
            menu = Integer.parseInt(leia.nextLine());

            switch (menu) {

                case 1:
                     clientes = carregarClientesCSV();
                    contatos = carregarContatosCSV();
                    clientes = menuClientes(leia, clientes, contatos);
                    break;

                case 2:
                    contatos = menuContatos(leia, clientes, contatos);
                    break;

                case 3:
                    relatorios(clientes, contatos);
                    break;

                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while (menu != 0);

        leia.close();
    }
    
    private static String[][] carregarClientesCSV() {
        String arquivo = "clientes.csv";
        String[][] matrizClientes = new String[0][8];
        int contador = 0;
        
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            boolean primeiraLinha = true;
            
            while ((linha = br.readLine()) != null) {
                // Pula o cabeçalho
                if (primeiraLinha) {
                    primeiraLinha = false;
                    continue;
                }
                
                // Divide a linha por vírgula
                String[] dados = linha.split(",");
                
                if (dados.length >= 8) {
                    // Aumenta a matriz em 1 linha
                    matrizClientes = aumentarMatrizClientes(matrizClientes);
                    int indice = matrizClientes.length - 1;
                    
                    // Preenche a nova linha com os dados do CSV
                    matrizClientes[indice][0] = dados[0].trim(); // codigo
                    matrizClientes[indice][1] = dados[1].trim(); // nome
                    matrizClientes[indice][2] = dados[2].trim(); // cpf_cnpj
                    matrizClientes[indice][3] = dados[3].trim(); // data_nascimento
                    matrizClientes[indice][4] = dados[4].trim(); // sexo
                    matrizClientes[indice][5] = dados[5].trim(); // cidade
                    matrizClientes[indice][6] = dados[6].trim(); // estado
                    matrizClientes[indice][7] = dados[7].trim().toUpperCase(); // status
                    
                    contador++;
                }
            }
            
            System.out.println("✓ " + contador + " clientes foram carregados do arquivo.");
            
        } catch (IOException e) {
            System.out.println("\n✗ Erro ao ler arquivo " + arquivo + ": " + e.getMessage());
            System.out.println("Certifique-se de que o arquivo existe no diretório do projeto.");
        }
        
        return matrizClientes;
    }
    
    private static String[][] carregarContatosCSV() {
        String arquivo = "contatos.csv";
        String[][] matrizContatos = new String[0][5];
        int contador = 0;
        
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            boolean primeiraLinha = true;
            
            while ((linha = br.readLine()) != null) {
                // Pula o cabeçalho
                if (primeiraLinha) {
                    primeiraLinha = false;
                    continue;
                }
                
                // Divide a linha por vírgula
                String[] dados = linha.split(",");
                
                if (dados.length >= 5) {
                    // Aumenta a matriz em 1 linha
                    matrizContatos = aumentarMatrizContatos(matrizContatos);
                    int indice = matrizContatos.length - 1;
                    
                    // Preenche a nova linha com os dados do CSV
                    matrizContatos[indice][0] = dados[0].trim(); // codigo_contato
                    matrizContatos[indice][1] = dados[1].trim(); // codigo_cliente
                    matrizContatos[indice][2] = dados[2].trim(); // tipo
                    matrizContatos[indice][3] = dados[3].trim(); // valor
                    matrizContatos[indice][4] = dados[4].trim().toUpperCase(); // status
                    
                    contador++;
                }
            }
            
            System.out.println("✓ " + contador + " contatos foram carregados do arquivo.");
            
        } catch (IOException e) {
            System.out.println("\n✗ Erro ao ler arquivo " + arquivo + ": " + e.getMessage());
            System.out.println("Certifique-se de que o arquivo existe no diretório do projeto.");
        }
        
        return matrizContatos;
    }
}


