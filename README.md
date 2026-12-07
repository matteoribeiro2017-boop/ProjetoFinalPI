Sistema de Cadastro de Clientes e Contatos
Sobre o projeto
Projeto desenvolvido em Java para cadastrar e gerenciar clientes e seus respectivos contatos. Os dados são armazenados em matrizes de String, e o sistema permite importar dados iniciais por meio dos arquivos CSV fornecidos pelo professor.
Funcionalidades
- Carregar clientes do arquivo clientes.csv.
- Carregar contatos do arquivo contatos.csv.
- Cadastrar, listar, consultar, alterar, apagar e ordenar clientes.
- Cadastrar, listar, alterar e apagar contatos.
- Listar os contatos vinculados a um cliente.
- Desativar os contatos relacionados quando um cliente é excluído.
- Gerar relatórios de clientes e contatos, incluindo a quantidade de contatos ativos e inativos.
Estrutura dos dados
Clientes — matriz com 8 colunas
1. Código
2. Nome
3. CPF/CNPJ
4. Data de nascimento
5. Sexo
6. Cidade
7. Estado
8. Status
Contatos — matriz com 5 colunas
1. Código do contato
2. Código do cliente relacionado
3. Tipo de contato
4. Valor do contato
5. Status
Como executar
1. Abra o projeto em uma IDE Java, como o NetBeans.
2. Mantenha clientes.csv e contatos.csv no diretório de execução do projeto.
3. Execute a classe projetopi.pppp.
4. No menu principal, selecione 4 - Carregar dados de teste (CSV).
5. Depois da importação, utilize as opções dos menus de clientes, contatos e relatórios.
Divisão das atividades
- Maikon e Luiz: desenvolvimento das funcionalidades de clientes.
- Felipe e Matteo: desenvolvimento das funcionalidades de contatos.
- Gabriel e Giovanna: desenvolvimento dos menus e de outras funcionalidades e integrações do sistema.
Observações
- Os dados ficam armazenados nas matrizes durante a execução do programa.
- Os métodos aumentarMatrizClientes e aumentarMatrizContatos ampliam as matrizes em uma linha, preservando os dados existentes.
- Os arquivos CSV devem manter os nomes clientes.csv e contatos.csv para que o carregamento funcione.
