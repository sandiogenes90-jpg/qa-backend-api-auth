# QA Backend API — Auth Tests

Projeto focado em **testes automatizados de API com autenticação**, utilizando uma **Fake API local** para simular **cenários reais de mercado** no contexto de **QA Backend**.

Este projeto representa a **Fase 1** de uma trilha de estudos em testes de API.

---

## 🎯 Objetivo do Projeto

- Testar autenticação via **Bearer Token**
- Validar **status HTTP** (`200`, `401`, `403`)
- Validar **respostas JSON**
- Cobrir cenários **positivos e negativos**
- Validar **contrato da API** com **JSON Schema**
- Organizar testes por domínio (`auth`)

---

## 🧪 Tipos de Testes Implementados

- ✅ Login com credenciais válidas (`POST /login`)
- ❌ Login com credenciais inválidas
- 🔐 Validação do token retornado na autenticação
- 🚫 Validação de acesso não autorizado
- 📜 Validação de contrato da resposta usando **JSON Schema**

---

## 🧰 Stack Utilizada

- Kotlin  
- Rest Assured  
- JUnit 5  
- Gradle  
- Git  

---

## ▶️ Como executar o projeto

### 1️⃣ Subir a Fake API

Em um terminal:

```bash
cd fake-api
node server.js

---


### A Fake API será iniciada em:

http://localhost:3000

## 2️⃣ Executar os testes automatizados 

Em outro terminal, na raiz do projeto:

./gradlew clean test

---
## 🧱 Fake API

O projeto utiliza uma (Fake API local) para simular um serviço real de autenticação, permitindo:

-Isolamento dos testes
-Execução offline
-Controle total dos cenários de sucesso e erro
-Maior confiabilidade e reprodutibilidade dos testes

## 📜 Contrato de API

O endpoint de autenticação possui (validação de contrato) utilizando (JSON Schema), garantindo que:

-O campo (token) exista na resposta
-O tipo dos dados seja respeitado
-Alterações indevidas na API quebrem o build automaticamente

## 📁 Estrutura do Projeto

src/test/kotlin/
└── api
    └── auth
        ├── LoginTest.kt
        └── AuthContractTest.kt

src/test/resources/
└── contracts
    └── auth.schema.json

fake-api/
└── server.js

## 🔗 API de Referência

Este projeto utiliza como referência conceitual a API pública ReqRes:
https://reqres.in

Endpoints usados como base de estudo:

-POST /login
-GET /users
-GET /users/{id}

👤 Autor

Diógenes J. de Santana
QA Backend | Testes de API | Automação
