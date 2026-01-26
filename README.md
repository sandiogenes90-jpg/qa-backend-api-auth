# QA Backend API — Auth Tests

Projeto focado em testes automatizados de API com autenticação,
simulando cenários reais de mercado em um contexto de QA Backend.

O objetivo é validar não apenas status HTTP, mas também contratos,
payloads e fluxo completo de autenticação.

---

## 🎯 Objetivo do Projeto

- Testar autenticação via token (Bearer)
- Validar status HTTP e respostas JSON
- Garantir contrato de API com JSON Schema
- Cobrir cenários positivos e negativos
- Organizar testes por domínio (auth)

---

## 🧪 Tipos de Testes Implementados

- ✅ Testes de autenticação (login com sucesso)
- ❌ Testes de erro (credenciais inválidas)
- 📄 Teste de contrato (JSON Schema)
- 🔐 Validação de token no response

---

## 🧰 Stack Utilizada

- Kotlin
- Rest Assured
- JUnit 5
- Gradle
- Git

---

## 🔗 API de Referência

- https://reqres.in

---

## ▶️ Como executar os testes

```bash
./gradlew clean test

---

##   📁 Estrutura do Projeto  

src/
 └── test/
     ├── kotlin/
     │   └── api/auth/
     │       ├── LoginTest.kt
     │       └── AuthContractTest.kt
     └── resources/
         └── contracts/
             └── auth.schema.json

