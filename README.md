<div align="center">
  <!-- Substitui o link abaixo pelo caminho real do teu logotipo no repositório -->
  <img src="https://github.com/FernandoFranciscoEduardoAfonso/Portaria_digital/blob/master/src/main/resources/images/instic_logo_branco.png" alt="INSTIC Logo" width="200"/>
  
  <h1>Portaria Digital do INSTIC</h1>
  <p><strong>Sistema inteligente de controlo de entrada e saída para a instituição.</strong></p>

  ![Disciplina](https://img.shields.io/badge/disciplina-Estrutura%20de%20Dados%20I-blue.svg)
  ![Tech](https://img.shields.io/badge/stack-Java%20%7C%20JavaFX%20%7C%20SQLite%20%7C%20ZXing-orange.svg)
</div>

---

## 📑 Índice
1. [Sobre o Projeto](#-sobre-o-projeto)
2. [Funcionalidades](#-funcionalidades)
3. [Arquitetura e Estruturas de Dados](#-arquitetura-e-estruturas-de-dados)
4. [Stack Tecnológico](#-stack-tecnológico)
5. [Como Executar o Projeto](#-como-executar-o-projeto)
6. [Equipa de Desenvolvimento](#-equipa-de-desenvolvimento)

---

## 📖 Sobre o Projeto

A **Portaria Digital do INSTIC** é uma aplicação desktop desenvolvida no âmbito da disciplina de **Estrutura de Dados I**. O objetivo central é modernizar e automatizar o controlo de acesso à instituição, substituindo os registos manuais por um sistema rápido, fiável e digital.

O sistema responde em tempo real a quatro questões fundamentais de segurança:
1. **Quem** está atualmente nas instalações?
2. **Quantas** pessoas estão no total (por categoria)?
3. **Quanto tempo** cada indivíduo já permaneceu no recinto?
4. **Registo** (Log) cronológico e fiável de todas as entradas e saídas.

---

## ⚙️ Funcionalidades

### 👮‍♂️ Módulo do Segurança (Portaria)
* **Leitura de QR Code:** Integração com webcam para ler o passe do utilizador (via ZXing).
* **Plano B (Fallback):** Campo de introdução manual do Nº de Processo em caso de falha da câmara.
* **Registo de Visitantes:** Registo rápido de pessoas externas (Nome, BI, Motivo da Visita).
* **Registo Automático:** Cálculo de tempo de permanência e atualização em tempo real.

### 🖥️ Dashboard (Gestão em Tempo Real)
* **Lista de Presentes:** Tabela dinâmica com os utilizadores que estão dentro da instituição.
* **Contadores Rápidos:** Total de pessoas separadas por categoria (Estudantes, Professores, Funcionários, Visitantes).
* **Feed de Atividade:** Histórico visual das últimas 10 ações realizadas na portaria.

### 🔐 Módulo Administrativo (Admin)
* **Gestão de Identidades (CRUD):** Criar, consultar, atualizar e eliminar utilizadores (Estudantes, Professores, Funcionários).
* **Gestão de Logs:** Consulta ao histórico completo de entradas e saídas com filtros por data.

---

## 🧠 Arquitetura e Estruturas de Dados

Para demonstrar o domínio dos conceitos da disciplina, o sistema aplica as seguintes estruturas na sua lógica de negócio:

* **Lista Duplamente Ligada:** Utilizada para permitir ao Administrador navegar para a frente e para trás no histórico das últimas 100 ações (otimização em memória, sem consultar a base de dados a cada clique).
* **Fila (Queue):** Utilizada como *Buffer* de segurança. Se a câmara ler vários passes em rápida sucessão, os IDs entram numa fila (FIFO) para serem processados pela base de dados um a um.
* **Pilha (Stack):** Utilizada para gerir o Feed de Atividade. A última pessoa a passar na portaria é inserida no topo da pilha (LIFO) e aparece em primeiro na interface.
* **Lista Simplesmente Ligada:** Utilizada para listar os utilizadores ativos (presentes) no dashboard, permitindo inserções e remoções rápidas na memória.

---

## 🛠️ Stack Tecnológico

* **Linguagem:** Java 25
* **Interface Gráfica:** JavaFX (com tema moderno AtlantaFX)
* **Base de Dados:** SQLite (Persistência local)
* **Leitura de Código:** ZXing (Zebra Crossing)
* **Gestor de Dependências:** Maven

---

## 🚀 Como Executar o Projeto

### Pré-requisitos
* **JDK 25** instalado.
* **Maven** configurado.

### Passo a Passo

Att: Abre o cmd (Linha de comando) no seu computador e na pasta desejada

1. Clona o repositório:
   ```bash
   git clone https://github.com/FernandoFranciscoEduardoAfonso/Portaria_digital.git

2. Entra na pasta do projeto:
   ```bash
   cd Portaria_digital

3. Compila e corre a aplicação (a base de dados já incluída no repositório):
   ```bash
   mvn clean javafx:run

Nota: Se estiveres a usar o IntelliJ IDEA, não precisas de usar o terminal. Basta abrires o projeto e correres a classe Launcher.java diretamente pelo botão de Run.

<div align="left">
  <h3>Autores</h3>
  <ul>
    <li><strong>Fernando</strong> (Gestor de Projeto e Integração) - Coordenação, controlo de prazos e integração final.</li>
    <li><strong>Bernadeth</strong> (Frontend / UI-UX) - Desenho das telas, paleta de cores e responsividade.</li>
    <li><strong>Alécya</strong> (Estruturas - Pilhas e Filas) - Implementação das classes genéricas Pilha e Fila.</li>
    <li><strong>Serapião</strong> (Estruturas - Listas Ligadas) - Implementação da Lista Simples e Lista Dupla.</li>
    <li><strong>Joaquim</strong> (Backend / Câmara) - Lógica de leitura da webcam (ZXing) e extração de dados.</li>
    <li><strong>Edmar</strong> (Gestão de Dados) - Métodos CRUD e interação com a base de dados SQLite.</li>
    <li><strong>Simiana</strong> (QA / Testes) - Validação de regras de negócio e testes de usabilidade.</li>
  </ul>

  <p><strong>Orientador:</strong> Prof. Eng. Daniel Kasso.</p>
  <p><strong>Disciplina:</strong> Estrutura de Dados I - Universidade de Luanda (INSTIC).</p>
</div>
