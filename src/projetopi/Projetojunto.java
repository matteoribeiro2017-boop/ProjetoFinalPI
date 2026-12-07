///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
//package projetopi;
//
//import java.util.Scanner;
//
//public class Projetojunto {
//
//    public static String[][] menuClientes(Scanner leia, String[][] clientes, String[][] contatos) {
//        int opcao;
//        do {
//            System.out.println("\n--- MENU CLIENTES ---");
//            System.out.println("1 - Incluir cliente");
//            System.out.println("2 - Listar clientes (todos os clientes)");
//            System.out.println("3 - Consultar cliente por codigo");
//            System.out.println("4 - Alterar cliente");
//            System.out.println("5 - Apagar cliente");
//            System.out.println("6 - Ordenar por nome");
//            System.out.println("0 - Voltar");
//            System.out.print("Escolha uma opcao: ");
//            opcao = Integer.parseInt(leia.nextLine());
//
//            switch (opcao) {
//                case 1:
//                    clientes = incluirCliente(leia, clientes);
//                    break;
//                case 2:
//                    listarClientesTabela(clientes);
//                    break;
//                case 3:
//                    consultarClientePorCodigo(leia, clientes);
//                    break;
//                case 4:
//                    alterarCliente(leia, clientes);
//                    break;
//                case 5:
//                    String codigoExcluido = apagarCliente(leia, clientes);
//                    if (codigoExcluido != null) {
//                        clientes = removerLinhaCliente(clientes, codigoExcluido);
//                        contatos = removerContatosDoCliente(contatos, codigoExcluido);
//                        System.out.println("Cliente e seus contatos foram removidos com sucesso!");
//                    }
//                    break;
//                case 6:
//                    ordenarClientesPorNome(clientes);
//                    System.out.println("Clientes ordenados por nome com sucesso!");
//                    listarClientesTabela(clientes);
//                    break;
//                case 0:
//                    System.out.println("Voltando ao menu principal...");
//                    break;
//                default:
//                    System.out.println("Opcao invalida!");
//            }
//        } while (opcao != 0);
//
//        return clientes;
//    }
//
//    public static String[][] aumentarMatrizClientes(String[][] clientes) {
//        String[][] novaMatriz = new String[clientes.length + 1][8];
//        for (int i = 0; i < clientes.length; i++) {
//            copiarLinha(clientes, i, novaMatriz, i);
//        }
//        return novaMatriz;
//    }
//
//    public static String[][] incluirCliente(Scanner leia, String[][] clientes) {
//        int maiorCodigo = 0;
//        for (int i = 0; i < clientes.length; i++) {
//            int codAtual = Integer.parseInt(clientes[i][0]);
//            if (codAtual > maiorCodigo) {
//                maiorCodigo = codAtual;
//            }
//        }
//        int novoCodigo = maiorCodigo + 1;
//
//        clientes = aumentarMatrizClientes(clientes);
//        int novaLinha = clientes.length - 1;
//
//        clientes[novaLinha][0] = String.valueOf(novoCodigo);
//
//        System.out.print("Nome: ");
//        clientes[novaLinha][1] = leia.nextLine();
//
//        System.out.print("CPF ou CNPJ: ");
//        clientes[novaLinha][2] = leia.nextLine();
//
//        System.out.print("Data de nascimento: ");
//        clientes[novaLinha][3] = leia.nextLine();
//
//        System.out.print("Sexo (M/F): ");
//        clientes[novaLinha][4] = leia.nextLine().toUpperCase();
//
//        System.out.print("Cidade: ");
//        clientes[novaLinha][5] = leia.nextLine();
//
//        System.out.print("Estado (UF): ");
//        clientes[novaLinha][6] = leia.nextLine().toUpperCase();
//
//        System.out.print("Status (ATIVO/INATIVO): ");
//        clientes[novaLinha][7] = leia.nextLine().toUpperCase();
//
//        System.out.println("Cliente cadastrado com sucesso! Codigo gerado: " + novoCodigo);
//        return clientes;
//    }
//
//    public static void listarClientesTabela(String[][] clientes) {
//        if (clientes.length == 0) {
//            System.out.println("\nNenhum cliente cadastrado.");
//            return;
//        }
//
//        System.out.println("\nCodigo | Nome                 | CPF/CNPJ       | Nascimento | Sexo | Cidade          | Estado | Status");
//        System.out.println("--------------------------------------------------------------------------------------------------------");
//
//        for (int i = 0; i < clientes.length; i++) {
//            System.out.printf("%-6s | %-20s | %-14s | %-10s | %-4s | %-15s | %-6s | %-8s\n",
//                    clientes[i][0], clientes[i][1], clientes[i][2], clientes[i][3],
//                    clientes[i][4], clientes[i][5], clientes[i][6], clientes[i][7]);
//        }
//    }
//
//    public static int buscarClientePorCodigo(String[][] clientes, String codigoBusca) {
//        for (int i = 0; i < clientes.length; i++) {
//            if (clientes[i][0].equals(codigoBusca)) {
//                return i;
//            }
//        }
//        return -1;
//    }
//
//    public static void consultarClientePorCodigo(Scanner leia, String[][] clientes) {
//        if (clientes.length == 0) {
//            System.out.println("\nNenhum cliente cadastrado.");
//            return;
//        }
//
//        System.out.print("\nDigite o codigo do cliente para consultar: ");
//        String codigo = leia.nextLine();
//
//        int indice = buscarClientePorCodigo(clientes, codigo);
//        if (indice == -1) {
//            System.out.println("Cliente nao encontrado.");
//        } else {
//            System.out.println("\nCliente encontrado:");
//            System.out.println("Codigo | Nome                 | CPF/CNPJ       | Nascimento | Sexo | Cidade          | Estado | Status");
//            System.out.println("--------------------------------------------------------------------------------------------------------");
//            System.out.printf("%-6s | %-20s | %-14s | %-10s | %-4s | %-15s | %-6s | %-8s\n",
//                    clientes[indice][0], clientes[indice][1], clientes[indice][2], clientes[indice][3],
//                    clientes[indice][4], clientes[indice][5], clientes[indice][6], clientes[indice][7]);
//        }
//    }
//
//    public static void alterarCliente(Scanner leia, String[][] clientes) {
//        if (clientes.length == 0) {
//            System.out.println("\nNenhum cliente cadastrado.");
//            return;
//        }
//
//        listarClientesTabela(clientes);
//        System.out.print("\nQual cliente deseja alterar (digite o codigo) => ");
//        String codigo = leia.nextLine();
//
//        int indice = buscarClientePorCodigo(clientes, codigo);
//        if (indice == -1) {
//            System.out.println("Cliente nao encontrado.");
//            return;
//        }
//
//        System.out.println("\nCliente encontrado:");
//        System.out.println("Codigo | Nome                 | CPF/CNPJ       | Nascimento | Sexo | Cidade          | Estado | Status");
//        System.out.println("--------------------------------------------------------------------------------------------------------");
//        System.out.printf("%-6s | %-20s | %-14s | %-10s | %-4s | %-15s | %-6s | %-8s\n",
//                clientes[indice][0], clientes[indice][1], clientes[indice][2], clientes[indice][3],
//                clientes[indice][4], clientes[indice][5], clientes[indice][6], clientes[indice][7]);
//
//        System.out.print("\nDeseja alterar este cliente? (S/N): ");
//        String confirmacao = leia.nextLine().toUpperCase();
//
//        if (confirmacao.equals("S")) {
//            System.out.println("Digite os novos dados:");
//            System.out.print("Nome: ");
//            clientes[indice][1] = leia.nextLine();
//
//            System.out.print("CPF/CNPJ: ");
//            clientes[indice][2] = leia.nextLine();
//
//            System.out.print("Data de nascimento: ");
//            clientes[indice][3] = leia.nextLine();
//
//            System.out.print("Sexo (M/F): ");
//            clientes[indice][4] = leia.nextLine().toUpperCase();
//
//            System.out.print("Cidade: ");
//            clientes[indice][5] = leia.nextLine();
//
//            System.out.print("Estado (UF): ");
//            clientes[indice][6] = leia.nextLine().toUpperCase();
//
//            System.out.print("Status (ATIVO/INATIVO): ");
//            clientes[indice][7] = leia.nextLine().toUpperCase();
//
//            System.out.println("Cliente alterado com sucesso!");
//        } else {
//            System.out.println("Alteracao cancelada.");
//        }
//    }
//
//    public static String apagarCliente(Scanner leia, String[][] clientes) {
//        if (clientes.length == 0) {
//            System.out.println("\nNenhum cliente cadastrado.");
//            return null;
//        }
//
//        listarClientesTabela(clientes);
//        System.out.print("\nQual cliente deseja apagar (digite o codigo): ");
//        String codigo = leia.nextLine();
//
//        int indice = buscarClientePorCodigo(clientes, codigo);
//        if (indice == -1) {
//            System.out.println("Cliente nao encontrado.");
//            return null;
//        }
//
//        System.out.println("\nCliente encontrado:");
//        System.out.println("Codigo | Nome                 | CPF/CNPJ       | Nascimento | Sexo | Cidade          | Estado | Status");
//        System.out.println("--------------------------------------------------------------------------------------------------------");
//        System.out.printf("%-6s | %-20s | %-14s | %-10s | %-4s | %-15s | %-6s | %-8s\n",
//                clientes[indice][0], clientes[indice][1], clientes[indice][2], clientes[indice][3],
//                clientes[indice][4], clientes[indice][5], clientes[indice][6], clientes[indice][7]);
//
//        System.out.print("\nConfirma exclusao? (S/N): ");
//        String confirmacao = leia.nextLine().toUpperCase();
//
//        if (confirmacao.equals("S")) {
//            limparLinha(clientes, indice);
//            return codigo;
//        } else {
//            System.out.println("Exclusao cancelada.");
//            return null;
//        }
//    }
//
//    public static String[][] removerLinhaCliente(String[][] clientes, String codigoExcluido) {
//        String[][] novaMatriz = new String[clientes.length - 1][8];
//        int novaPos = 0;
//        for (int i = 0; i < clientes.length; i++) {
//            if (clientes[i][0] != null && !clientes[i][0].equals(codigoExcluido)) {
//                copiarLinha(clientes, i, novaMatriz, novaPos);
//                novaPos++;
//            }
//        }
//        return novaMatriz;
//    }
//
//    public static String[][] removerContatosDoCliente(String[][] contatos, String codigoCliente) {
//        int qtdRestante = 0;
//        for (int i = 0; i < contatos.length; i++) {
//            if (!contatos[i][1].equals(codigoCliente)) {
//                qtdRestante++;
//            }
//        }
//
//        String[][] novaMatriz = new String[qtdRestante][5];
//        int novaPos = 0;
//        for (int i = 0; i < contatos.length; i++) {
//            if (!contatos[i][1].equals(codigoCliente)) {
//                copiarLinha(contatos, i, novaMatriz, novaPos);
//                novaPos++;
//            }
//        }
//        return novaMatriz;
//    }
//
//    public static void ordenarClientesPorNome(String[][] clientes) {
//        for (int i = 0; i < clientes.length - 1; i++) {
//            for (int j = 0; j < clientes.length - 1 - i; j++) {
//                if (compararNomeCharPorChar(clientes[j][1], clientes[j + 1][1]) > 0) {
//                    trocarLinhas(clientes, j, j + 1);
//                }
//            }
//        }
//    }
//
//    public static int compararNomeCharPorChar(String nome1, String nome2) {
//        String s1 = nome1.toUpperCase();
//        String s2 = nome2.toUpperCase();
//
//        int menorTamanho = s1.length();
//        if (s2.length() < menorTamanho) {
//            menorTamanho = s2.length();
//        }
//
//        for (int i = 0; i < menorTamanho; i++) {
//            char c1 = s1.charAt(i);
//            char c2 = s2.charAt(i);
//            if (c1 != c2) {
//                return c1 - c2;
//            }
//        }
//
//        return s1.length() - s2.length();
//    }
//
//    public static void copiarLinha(String[][] origem, int linhaOrigem, String[][] destino, int linhaDestino) {
//        for (int j = 0; j < origem[linhaOrigem].length; j++) {
//            destino[linhaDestino][j] = origem[linhaOrigem][j];
//        }
//    }
//
//    public static void limparLinha(String[][] matriz, int linha) {
//        for (int j = 0; j < matriz[linha].length; j++) {
//            matriz[linha][j] = null;
//        }
//    }
//    public static int buscarContatoPorCodigo(String codigo) {
//
//        for (int i = 0; i < contatos.length; i++) {
//
//            if (contatos[i][0].equals(codigo)) {
//                return i;
//            }
//        }
//
//        return -1;
//    }
//    public static void Relatorios() {
//
//        totalclientes = clientes.length;
//
//        totalcontatos = 0;
//
//        int ativos = 0;
//        int inativos = 0;
//
//        for (int i = 0; i < contatos.length; i++) {
//
//            if (contatos[i][4].equals("ATIVO")) {
//                ativos++;
//            } else {
//                inativos++;
//            }
//
//            totalcontatos++;
//        }
//
//        System.out.println("\n===== RELATORIOS =====");
//
//        System.out.println("Total de clientes: " + totalclientes);
//
//        System.out.println("Total de contatos: " + totalcontatos);
//
//        System.out.println("Contatos ativos: " + ativos);
//
//        System.out.println("Contatos inativos: " + inativos);
//    }
//
//
//    public static void trocarLinhas(String[][] matriz, int linha1, int linha2) {
//        String[] temp = new String[matriz[linha1].length];
//        for (int j = 0; j < matriz[linha1].length; j++) {
//            temp[j] = matriz[linha1][j];
//            matriz[linha1][j] = matriz[linha2][j];
//            matriz[linha2][j] = temp[j];
//        }
//    }
//
//
//    public static String[][] aumentarMatrizContatos(String[][] contatos) {
//
//        String[][] novaMatriz = new String[contatos.length + 1][5];
//
//        // Copiar os contatos antigos
//        for (int i = 0; i < contatos.length; i++) {
//            for (int j = 0; j < 5; j++) {
//                novaMatriz[i][j] = contatos[i][j];
//            }
//        }
//
//        return novaMatriz;
//    }
//
//    public static void incluirContato(String[][] clientes, String[][] contatos) {
//        Scanner leia = new Scanner(System.in);
//        System.out.println("Digite o código do cliente:");
//        String codigo = leia.nextLine();
//
//        int posicao = -1;
//        //significa que ainda não encontrou.
//
//        //Procurar cliente
//        for (int i = 0; i < clientes.length; i++) {
//
//            if (clientes[i][0] != null && clientes[i][0].equals(codigo)) {
//                //null para ver se a matriz esta vazia ou nao
//                posicao = i;
//                break;
//            }
//        }
//
//        if (posicao == -1) {
//            System.out.println("Cliente não encontrado!");
//            return;
//        }
//
//        System.out.println("Cliente encontrado: " + clientes[posicao][1]);
//
//        // Escolher tipo de contato
//        System.out.println("\nDigite o tipo do contato:");
//        System.out.println("###1 - Telefone###");
//        System.out.println("###2 - WhatsApp###");
//        System.out.println("###3 - Email###");
//        System.out.println("###4 - Instagram###");
//        System.out.println("###5 - Site###");
//        System.out.println("###6 - LinkedIn###");
//        System.out.println("###7 - Outro###");
//
//        int opcao = Integer.parseInt(leia.nextLine());
//
//        String tipo = "";
//
//        switch (opcao) {
//            case 1:
//                tipo = "###Telefone###";
//                break;
//            case 2:
//                tipo = "###WhatsApp###";
//                break;
//            case 3:
//                tipo = "###Email###";
//                break;
//            case 4:
//                tipo = "###Instagram###";
//                break;
//            case 5:
//                tipo = "###Site###";
//                break;
//            case 6:
//                tipo = "###LinkedIn###";
//                break;
//            case 7:
//                tipo = "###Outro###";
//                break;
//            default:
//                System.out.println("Opção inválida!");
//                return;
//        }
//
//        System.out.println("Digite o valor do contato:");
//        String valor = leia.nextLine();
//
//        // Procurar espaço vazio na matriz de contatos
//        int linhaLivre = -1;
//
//        for (int i = 0; i < contatos.length; i++) {
//
//            if (contatos[i][0] == null) {
//                linhaLivre = i;
//                break;
//            }
//        }
//
//        if (linhaLivre == -1) {
//            System.out.println("Não há espaço para novos contatos!");
//            return;
//        }
//
//        // Salvar contato
//        contatos[linhaLivre][0] = codigo;
//        contatos[linhaLivre][1] = tipo;
//        contatos[linhaLivre][2] = valor;
//
//        System.out.println("Contato cadastrado com sucesso!");
//    }
//
//    public static void listarContatosTabela(String[][] clientes, String[][] contatos) {
//
//        if (contatos.length == 0) {
//            System.out.println("\nNenhum contato cadastrado.");
//            return;
//        }
//
//        System.out.println("\nCodCont | CodCli | Nome Cliente         | Tipo       | Valor                | Status");
//        System.out.println("------------------------------------------------------------------------------------------");
//
//        for (int i = 0; i < contatos.length; i++) {
//
//            String nomeCliente = "Não encontrado";
//
//            // Procurar o cliente pelo código
//            for (int j = 0; j < clientes.length; j++) {
//
//                if (clientes[j][0].equals(contatos[i][1])) {
//                    nomeCliente = clientes[j][1];
//                    break;
//                }
//            }
//
//            // Mostrar os contatos
//            System.out.printf("%-7s | %-6s | %-20s | %-10s | %-20s | %-8s\n",
//                    contatos[i][0],
//                    contatos[i][1],
//                    nomeCliente,
//                    contatos[i][2],
//                    contatos[i][3],
//                    contatos[i][4]);
//        }
//    }
//
//    public static void listarContatosDeUmCliente(String[][] clientes, String[][] contatos) {
//
//        Scanner leia = new Scanner(System.in);
//
//        System.out.println("Digite o código do cliente:");
//        String codigo = leia.nextLine();
//
//        int posicao = -1;
//
//        // Procurar o cliente
//        for (int i = 0; i < clientes.length; i++) {
//
//            if (clientes[i][0] != null && clientes[i][0].equals(codigo)) {
//                // null verifica se nao esta vazio e equals verifica se o codigo sao os mesmos
//                posicao = i;
//                break;
//            }
//        }
//
//        if (posicao == -1) {
//            System.out.println("Cliente não encontrado!");
//            return;
//        }
//
//        System.out.println("\nCliente: " + clientes[posicao][1]);
//
//        boolean encontrou = false;
//
//        // Procurar os contatos desse cliente
//        for (int i = 0; i < contatos.length; i++) {
//
//            if (contatos[i][1] != null && contatos[i][1].equals(codigo)) {
//
//                if (!encontrou) {
//                    System.out.println("\nCodCont | CodCli | Tipo | Valor | Status");
//                    System.out.println("-----------------------------------------");
//                }
//
//                System.out.println(contatos[i][0] + " | " + contatos[i][1] + " | " + contatos[i][2] + " | " + contatos[i][3] + " | " + contatos[i][4]);
//
//                encontrou = true;
//            }
//        }
//
//        if (!encontrou) {
//            System.out.println("Esse cliente não possui contatos cadastrados!");
//        }
//    }
//
//    public static void alterarContato(String[][] clientes, String[][] contatos) {
//
//        Scanner leia = new Scanner(System.in);
//
//        System.out.println("Digite o codigo do contato que deseja alterar:");
//        String codigoContato = leia.nextLine();
//
//        int posicao = -1;
//
//        for (int i = 0; i < contatos.length; i++) {
//
//            if (contatos[i][0] != null && contatos[i][0].equals(codigoContato)) {
//                posicao = i;
//                break;
//            }
//        }
//
//        if (posicao == -1) {
//            System.out.println("Contato não encontrado!");
//            return;
//        }
//
//        // Mostrar os dados atuais
//        System.out.println("Contato encontrado!");
//        System.out.println("");
//        System.out.println("Codigo do contato: " + contatos[posicao][0]);
//        System.out.println("Codigo do cliente: " + contatos[posicao][1]);
//        System.out.println("Tipo atual: " + contatos[posicao][2]);
//        System.out.println("Valor atual: " + contatos[posicao][3]);
//
//        // Escolher novo tipo
//        System.out.println("Digite o novo tipo do contato:");
//        System.out.println("");
//        System.out.println("###1 - Telefone###");
//        System.out.println("###2 - WhatsApp###");
//        System.out.println("###3 - Email###");
//        System.out.println("###4 - Instagram###");
//        System.out.println("###5 - Site###");
//        System.out.println("###6 - LinkedIn###");
//        System.out.println("###7 - Outro###");
//
//        int opcao = Integer.parseInt(leia.nextLine());
//
//        String tipo = "";
//
//        switch (opcao) {
//            case 1:
//                tipo = "###Telefone###";
//                break;
//            case 2:
//                tipo = "###WhatsApp###";
//                break;
//            case 3:
//                tipo = "###Email###";
//                break;
//            case 4:
//                tipo = "###Instagram###";
//                break;
//            case 5:
//                tipo = "###Site###";
//                break;
//            case 6:
//                tipo = "###LinkedIn###";
//                break;
//            case 7:
//                tipo = "###Outro###";
//                break;
//            default:
//                System.out.println("Opçao invalida!");
//                return;
//        }
//
//        System.out.println("Digite o novo valor do contato:");
//        String valor = leia.nextLine();
//
//        // Alterar os dados na matriz
//        contatos[posicao][2] = tipo;
//        contatos[posicao][3] = valor;
//
//        System.out.println("Contato alterado com sucesso!");
//    }
//
//    public static void apagarContato(String[][] contatos) {
//
//        Scanner leia = new Scanner(System.in);
//
//        System.out.println("Digite o código do contato que deseja apagar:");
//        String codigoContato = leia.nextLine();
//
//        int posicao = -1;
//
//        for (int i = 0; i < contatos.length; i++) {
//
//            if (contatos[i][0] != null && contatos[i][0].equals(codigoContato)) {
//                posicao = i;
//                break;
//            }
//        }
//
//        // Verificar se encontrou
//        if (posicao == -1) {
//            System.out.println("Contato não encontrado!");
//            return;
//        }
//
//        // Verificar se já está inativo
//        if (contatos[posicao][4].equals("INATIVO")) {
//            System.out.println("Esse contato já está inativo!");
//            return;
//        }
//
//        // Mostrar os dados do contato
//        System.out.println("Contato encontrado!");
//        System.out.println("");
//        System.out.println("Código: " + contatos[posicao][0]);
//        System.out.println("Código do cliente: " + contatos[posicao][1]);
//        System.out.println("Tipo: " + contatos[posicao][2]);
//        System.out.println("Valor: " + contatos[posicao][3]);
//
//        System.out.println("Deseja realmente apagar esse contato?");
//        System.out.println("");
//        System.out.println("1 - Sim");
//        System.out.println("2 - Não");
//
//        int opcao = Integer.parseInt(leia.nextLine());
//
//        if (opcao == 1) {
//
//            contatos[posicao][4] = "INATIVO";
//
//            System.out.println("Contato apagado com sucesso!");
//
//        } else if (opcao == 2) {
//
//            System.out.println("Operação cancelada!");
//
//        } else {
//
//            System.out.println("Opção inválida!");
//        }
//    }
//
//    public static void menuContatos(String[][] clientes, String[][] contatos) {
//        Scanner leia = new Scanner(System.in);
//        int opcao;
//
//        do {
//            System.out.println("### MENU CONTATOS ###");
//            System.out.println("### 1 - Incluir contato ###");
//            System.out.println("### 2 - Listar contatos (Todos os clientes) ###");
//            System.out.println("### 3 - Listar contatos de um cliente ###");
//            System.out.println("### 4 - Alterar contato ###");
//            System.out.println("### 5 - Apagar contato ###");
//            System.out.println("### 0 - Voltar ###");
//
//            System.out.println("Escolha uma opção:");
//            opcao = Integer.parseInt(leia.nextLine());
//
//            switch (opcao) {
//
//                case 1:
//                    incluirContato(clientes, contatos);
//                    break;
//
//                case 2:
//                    listarContatosTabela(clientes, contatos);
//                    break;
//
//                case 3:
//                    listarContatosDeUmCliente(clientes, contatos);
//                    break;
//
//                case 4:
//                    alterarContato(clientes, contatos);
//                    break;
//
//                case 5:
//                    apagarContato(contatos);
//                    break;
//
//                case 0:
//                    // Voltar ao menu principal
//                    break;
//
//                default:
//                    System.out.println("Opção inválida!");
//            }
//
//        } while (opcao != 0);
//
//    }
//
//    public static void main(String[] args) {
//
//        Scanner leia = new Scanner(System.in);
//
//        static int totalclientes = 0;
//    static int totalcontatos = 0;
//
//    static String[][] clientes = new String[0][8];
//    static String[][] contatos = new String[0][5];
//
//    public static void main(String[] args) {
//
//        int menu;
//
//        System.out.println("\n##### SEJA BEM-VINDO #####");
//
//        do {
//            System.out.println("\n1 - Gerenciar clientes");
//            System.out.println("2 - Gerenciar contatos");
//            System.out.println("3 - Relatorios");
//            System.out.println("0 - Sair");
//
//            System.out.print("Escolha: ");
//            menu = Integer.parseInt(ler.nextLine());
//
//            switch (menu) {
//
//                case 1:
//                    menuClientes();
//                    break;
//
//                case 2:
//                    menuContatos();
//                    break;
//
//                case 3:
//                    Relatorios();
//                    break;
//
//                case 0:
//                    System.out.println("Encerrando o sistema...");
//                    break;
//
//                default:
//                    System.out.println("Opcao invalida!");
//            }
//
//        } while (menu != 0);
//    }
//
//}
//