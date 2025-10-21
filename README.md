# Projeto Exemplo: Servlet → DTO → JSP com Banco H2 e Jetty

**Autor:** Prof. Edson Orivaldo Lessa Junior
**Disciplina:** Programação Avançada (Java)
**Ciclo:** 54
**Universidade:** Unicesumar

---

## Introdução

Olá, alunos!

Este projeto é um exemplo didático para demonstrar um fluxo comum em aplicações web Java, utilizando tecnologias fundamentais como Servlets, JSPs e um banco de dados em memória (H2). O objetivo é ilustrar a separação de responsabilidades e o padrão MVC (Model-View-Controller) de uma forma simples.

Vamos rodar a aplicação usando o Maven com o plugin do Jetty, um servidor web leve e prático para desenvolvimento.

## O que você vai precisar?

Antes de começar, garanta que você tenha instalado:

1.  **JDK 17 ou superior:** O Java Development Kit é essencial para compilar e rodar o código Java.
2.  **Maven 3.8 ou superior:** O Maven é uma ferramenta para gerenciar as dependências (bibliotecas) do projeto e automatizar o processo de build (compilação e empacotamento).

## Como Rodar o Projeto

É bem simples! Abra o seu terminal ou prompt de comando, navegue até a pasta raiz do projeto (onde está o arquivo `pom.xml`) e execute o seguinte comando:

```bash
mvn clean package jetty:run
```
**O que esse comando faz?**

- `mvn clean`: Limpa compilações anteriores (apaga a pasta `target`).
- `mvn package`: Compila o código Java, baixa as dependências necessárias (como o H2 e o JSTL) e empacota a aplicação em um arquivo `.war` (Web Application Archive).
- `mvn jetty:run`: Inicia o servidor Jetty e implanta (deploy) a aplicação contida no `.war`.

Após executar o comando, o servidor Jetty estará rodando. Agora você pode acessar a aplicação no seu navegador:

- **Página Inicial:** [http://localhost:8080/app/](https://www.google.com/search?q=http://localhost:8080/app/)
- **Lista de Produtos:** [http://localhost:8080/app/produtos](https://www.google.com/search?q=http://localhost:8080/app/produtos)

Para parar o servidor, volte ao terminal e pressione `Ctrl + C`.

## Estrutura do Projeto

Vamos entender como os arquivos estão organizados:
```
`src/main/java/br/com/exemplo  # Código fonte Java
├── config/AppInitializer.java         # Listener que inicializa o banco H2 quando a aplicação sobe
├── dao/Database.java                  # Classe para obter conexão com H2 e criar tabelas/dados iniciais
├── dao/ProdutoDAO.java                # Data Access Object: Responsável por buscar dados dos produtos no banco
├── dto/ProdutoDTO.java                # Data Transfer Object: Representa os dados do produto formatados para a tela (View)
├── model/Produto.java                 # Entidade: Representa a tabela 'produto' do banco de dados
├── service/ProdutoService.java        # Camada de Serviço: Contém a lógica de negócio (busca produtos e converte para DTO)
└── web/ProdutoServlet.java            # Servlet (Controller): Recebe requisições web, chama o Service e encaminha para a JSP

src/main/webapp                 # Arquivos da aplicação web
├── index.jsp                          # Página inicial simples com link para a lista de produtos
└── WEB-INF/                           # Diretório de configuração e arquivos protegidos
├── web.xml                        # Descritor de implantação: Mapeia Servlets para URLs, configura listeners
└── views/produtos.jsp             # JSP (View): Página que exibe a lista de produtos em uma tabela HTML`
```
- `pom.xml`: Arquivo de configuração do Maven. Define as dependências do projeto (Servlet API, JSTL, H2) e configura plugins (compilador Java, Jetty).

## Fluxo da Aplicação: Listando Produtos

Quando você acessa a URL `/produtos`, acontece o seguinte:

1. **Requisição Chega ao Servidor:** O Jetty recebe a requisição para `/app/produtos`.
2. **Mapeamento no `web.xml`:** O `web.xml` define que a URL `/produtos` é gerenciada pelo `ProdutoServlet`.
3. **Servlet (Controller) Acionado:** O método `doGet` do `ProdutoServlet` é executado.
4. **Chamada ao Serviço:** O Servlet chama o método `listarProdutosParaVitrine()` da classe `ProdutoService`.
5. **Serviço Consulta o DAO:** O `ProdutoService` instancia `ProdutoDAO` e chama seu método `listarTodos()`.
6. **DAO Acessa o Banco:** O `ProdutoDAO` obtém uma conexão com o banco H2 (usando `Database.getConnection()`) e executa a query SQL `SELECT id, nome, preco, promocao FROM produto ORDER BY nome`.
7. **Mapeamento Entidade:** O `ProdutoDAO` recebe os resultados da query e cria uma lista de objetos `Produto` (nossa Entidade), populando seus atributos com os dados das colunas da tabela.
8. **Retorno para o Serviço:** O DAO retorna a lista de `Produto` para o `ProdutoService`.
9. **Mapeamento para DTO:** O `ProdutoService` percorre a lista de `Produto`. Para cada `Produto`, ele:
    - Formata o `preco` para o formato de moeda Brasileira (R$) usando `NumberFormat`.
    - Cria um objeto `ProdutoDTO` copiando os dados relevantes (`id`, `nome`, `promocao`) e usando o preço já formatado (`precoFormatado`).
    - Adiciona o `ProdutoDTO` a uma nova lista.
10. **Retorno para o Servlet:** O Serviço retorna a lista de `ProdutoDTO` para o `ProdutoServlet`.
11. **Servlet Prepara a View:** O Servlet adiciona a lista de DTOs como um atributo na requisição: `request.setAttribute("produtos", listaDTO)`.
12. **Encaminhamento para JSP:** O Servlet obtém um `RequestDispatcher` para a página `produtos.jsp` e encaminha a requisição (junto com os atributos) para ela.
13. **JSP (View) Renderiza HTML:** A página `produtos.jsp` é processada no servidor:
    - Recupera a lista de "produtos" do `request.getAttribute("produtos")`.
    - Usa *scriptlets* Java (`<% ... %>`) para verificar se a lista não é nula.
    - Itera sobre a lista usando um `for` clássico.
    - Para cada `ProdutoDTO`, extrai os dados (`getId()`, `getNome()`, `getPrecoFormatado()`, `isPromocao()`) usando expressões JSP (`<%= ... %>`).
    - Monta uma linha (`<tr>`) de uma tabela HTML (`<table>`).
    - Usa um `if` dentro dos scriptlets para verificar se `p.isPromocao()` é verdadeiro. Se for, adiciona uma classe CSS (`promo`) à linha e exibe um "badge" (Em Promoção); caso contrário, exibe um hífen ().
14. **Resposta ao Navegador:** O HTML gerado pela JSP é enviado como resposta para o navegador do usuário, que exibe a tabela formatada.

## Destaques e Conceitos

- **MVC (Model-View-Controller):**
    - **Model:** `Produto.java` (representa os dados) e, de certa forma, `ProdutoDTO.java` (dados formatados para a view). O `ProdutoService` e `ProdutoDAO` manipulam o Model.
    - **View:** `produtos.jsp` (responsável pela apresentação).
    - **Controller:** `ProdutoServlet.java` (recebe requisições, coordena a busca de dados e escolhe a view).
- **DTO (Data Transfer Object):** O `ProdutoDTO` serve como um intermediário entre a camada de serviço/negócio e a camada de apresentação (view). Ele permite formatar os dados (como o preço) e enviar apenas o necessário para a tela, desacoplando a view da entidade do banco.
- **DAO (Data Access Object):** O `ProdutoDAO` encapsula a lógica de acesso ao banco de dados (SQL, conexão, tratamento de `ResultSet`), separando-a do resto da aplicação.
- **Service Layer:** O `ProdutoService` contém a lógica de negócio (neste caso, buscar os produtos e prepará-los para exibição, transformando Entidade em DTO).
- **H2 Database (In-Memory):** Usamos o H2 no modo "em memória". Isso significa que o banco de dados existe apenas enquanto a aplicação está rodando. Ao parar o servidor Jetty, os dados são perdidos. É ótimo para desenvolvimento e testes rápidos.
    - `jdbc:h2:mem:produtos`: Cria um banco chamado 'produtos' na memória.
    - `DB_CLOSE_DELAY=-1`: Impede que o banco seja fechado enquanto houver conexões ativas (importante para o modo memória).
    - **Seed de Dados:** A classe `AppInitializer` (configurada como um `listener` no `web.xml`) usa o `Database.init()` para criar a tabela `produto` e inserir alguns dados de exemplo assim que a aplicação inicia.
- **Scriptlets JSP:** A `produtos.jsp` usa código Java diretamente embutido (`<% ... %>`, `<%= ... %>`). Embora funcione, **não é a prática mais recomendada** atualmente. Alternativas mais modernas e limpas incluem JSTL (JSP Standard Tag Library) e EL (Expression Language), que separam melhor a lógica da apresentação. Usamos scriptlets aqui para simplificar e focar no fluxo principal.
- **Jetty via Maven:** Facilita muito iniciar um servidor web e rodar a aplicação sem precisar instalar um servidor separado (como Tomcat).

