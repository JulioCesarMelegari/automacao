# 🤖 RPA Desktop PoC (Proof of Concept) - Java & SikuliX

Este projeto é uma **Prova de Conceito (PoC)** desenvolvida em Java para validar a viabilidade de automações robóticas de processos (RPA) em ambientes Desktop utilizando **visão computacional**. A biblioteca **SikuliX** foi utilizada para identificar elementos gráficos na tela por meio de reconhecimento de padrões de imagens (recortes de telas em formato `.jpg`/`.png`), simulando ações humanas de mouse e teclado de forma não intrusiva.

---

## 🎯 Escopo do Teste

O script orquestra uma sequência de tarefas automatizadas divididas em dois cenários distintos para validar cliques, duplos cliques, navegação por coordenadas (*offset*) e inserção de textos:

1. **Manipulação do Sistema Operacional (Windows):** Localiza o ícone da Lixeira na Área de Trabalho, executa um duplo clique para abrir, aguarda um intervalo de tempo e localiza o botão fechar para encerrar a janela.
2. **Automação de Software de Produtividade (OpenOffice):** Inicializa o pacote de escritório, abre um novo documento de texto, localiza a caixa de formatação, altera o tamanho da fonte manipulando o campo via teclado (`Ctrl + A` + `Backspace`) e insere uma string de texto diretamente na folha de trabalho.

---

## 🏗️ Estrutura de Classes do Projeto

O código foi modularizado separando as responsabilidades de cada contexto de automação:

*   **`App.java`**: O ponto de entrada (`main`) da aplicação. Funciona como o orquestrador do fluxo de trabalho, invocando os métodos sequencialmente.
*   **`Lixeira.java`**: Centraliza a lógica de interação com o sistema operacional (abrir e fechar a lixeira do Windows).
*   **`OpenOffice.java`**: Centraliza as interações com o editor de texto (abrir o software, acessar o documento, configurar a fonte com segurança de limpeza de campo e digitar dados textuais).

---

## 🛠️ Tecnologias Utilizadas

*   **Java 17** (Compatível com versões superiores)
*   **SikuliX API 2.0.5** (Mecanismo de visão computacional baseado em OpenCV)

---

## ⚙️ Pré-requisitos de Configuração e Ambiente

Como o SikuliX depende estritamente do mapeamento de pixels da interface gráfica, o ambiente físico deve respeitar os seguintes parâmetros estruturais para evitar falhas de busca visual:

1.  **Resolução de Tela:** O robô foi calibrado para uma tela de **1366x768** pixels. Executar em monitores com resoluções diferentes (como Full HD 1080p) pode exigir uma nova captura das imagens de referência.
2.  **Escala do Windows:** O layout do sistema operacional deve estar configurado com **100% de Escala** (DPI nativo). Valores como 125% ou 150% causam serrilhamento nas bordas dos botões, invalidando o reconhecimento do algoritmo.
3.  **Diretório de Imagens:** Todas as imagens de referência devem ser salvas dentro de uma pasta chamada **`images`** localizada obrigatoriamente na **raiz do projeto** (no mesmo nível da pasta `src`).

### 🗂️ Mapeamento de Imagens Necessárias na pasta `/images`:
*   `lixeira.jpg` (Ícone da lixeira na Área de Trabalho)
*   `fecharLixeira.jpg` (Botão "X" de fechar a janela do Windows Explorer)
*   `openOffice.jpg` (Ícone de inicialização do OpenOffice)
*   `abrirTexto.jpg` (Botão para criar um novo documento de texto)
*   `tamanhoTexto.jpg` (Borda cinza/retângulo da caixa de tamanho de fonte)
*   `digitar.jpg` (Borda ou canto superior esquerdo do papel em branco)

---

## 🚀 Como Executar o Projeto

1.  Abra o projeto na sua IDE de preferência (**Eclipse / Spring Tool Suite**).
2.  Garante que a dependência do `sikulixapi` está configurada corretamente no seu build path ou gerenciador de dependências.
3.  Certifique-se de que todos os elementos gráficos que o robô vai interagir estejam visíveis na sua tela (não minimize o OpenOffice ou esconda o ícone da lixeira atrás de outras janelas).
4.  Execute a classe `App.java`.
5.  **Atenção:** Você terá um delay inicial de **5 segundos** impresso no console. Utilize esse tempo para minimizar a IDE e deixar a sua Área de Trabalho limpa para o robô assumir o controle do ponteiro do mouse.

---

## 📈 Próximos Passos (Evolução da Arquitetura)

Esta PoC validou com sucesso a mecânica de automação de interface. O objetivo final deste ecossistema é migrar esta lógica para uma arquitetura corporativa utilizando:
*   **Spring Boot 3.x** para injeção de dependências e gerenciamento de configurações.
*   **Spring Data JPA** para conexão nativa com banco de dados **MariaDB**.
*   **Spring Batch** para orquestrar o processamento de lotes de dados (*chunks*), permitindo que este motor gráfico leia tarifas bancárias de uma tabela e realize lançamentos em lote de forma automatizada e segura dentro de um ERP comercial.
