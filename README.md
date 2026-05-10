# Sistema de Monitoramento de Fake News e Qualidade da Informação

Sistema simples de linha de comando para cadastro e classificação
de notícias, desenvolvido em Java puro.

## Funcionalidades

- Cadastrar notícias com classificação manual
- Cadastrar notícias com classificação automática
- Listar todas as notícias cadastradas

## Classificações disponíveis

| Classificação | Descrição |
|--------------|-----------|
| `confiavel`  | Notícia sem critérios suspeitos |
| `duvidosa`   | Notícia com um critério suspeito |
| `falsa`      | Notícia com dois ou mais critérios suspeitos |

## Critérios de classificação automática

A classificação automática analisa os seguintes critérios:
- Ausência de fonte no texto
- Uso de linguagem sensacionalista (`!!!`)
- Presença da palavra `URGENTE`
- Texto com menos de 10 caracteres

## Estrutura do Projeto

    src/
    ├── modelo/
    │   ├── Noticia.java           → entidade que representa uma notícia
    │   ├── EClassificacao.java    → enum com as classificações válidas
    │   └── EOpcaoMenu.java        → enum com as opções do menu
    ├── servico/
    │   ├── NoticiaService.java    → cadastro e listagem de notícias
    │   └── AnalisadorService.java → análise e classificação automática
    ├── ui/
    │   └── Menu.java              → interface de interação com o usuário
    └── Main.java                  → ponto de entrada do sistema

## Como executar

**Pré-requisitos:**
- Java 11 ou superior instalado

**Passos:**
1. Clone o repositório
```bash
git clone <url-do-repositorio>
```

2. Compile o projeto
```bash
javac -d out src/**/*.java src/Main.java
```

3. Execute o sistema
```bash
java -cp out Main
```

## Como usar

Ao executar o sistema, o seguinte menu será exibido:

===== Sistema de Monitoramento de Notícias =====

1 - Adicionar notícia manualmente 

2 - Adicionar notícia com classificação automática

3 - Listar notícias cadastradas

4 - Sair


## Integrantes

- Igor Silva Bento