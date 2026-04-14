# 🚀 Projeto Java API Spring Boot

Sistema baseado em **arquitetura de microserviços** desenvolvido com **Spring Boot**, com comunicação entre serviços e organização voltada para aplicações reais de mercado.

---

## 📌 Sobre o Projeto

Este projeto simula uma estrutura de backend moderna utilizando múltiplos serviços independentes, incluindo:

* 🧩 API de produtos
* 🛒 API de compras
* 👤 API de usuários
* 🌐 Gateway de entrada
* 🧠 Cliente de comunicação entre serviços

O objetivo é demonstrar conhecimentos em:

* Arquitetura de microserviços
* Desenvolvimento com Spring Boot
* Integração entre APIs
* Boas práticas de organização de projeto

---

## 🛠️ Tecnologias Utilizadas

* ☕ Java 17
* 🚀 Spring Boot
* 🌐 Spring Web
* 🗄️ PostgreSQL
* 🐳 Docker
* ☸️ Kubernetes (YAML configs)
* 📦 Maven
* 🔗 REST APIs

---

## 🧱 Estrutura do Projeto

```bash
gateway/           # Gateway principal (entrada das requisições)
product-api/       # Serviço de produtos
shopping-api/      # Serviço de compras
shopping-client/   # Cliente para comunicação entre APIs
user-api/          # Serviço de usuários
```

---

## ⚙️ Como Executar o Projeto

### 🔹 Pré-requisitos

* Java 17+
* Maven
* Docker (opcional)

---

### ▶️ Rodando localmente

```bash
# Clone o projeto
git clone https://github.com/bruno-alves-lopes-dev/projeto-java-api-springboot.git

# Acesse a pasta
cd projeto-java-api-springboot

# Execute cada serviço separadamente
mvn spring-boot:run
```

---

### 🐳 Rodando com Docker

```bash
docker-compose up -d
```

---

## 🔗 Endpoints (exemplo)

| Método | Endpoint      | Descrição            |
| ------ | ------------- | -------------------- |
| GET    | /product      | Lista produtos       |
| GET    | /product/{id} | Busca produto por ID |
| POST   | /product      | Cria novo produto    |

---

## 📊 Diferenciais do Projeto

✔️ Arquitetura modular
✔️ Separação de responsabilidades
✔️ Integração entre serviços
✔️ Pronto para deploy em containers
✔️ Base para sistemas escaláveis

---

## 👨‍💻 Autor

**Bruno Alves Lopes**

🔗 LinkedIn: https://www.linkedin.com/in/bruno-alves-lopes-dev
💻 GitHub: https://github.com/bruno-alves-lopes-dev

---

## 🚀 Status do Projeto

✅ Em desenvolvimento contínuo
🔥 Pronto para evoluções e melhorias

---

## 💡 Próximos Passos

* 🔐 Implementar autenticação (JWT)
* 📦 Melhorar tratamento de erros
* 📊 Adicionar logs e monitoramento
* 🚀 Deploy em ambiente cloud

---
