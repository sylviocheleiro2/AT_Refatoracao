# Projeto de Refatoração - AT de Arquitetura Java

Este repositório contém a resolução do Assessment da disciplina de Arquitetura de Software Java, focado em diagnosticar problemas em códigos legados e aplicar técnicas de refatoração para melhorar sua qualidade, manutenibilidade e extensibilidade.

## Visão Geral

O projeto aborda 6 cenários comuns de débito técnico, aplicando princípios de **Clean Code**, **SOLID** e padrões de projeto para criar soluções mais robustas e elegantes. Cada questão está contida em seu próprio pacote (`br.com.infnet.q1` a `br.com.infnet.q6`).

---

### Questão 1: Refatoração Prática de Código Simples

-   **Problema:** Código com nomes obscuros (`X`, `y`, `z`), responsabilidade mista (lógica de negócio misturada com I/O), código morto e lógica duplicada.
-   **Solução Aplicada:**
    1.  **Renomeação Semântica:** A classe `X` foi renomeada para `NumberClassifier`.
    2.  **Princípio da Responsabilidade Única (SRP):** A lógica de classificação foi extraída para o método `classify()`, que retorna um valor, separando-a da impressão no console.
    3.  **Remoção de Código Morto:** Código inútil e condicionais redundantes foram eliminados.
    4.  **Testes Unitários:** Foram criados testes com JUnit para validar a lógica de negócio de forma isolada.
-   **Arquivos:** `src/main/java/br/com/infnet/q1/...`

---

### Questão 2: Identificando Bad Smells

-   **Problema:** Uma classe `Invoice` com múltiplos "bad smells": **Método Longo**, **Código Duplicado**, **Número Mágico** (uso de `int` para tipo), **Classe de Dados** (campos públicos) e um **bug lógico** na validação de e-mail.
-   **Solução Aplicada:**
    1.  **Substituir Número Mágico por Enum:** Foi criado o `enum InvoiceType` para representar os tipos de nota de forma explícita e segura.
    2.  **Encapsulamento:** Os campos foram tornados `private` e um construtor foi adicionado.
    3.  **Extração de Métodos:** A lógica de formatação e validação foi movida para métodos privados, simplificando o método `process()`.
-   **Arquivos:** `src/main/java/br/com/infnet/q2/...`

---

### Questão 3: Refatorando para Legibilidade

-   **Problema:** Um método de cálculo de preço (`calculatePrice`) com lógica condicional aninhada e difícil de ler, usando números mágicos para descontos.
-   **Solução Aplicada:**
    1.  **Clareza e Intenção:** Foi criado o `enum CustomerType` que encapsula o percentual de desconto de cada tipo de cliente.
    2.  **Constantes Nomeadas:** O desconto de feriado foi extraído para uma constante `private static final`.
    3.  **Extração de Métodos:** O cálculo foi dividido em métodos auxiliares com nomes claros (`getCustomerDiscount`, `getHolidayDiscount`, `applyDiscount`), tornando o método principal autoexplicativo.
-   **Arquivos:** `src/main/java/br/com/infnet/q3/...`

---

### Questão 4: Refatorando para Modularidade e Encapsulamento

-   **Problema:** Uma classe `User` com campos públicos e uso de `List` genérica para endereços (**Primitive Obsession**), permitindo que seu estado fosse corrompido por qualquer parte do sistema.
-   **Solução Aplicada:**
    1.  **Criação de Objeto de Valor:** A classe `Address` foi criada para representar um endereço de forma estruturada e imutável.
    2.  **Encapsulamento Total:** Os campos da classe `User` foram tornados `private`.
    3.  **Acesso Controlado:** O método `addAddress()` se tornou a única forma de adicionar um endereço. O método `getAddresses()` retorna uma lista não modificável (`Collections.unmodifiableList`), protegendo o estado interno do objeto.
-   **Arquivos:** `src/main/java/br/com/infnet/q4/...`

---

### Questão 5: Refatorando Condicional Complexa com Polimorfismo

-   **Problema:** Um `NotificationService` com um bloco `if-else` para selecionar o canal de notificação, violando o **Princípio Aberto/Fechado**.
-   **Solução Aplicada:**
    1.  **Padrão Strategy/Polimorfismo:** Foi criada a interface `NotificationChannel` com o método `send()`.
    2.  **Implementações Concretas:** Foram criadas as classes `EmailChannel`, `SmsChannel`, e `PushChannel`, cada uma com sua própria implementação do método `send()`.
    3.  **Serviço Extensível:** O `NotificationService` agora usa um `Map` para encontrar o canal correto e delegar a chamada, eliminando a condicional. Adicionar um novo canal agora significa criar uma nova classe, sem modificar o serviço.
-   **Arquivos:** `src/main/java/br/com/infnet/q5/...`

---

### Questão 6: Substituindo Tipos por Hierarquias

-   **Problema:** Uma classe `Document` que usava um campo `String type` para decidir o comportamento de impressão, resultando em baixa coesão e código frágil.
-   **Solução Aplicada:**
    1.  **Hierarquia de Classes:** Foi criada uma classe `abstract class Document` com um método `abstract void print()`.
    2.  **Subclasses Especialistas:** As classes `PdfDocument`, `HtmlDocument` e `WordDocument` herdam de `Document` e fornecem implementações específicas para o método `print()`.
    3.  **Polimorfismo em Ação:** O código cliente agora opera sobre a abstração `Document`, e a JVM se encarrega de chamar a implementação correta em tempo de execução, resultando em um design coeso, desacoplado e extensível.
-   **Arquivos:** `src/main/java/br/com/infnet/q6/...`
