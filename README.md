# Java e JDBC - Byte Bank

[![Java](https://img.shields.io/badge/Java-17-blue.svg)](https://adoptium.net/)
[![JDBC](https://img.shields.io/badge/JDBC-4.0-green.svg)](https://docs.oracle.com/javase/8/docs/technotes/guides/jdbc/)

## Sobre o Projeto

Este repositório documenta meu aprendizado no curso **"Java e JDBC: trabalhando com um banco de dados"** da Alura. O projeto consiste no desenvolvimento de uma aplicação Java que implementa um **CRUD** (Create, Read, Update, Delete) completo, interligado a um banco de dados relacional.

O foco principal é compreender como conectar uma aplicação Java a um banco de dados utilizando a API JDBC (Java Database Connectivity), executar comandos SQL para manipular dados e aplicar boas práticas de segurança, como a proteção de informações sensíveis.

## Tecnologias Utilizadas

- **Java** - Linguagem de programação utilizada no projeto.
- **JDBC (Java Database Connectivity)** - API padrão para conexão e execução de consultas SQL em bancos de dados relacionais.
- **Banco de Dados** - Sistema gerenciador de banco de dados utilizado para persistência.
- **Maven** - Ferramenta de gerenciamento de dependências e build do projeto.
- **IDE** - Ambiente de desenvolvimento integrado, como IntelliJ IDEA.

## Estrutura do Projeto

O projeto está organizado da seguinte forma:

- **Código-fonte principal** - Contém as classes Java que implementam a lógica de conexão, as operações CRUD e a interação com o banco de dados.
- **Arquivos de configuração** - Arquivos utilizados para configurar a conexão com o banco de dados, mantendo credenciais e parâmetros em local seguro.
- **.gitignore** - Arquivo que especifica quais arquivos e pastas devem ser ignorados pelo controle de versão Git.

## Funcionalidades Implementadas

Com base no histórico de commits e na descrição do projeto, as seguintes funcionalidades foram desenvolvidas:

- **Conexão com o Banco de Dados:** Estabelecimento de uma conexão entre a aplicação Java e o banco de dados utilizando JDBC.
- **Operações CRUD:**
    - **Create (Inserir):** Inserção de novos registros no banco de dados.
    - **Read (Consultar):** Consulta e recuperação de dados armazenados.
    - **Update (Atualizar):** Atualização de registros existentes.
    - **Delete (Remover):** Remoção de registros do banco de dados.
- **Segurança de Dados:** Proteção de informações sensíveis, como credenciais de acesso ao banco de dados, através da não inclusão desses dados no versionamento.
- **Projeto Finalizado:** A aplicação foi concluída com todas as funcionalidades do CRUD integradas e funcionando.

## Como Utilizar Este Repositório

1.  **Clone o repositório** para sua máquina local:
    ```bash
    git clone https://github.com/Gabriel-Castro4/Curso-Alura-Java-e-JDBC-trabalhando-com-um-banco-de-dados-Byte_bank.git
    ```
2.  **Importe o projeto** para sua IDE de preferência.
3.  **Configure o banco de dados:**
    *   Certifique-se de ter um SGBD instalado e em execução.
    *   Crie um banco de dados para a aplicação.
    *   Configure as credenciais de acesso em um arquivo de propriedades, garantindo que este arquivo não seja versionado.
4.  **Execute a aplicação** para testar as operações do CRUD.
5.  **Acompanhe o progresso** através dos commits, cada um representando um avanço no desenvolvimento.

## Principais Aprendizados

Este projeto proporcionou a aplicação prática de conceitos fundamentais para o desenvolvimento de aplicações Java com persistência em banco de dados, incluindo:

- A utilização da API JDBC para conectar e executar comandos SQL.
- A implementação de um CRUD completo em uma aplicação Java.
- A importância de proteger dados sensíveis e a prática de não versioná-los.
- A integração entre a lógica de negócio em Java e a camada de persistência.

## Referências

- [Documentação Oficial do JDBC](https://docs.oracle.com/javase/8/docs/technotes/guides/jdbc/)
- [Alura - Curso Java e JDBC](https://www.alura.com.br/)

## Autor

**Gabriel Castro**
- GitHub: [@Gabriel-Castro4](https://github.com/Gabriel-Castro4)
