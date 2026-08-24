# DIO Spring Boot - Final Project 05: Spring AI (budgeting)

> **Spring Boot + Spring AI + Google Gemini + Tool Calling + processamento de áudio + arquitetura em camadas**

### Descrição :

> **API financeira inteligente com Spring Boot, Spring AI e Google Gemini, com Tool Calling, transcrição de áudio e síntese de voz.**

# 🤖 Spring AI Gemini — Financial Assistant

# 🤖 Spring AI Gemini — Financial Assistant

API financeira inteligente desenvolvida com **Java, Spring Boot, Spring AI e Google Gemini**, capaz de interpretar comandos em linguagem natural, executar operações financeiras por meio de **Tool Calling** e trabalhar com entrada e saída de áudio.

O projeto é um **rebuild do módulo ****`05-spring-ai`**** do Spring Boot Learning Track da DIO**, substituindo a integração original com OpenAI por **Google Gemini**.

---

## 🚀 Sobre o projeto

O objetivo deste projeto é demonstrar, de forma prática, como integrar **IA Generativa a uma aplicação Backend Java**, mantendo as regras de negócio independentes do provedor de IA.

A aplicação permite que o usuário interaja com o sistema utilizando linguagem natural.

Por exemplo:

> "Gastei 40 reais no supermercado."

A aplicação pode:

1. 🎤 Receber o áudio do usuário;
2. 📝 Converter a fala em texto;
3. 🧠 Enviar o texto para o Google Gemini;
4. 🔧 O Gemini identificar a operação necessária;
5. 🛠️ Executar uma Tool;
6. 💼 A Tool chamar o Use Case correspondente;
7. 💾 Persistir a transação no banco de dados;
8. 💬 Gerar uma resposta textual;
9. 🔊 Converter a resposta em áudio;
10. 🎧 Retornar o áudio para o usuário.

---

## 🧠 Arquitetura

```text
                  ┌───────────────────┐
                  │      Usuário      │
                  └─────────┬─────────┘
                            │
                         🎤 Áudio
                            │
                            ▼
               ┌────────────────────────┐
               │ Gemini Transcription   │
               │      Speech → Text     │
               └───────────┬────────────┘
                           │
                        String
                           │
                           ▼
               ┌────────────────────────┐
               │    Spring AI           │
               │     ChatClient         │
               └───────────┬────────────┘
                           │
                           ▼
               ┌────────────────────────┐
               │     Google Gemini      │
               │                        │
               │    Tool Calling        │
               └───────────┬────────────┘
                           │
                           ▼
               ┌────────────────────────┐
               │         Tool           │
               └───────────┬────────────┘
                           │
                           ▼
               ┌────────────────────────┐
               │       Use Case         │
               │    Regra de negócio    │
               └───────────┬────────────┘
                           │
                           ▼
               ┌────────────────────────┐
               │         MySQL          │
               └───────────┬────────────┘
                           │
                           ▼
                     Resposta
                           │
                           ▼
               ┌────────────────────────┐
               │     Gemini TTS         │
               │      Text → Speech     │
               └───────────┬────────────┘
                           │
                           ▼
                         🔊 Áudio

```

---

## 🏗️ Arquitetura da aplicação

O projeto procura manter uma separação entre **regra de negócio** e **infraestrutura de IA**.

```text
src/main/java/dio/budgeting
│
├── application
│   ├── input
│   ├── output
│   ├── ListTransactionsByCategoryUseCase
│   └── PersistTransactionUseCase
│
├── domain
│
└── infrastructure
    │
    ├── ai
    │   └── gemini
    │       ├── GeminiChatService
    │       ├── GeminiTranscriptionService
    │       ├── GeminiSpeechService
    │       └── TransactionTools
    │
    ├── http
    │
    └── persistence

```

### Princípio utilizado

O Gemini não acessa diretamente o banco de dados.

O fluxo é:

```text
Gemini
   ↓
Tool
   ↓
Use Case
   ↓
Domain
   ↓
Repository
   ↓
MySQL

```

Isso mantém a IA desacoplada das regras de negócio.

---

# 🧩 Principais funcionalidades

## 💬 Conversação com Gemini

Utilização do:

```text
Spring AI
    ↓
ChatClient
    ↓
Google Gemini

```

O `ChatClient` fornece uma abstração para comunicação com o modelo.

---

## 🔧 Tool Calling

O Gemini pode identificar que determinada solicitação precisa executar uma operação da aplicação.

Exemplo:

```text
Usuário:

"Gastei R$ 40 no supermercado."

```

O modelo pode identificar:

```text
Tool:
registerTransaction()

```

A aplicação então executa:

```text
TransactionTool
       ↓
PersistTransactionUseCase
       ↓
Repository
       ↓
MySQL

```

A IA não contém a regra de persistência.

---

# 🎤 Speech-to-Text

A aplicação também possui uma camada de transcrição:

```text
Audio
  ↓
Gemini
  ↓
String

```

Exemplo:

```text
🎤 "Gastei quarenta reais no supermercado."

              ↓

"gastei quarenta reais no supermercado"

```

A interface utilizada é:

```java
public interface AudioTranscriptionService {

    String transcribe(Resource audio);
}

```

A abstração permite substituir o provider de áudio sem modificar as demais camadas.

---

# 🔊 Text-to-Speech

Depois que o Gemini produz uma resposta:

```text
String
  ↓
Gemini TTS
  ↓
byte[]

```

Exemplo:

```text
"Transação registrada com sucesso."

                ↓

             🔊 Áudio

```

Interface:

```java
public interface SpeechService {

    byte[] synthesize(String text);
}

```

---

# 🛠️ Tecnologias utilizadas

| TecnologiaUtilização |                               |
| -------------------- | ----------------------------- |
| Java                 | Linguagem principal           |
| Spring Boot          | Backend                       |
| Spring AI            | Integração com IA             |
| Google Gemini        | Modelo de IA                  |
| Google GenAI SDK     | Recursos de áudio             |
| Tool Calling         | Execução de funções           |
| Spring Data JPA      | Persistência                  |
| MySQL                | Banco de dados                |
| Gradle               | Gerenciamento de dependências |
| JUnit                | Testes                        |
| Docker Compose       | Ambiente de desenvolvimento   |

---

# 📚 Conceitos demonstrados

Este projeto foi desenvolvido para estudar e demonstrar:

* Java moderno
* Spring Boot
* APIs REST
* Spring AI
* Generative AI
* LLM
* Google Gemini
* Prompt Engineering
* Tool Calling
* Speech-to-Text
* Text-to-Speech
* Multimodal AI
* Dependency Injection
* Interfaces
* Services
* Use Cases
* Domain Layer
* Repository Pattern
* Separation of Concerns
* Dependency Inversion
* Clean Architecture
* Testes automatizados
* Integração com banco de dados

---

# 🔐 Configuração

## 1. Obter uma API Key

Crie uma API Key para a Gemini API através do Google AI Studio.

Depois configure a variável de ambiente:

```text
GEMINI_API_KEY=sua_chave

```

A aplicação não deve armazenar a chave diretamente no código-fonte.

---

## 2. Configuração do Spring AI

Exemplo:

```properties
spring.ai.google.genai.api-key=${GEMINI_API_KEY}

spring.ai.google.genai.chat.model=gemini-2.5-flash

```

---

# 💰 Free Tier

O projeto foi planejado para desenvolvimento e estudo utilizando os recursos gratuitos disponibilizados pela API Gemini, respeitando os limites de utilização definidos pelo Google.

**Free Tier não significa utilização ilimitada.**

Os limites e modelos disponíveis podem mudar, portanto consulte a documentação oficial do Google antes de utilizar o projeto em produção.

---

# 📌 Status do projeto

### Implementado

* Spring Boot
* Java
* MySQL
* JPA
* REST API
* Use Cases
* Integração Spring AI
* Google Gemini
* ChatClient
* Tool Calling
* Speech-to-Text
* Text-to-Speech

### Em desenvolvimento

* Testes de integração completos
* Tratamento avançado de erros da API Gemini
* Validação de arquivos de áudio
* Conversão de formatos de áudio
* Documentação OpenAPI/Swagger
* Dockerização completa
* Observabilidade
* Métricas de consumo da API

---

# 🎯 Objetivo educacional

Este projeto não tem como objetivo apenas criar um chatbot.

O principal objetivo é demonstrar como **IA Generativa pode ser incorporada a uma aplicação Backend tradicional sem transferir as regras de negócio para o modelo de IA**.

A IA funciona como uma camada de interpretação e decisão:

```text
Linguagem natural
       ↓
       IA
       ↓
Tool Calling
       ↓
Aplicação
       ↓
Regra de negócio
       ↓
Dados

```

## 🚀 Sobre o projeto

O objetivo deste projeto é demonstrar, de forma prática, como integrar **IA Generativa a uma aplicação Backend Java**, mantendo as regras de negócio independentes do provedor de IA.

A aplicação permite que o usuário interaja com o sistema utilizando linguagem natural.

Por exemplo:

> "Gastei 40 reais no supermercado."

A aplicação pode:

1. 🎤 Receber o áudio do usuário;
2. 📝 Converter a fala em texto;
3. 🧠 Enviar o texto para o Google Gemini;
4. 🔧 O Gemini identificar a operação necessária;
5. 🛠️ Executar uma Tool;
6. 💼 A Tool chamar o Use Case correspondente;
7. 💾 Persistir a transação no banco de dados;
8. 💬 Gerar uma resposta textual;
9. 🔊 Converter a resposta em áudio;
10. 🎧 Retornar o áudio para o usuário.

---

## 📖 Referências

* Spring AI
* Google Gemini API
* Google GenAI SDK
* Spring Boot
* Spring Data JPA
* DIO Spring Boot Learning Track

---

## ⭐ Projeto

Este projeto faz parte do meu processo de estudos e desenvolvimento de aplicações Backend com **Java, Spring Boot e Inteligência Artificial Generativa**.

