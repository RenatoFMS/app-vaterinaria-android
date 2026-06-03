# 🐾 PetSaúde - Sistema de Clínica Veterinária

O **PetSaúde** é um aplicativo Android nativo desenvolvido em **Kotlin** voltado para o gerenciamento de clínicas veterinárias. O sistema permite realizar o controle de acessos por autenticação, além de gerenciar de forma completa (CRUD) os cadastros de clientes (donos), seus respectivos animais de estimação (pets) e o agendamento de consultas médicas.

---

## 🚀 Critérios do Projeto & Funcionalidades

De acordo com o planejamento do escopo do projeto, o aplicativo cumpre os seguintes requisitos core:
* **Funcionalidade (CRUD Completo):** Persistência local utilizando banco de dados **SQLite** para criar, ler, atualizar e deletar registros de consultas e cadastros.
* **Interface Visual:** Identidade visual customizada com logo, tela de abertura/autenticação padronizada e elementos dinâmicos (como Spinners e ListViews).
* **Versionamento:** Código hospedado e controlado via Git/GitHub com histórico estruturado de commits.

---

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Kotlin
* **Interface Gráfica:** XML (Layouts Android tradicionais)
* **Banco de Dados Local:** SQLite (`SQLiteOpenHelper` implementado na classe `DBHelper`)
* **IDE:** Android Studio

---

## 📱 Fluxo e Descrição das Telas

### 1. Tela de Autenticação (Login)
<img width="282" height="512" alt="image" src="https://github.com/user-attachments/assets/99628d6f-6d8e-4fe5-9948-2e44d37066c1" />

* **Arquivo de Código/Layout:** `LoginActivity.kt` / `activity_login.xml`
* **Descrição:** Primeira tela apresentada ao usuário. Garante a segurança do aplicativo solicitando credenciais de acesso (`Usuário` e `Senha`). Possui validação de campos para impedir acessos em branco e direciona o usuário autenticado para a central do sistema.

### 2. Menu Principal (Home)
<img width="313" height="512" alt="image" src="https://github.com/user-attachments/assets/6f153e51-f2e9-4de8-898c-09fa497113f5" />

* **Arquivo de Código/Layout:** `MainActivity.kt` / `activity_main.xml`
* **Descrição:** Funciona como o hub/scaffolding central de navegação do aplicativo. Apresenta o logotipo da clínica e oferece três botões principais de ação rápida para direcionamento do fluxo de trabalho:
    1.  *Cadastrar Dono e Pet*
    2.  *Marcar Consulta*
    3.  *Ver Consultas Agendadas*

### 3. Tela de Novo Cadastro (Dono e Pet)
<img width="339" height="630" alt="image" src="https://github.com/user-attachments/assets/3036a2c5-2b75-4303-a31c-32d99c4380c8" />


* **Arquivo de Código/Layout:** `CadastroPetActivity.kt` / `activity_cadastro.xml`
* **Descrição:** Formulado para a captação e inserção de dados no banco SQLite. Coleta de forma unificada as informações essenciais para o histórico médico do animal:
    * Nome do Dono (Cliente)
    * Nome do Pet
    * Espécie (Ex: Cão, Gato, Ave)
    * Telefone de Contato

### 4. Tela de Agendar Consulta
<img width="296" height="512" alt="image" src="https://github.com/user-attachments/assets/47bd5f47-976b-4712-a061-cf850334ac73" />

* **Arquivo de Código/Layout:** `AgendarConsultaActivity.kt` / `activity_agendar_consulta.xml`
* **Descrição:** Permite criar um novo agendamento médico. Esta tela consome os dados de pets previamente cadastrados no SQLite e os exibe dinamicamente em um componente `Spinner` (menu de seleção). O usuário define a Data, o Horário e descreve os Sintomas/Motivo da consulta.

### 5. Tela de Consultas Marcadas (Listagem e Operações)
<img width="293" height="512" alt="image" src="https://github.com/user-attachments/assets/20faa2f5-af28-4138-bc49-94beb136513d" />

* **Arquivo de Código/Layout:** `ListaConsultasActivity.kt` / `activity_listar.xml`
* **Descrição:** Renderiza uma lista dinâmica (`ListView`) contendo todas as consultas agendadas armazenadas no banco de dados. Exibe ícones informativos, o nome do pet, a data/hora e o motivo clínico. 
* **Recursos Avançados de CRUD:** Ao interagir com um item da lista, o aplicativo direciona o usuário para a tela de **Edição e Exclusão** (`EditarConsultaActivity.kt`), permitindo atualizar as informações do agendamento ou removê-lo definitivamente do histórico da clínica.

---

## 📂 Estrutura de Pastas Principal

```text
├── app
│   ├── src
│   │   ├── main
│   │   │   ├── java/com/example/app
│   │   │   │   ├── DBHelper.kt               # Gerenciador do Banco de Dados SQLite
│   │   │   │   ├── LoginActivity.kt          # Controle de Autenticação
│   │   │   │   ├── MainActivity.kt           # Menu Principal do App
│   │   │   │   ├── CadastroPetActivity.kt    # Fluxo de Cadastro
│   │   │   │   ├── AgendarConsultaActivity.kt# Fluxo de Agendamento
│   │   │   │   └── ListaConsultasActivity.kt # Visualização e Gestão de Registros
│   │   │   └── res
│   │   │       ├── layout/                   # Arquivos de interface (XML)
│   │   │       └── drawable/                 # Logos, ícones e recursos visuais
