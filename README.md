# 🍕 API Food Items - Spring Boot CRUD

Esta é uma API RESTful desenvolvida em Java com o ecossistema Spring Boot para o gerenciamento de um cardápio de itens alimentícios. O projeto realiza todas as operações básicas de um sistema (CRUD): Criar, Ler, Atualizar e Deletar alimentos.

---

## 🛠️ Tecnologias Utilizadas

* **Java 17** - Linguagem de programação principal.
* **Spring Boot 3.2.5** - Framework para agilizar o desenvolvimento.
* **Spring Data JPA** - Para persistência de dados e mapeamento objeto-relacional.
* **MySQL** - Banco de dados relacional (via XAMPP).
* **Maven** - Gerenciador de dependências do projeto.

---

## 🔌 Rotas da API

Todas as requisições devem ser feitas utilizando o prefixo `http://localhost:8081/api/foods`.

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| **GET** | `/api/foods` | Lista todos os alimentos cadastrados. |
| **GET** | `/api/foods/{id}` | Busca um alimento específico pelo seu número de ID. |
| **POST** | `/api/foods` | Cadastra um novo alimento no cardápio. |
| **PUT** | `/api/foods/{id}` | Atualiza os dados de um alimento existente. |
| **DELETE** | `/api/foods/{id}` | Remove um alimento do banco de dados. |

### Exemplo de Corpo (JSON) para POST / PUT:
```json
{
  "name": "Hambúrguer Artesanal",
  "price": 39.90
}
```

---

## 🚀 Como Executar o Projeto Localmente

### Pré-requisitos:
* Ter o **Java 17** instalado na máquina.
* Ter o **XAMPP** ou servidor MySQL rodando localmente na porta **3307**.

### Passo a Passo:

1. **Clonar o repositório:**
   ```bash
   git clone https://github.com
   ```

2. **Entrar na pasta correta:**
   ```bash
   cd api-foods-springboot/firstApp
   ```

3. **Garantir que o MySQL está ativo:**
   * Abra o painel de controle do XAMPP e inicie o serviço do MySQL (Porta 3307).
   * O banco de dados chamado `springboot_curd` será criado automaticamente na primeira execução da API.

4. **Compilar e rodar a aplicação:**
   ```bash
   .\mvnw spring-boot:run
   ```

A API estará ativa e pronta para receber requisições através do endereço `http://localhost:8081`.
