<div align="center">

```text
  .   ____          _            __ _ _
 /\\ / ___'_ __ _ _(_)_ __  __ _ \ \ \ \
( ( )\___ | '_ | '_| | '_ \/ _` | \ \ \ \
 \\/  ___)| |_)| | | | | || (_| |  ) ) ) )
  '  |____| .__|_| |_|_| |_\__, | / / / /
 =========|_|==============|___/=/_/_/_/
 :: Spring Boot ::                (v4.2.1)
```

# 🍃 Products API

**API REST para gerenciamento de produtos, construída com Spring Boot**

<img src="https://skillicons.dev/icons?i=java,spring,hibernate,maven" alt="Java, Spring, Hibernate e Maven" />

![Java](https://img.shields.io/badge/Java-21-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.2.1-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![H2](https://img.shields.io/badge/H2-em_memória-09476B?style=flat-square)
![Maven](https://img.shields.io/badge/Maven-build-C71A36?style=flat-square&logo=apachemaven&logoColor=white)

[Sobre](#-sobre) • [Tecnologias](#-tecnologias) • [Implementação](#-implementação) • [Como executar](#-como-executar) • [Rotas](#-rotas)

</div>

---

## 📖 Sobre

Primeiro projeto desenvolvido durante meus estudos de Spring Boot em um curso da Udemy. A aplicação implementa um **CRUD de produtos**, com busca por nome e preço, persistindo os dados em um banco H2 em memória.

## 🧰 Tecnologias

| Tecnologia | Uso no projeto |
|---|---|
| **Java 21** | Linguagem |
| **Spring Boot 4.2.1** | Base da aplicação e autoconfiguração |
| **Spring Web MVC** | Criação dos endpoints REST |
| **Spring Data JPA / Hibernate** | Persistência e consultas |
| **H2 Database** | Banco em memória, com console web |
| **Spring Boot DevTools** | Reinício automático em desenvolvimento |
| **Lombok** | Configurado no `pom.xml`, ainda não utilizado |
| **Maven** | Build e dependências |

## 🏗 Implementação

```mermaid
flowchart LR
    A([Cliente HTTP]) --> B[ProdutoController]
    B --> C[ProdutoRepository]
    C --> D[(H2)]
```

```text
src/main
├── java/github/com/PedroRomeroDev/productsApi
│   ├── controller/ProdutoController.java   # Endpoints REST
│   ├── model/Produto.java                  # Entidade JPA
│   ├── repository/ProdutoRepository.java   # Acesso a dados
│   └── ProductsApiApplication.java         # Classe principal
└── resources
    ├── application.yml                     # Configurações
    └── data.sql                            # Script da tabela
```

- **Entidade:** `Produto` é mapeada para a tabela com `@Entity`, `@Table` e `@Column`.
- **Repositório:** estende `JpaRepository` e usa *query methods* (`findByNome`, `findByPreco`, `findByNomeAndPreco`), sem SQL escrito à mão.
- **Controller:** recebe o repositório por **injeção via construtor** e gera o `id` de cada novo produto com `UUID`.
- **Banco:** a configuração fica em `application.yml`, e o `data.sql` é executado na inicialização.

### Modelo de dados

| Campo | Tipo (Java) | Descrição |
|---|---|---|
| `id` | `String` | UUID gerado pela API |
| `nome` | `String` | Nome do produto |
| `descricao` | `String` | Descrição do produto |
| `preco` | `double` | Preço do produto |

## 🚀 Como executar

**Pré-requisitos:** JDK 21 e Git.

```bash
git clone https://github.com/PedroRomeroDev/productsApi.git
cd productsApi
./mvnw spring-boot:run        # Windows: mvnw.cmd spring-boot:run
```

A API ficará disponível em `http://localhost:8080`.

### 🗄 Console do H2

Acesse `http://localhost:8080/h2-console` e informe:

| Campo | Valor |
|---|---|
| JDBC URL | `jdbc:h2:mem:produtos` |
| User Name | `sa` |
| Password | `password` |

> [!NOTE]
> O banco é em memória: os dados são apagados quando a aplicação é encerrada.

## 🔀 Rotas

| Método | Rota | Ação |
|:---:|---|---|
| 🟢 `POST` | `/produtos` | Cadastra um produto |
| 🔵 `GET` | `/produtos` | Lista ou filtra produtos |
| 🔵 `GET` | `/produtos/{id}` | Consulta um produto pelo ID |
| 🟠 `PUT` | `/produtos/{id}` | Atualiza um produto |
| 🔴 `DELETE` | `/produtos/{id}` | Remove um produto |

URL base: `http://localhost:8080`. Envie o header `Content-Type: application/json` nas requisições com corpo e substitua `{id}` pelo ID retornado no cadastro.

<details open>
<summary><b>🟢 Cadastrar produto</b></summary>

`POST /produtos`

```json
{
  "nome": "Teclado",
  "descricao": "Teclado mecânico",
  "preco": 199.90
}
```

Resposta `200 OK`:

```json
{
  "id": "3f2b8c1e-9a47-4d2b-b6f1-7c5e0a9d1234",
  "nome": "Teclado",
  "descricao": "Teclado mecânico",
  "preco": 199.9
}
```

</details>

<details>
<summary><b>🔵 Listar e filtrar</b></summary>

| Requisição | Resultado |
|---|---|
| `GET /produtos` | Todos os produtos |
| `GET /produtos?nome=Teclado` | Filtra por nome |
| `GET /produtos?preco=199.90` | Filtra por preço |
| `GET /produtos?nome=Teclado&preco=199.90` | Filtra por nome e preço |

Resposta `200 OK`:

```json
[
  {
    "id": "3f2b8c1e-9a47-4d2b-b6f1-7c5e0a9d1234",
    "nome": "Teclado",
    "descricao": "Teclado mecânico",
    "preco": 199.9
  }
]
```

Os filtros são opcionais e buscam valores **exatos**.

</details>

<details>
<summary><b>🔵 Consultar por ID</b></summary>

`GET /produtos/{id}`

Resposta `200 OK`:

```json
{
  "id": "3f2b8c1e-9a47-4d2b-b6f1-7c5e0a9d1234",
  "nome": "Teclado",
  "descricao": "Teclado mecânico",
  "preco": 199.9
}
```

Se o ID não existir, a resposta é `200 OK` com o corpo vazio.

</details>

<details>
<summary><b>🟠 Atualizar produto</b></summary>

`PUT /produtos/{id}`

```json
{
  "nome": "Teclado RGB",
  "descricao": "Teclado mecânico RGB",
  "preco": 249.90
}
```

Resposta `200 OK` sem corpo. Envie todos os campos, pois o registro é substituído por inteiro. Se o ID não existir, um novo registro é criado com ele.

</details>

<details>
<summary><b>🔴 Remover produto</b></summary>

`DELETE /produtos/{id}`

Não exige corpo. A resposta é `200 OK` sem corpo, mesmo que o ID não exista.

</details>

<div align="center">

Desenvolvido por [**Pedro Romero**](https://github.com/PedroRomeroDev) 🍃

</div>
