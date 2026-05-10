# Testes de mutação

## Motivação: por que testes mutantes existem?

### Limitações das métricas tradicionais

Métricas como **code coverage** (cobertura de código) medem _quanto_ do código é executado pelos testes, mas **não medem se os testes realmente validam o comportamento correto** do sistema.

- **Cobertura estática vs. qualidade dinâmica:** Code coverage pode indicar que uma linha foi executada, mas não se asserções ou verificações são efetivas.
- **Falso senso de segurança:** Projetos podem afirmar “temos 90% de cobertura!”, mas ainda assim ter testes que não capturam bugs reais.
- Métricas tradicionais são _quantitativas_, não _qualitativas_ — ou seja, contam o que ocorre, não avaliam se os testes realmente detectam defeitos.

### Cobertura alta ≠ Testes eficazes

Alta cobertura **não é sinônimo de testes eficazes**.

- **Linhas executadas não significam propriedades verificadas**: Um teste pode percorrer código completamente sem validar nada além de “não lançar exceções”.
- **Asserções fracas ou ausentes**: Muitos testes apenas executam caminhos sem verificar resultados, deixando lacunas de especificação.
- **Cobertura de ramificações pode ser ilusória**: Mesmo cobrindo todas as branches, ainda é possível não validar _o que devia acontecer_ em cada branch.

### Exemplos de bugs que passam mesmo com 100% de cobertura

Aqui estão padrões comuns de falhas que métricas de cobertura não capturam, mas que testes de mutação conseguem evidenciar:

- **Condições lógicas incorretas**: Um teste pode executar essa linha diversas vezes e ainda assim não verificar casos de fronteira ou lógica invertida.
- **Erros na manipulação de coleções / índices**: Por exemplo, um loop que sempre entra mas nunca falha em cobertura mesmo quando a lógica está errada.
- **Falha na verificação de exceções**: Testes que só verificam que nenhuma exceção foi lançada podem não capturar um tratamento incorreto de erro.
- **Mudanças sutis de comportamento**: Pequenas modificações em condições (ex, >= para >) muitas vezes não afetam a cobertura, mas mudam o significado do código — e testes sem asserções específicas não detectam isso.

---

## Conceitos fundamentais de Testes Mutantes

### O que é um mutante

Um mutante é uma versão modificada do código-fonte original, criada introduzindo uma pequena alteração intencional no programa. Essa alteração é sintática (por exemplo, trocar um operador, inverter uma condição) e visa simular um pequeno defeito no código.
Cada mutante representa uma variação do programa real, com uma única modificação significativa para testar a sensibilidade dos casos de teste.

### O que é mutação no código

Mutação no código é o ato de fazer uma modificação deliberada e controlada no código original — usando regras chamadas operadores de mutação (ex.: `>` → `>=`, troca de operador lógico, remoção de uma linha, etc.).
Essa mutação gera um novo programa (o mutante) que deve ser testado pelo conjunto de testes existente, para verificar se os testes conseguem detectar essa alteração.

### O que significa matar ou sobreviver um mutante

#### Matar um mutante

Significa que pelo menos um teste falha quando o conjunto de testes é executado sobre o mutante. Isso indica que os testes são eficazes em detectar aquela alteração específica no código.

#### Mutante sobrevive

Quando todos os testes passam mesmo com a alteração no código, o mutante “sobreviveu”. Isso revela uma fraqueza no conjunto de testes, pois eles não captaram a mudança introduzida.
Em suma:

- Killed = test suite identificou e rejeitou o erro.
- Survived = test suite não percebeu a alteração.

### Definição de Mutation Score

O Mutation Score (pontuação de mutação) é a métrica que quantifica a eficácia de uma suíte de testes em encontrar falhas artificiais introduzidas pelos mutantes.
A fórmula padrão é:

$$
Mutation Score = \frac{Mutantes Mortos}{(Total de Mutantes – Mutantes Equivalentes)} × 100
$$

- Mutantes mortos: aqueles que causaram falha nos testes.
- Mutantes equivalentes: mutações que não alteram o comportamento observável do programa e, portanto, não podem ser mortos por testes.
Um Mutation Score alto indica que a suíte de testes é boa em detectar mudanças sutis e potenciais bugs; um score baixo aponta lacunas que precisam ser cobertas com mais testes.

---

## Operadores de mutação

Esses operadores representam erros sintáticos e semânticos típicos cometidos por desenvolvedores — por isso são úteis para avaliar a força dos testes. Ferramentas de mutation testing aplicam essas transformações automaticamente para gerar dezenas ou centenas de mutantes para uma base de código.

- **Operadores Aritméticos**: Substituem um operador matemático por outro para simular erros de cálculo ou prioridade.
- **Operadores Relacionais**: Alteram comparações entre valores, simulando erros em condições. Essa mutação testa se os testes entendem corretamente as fronteiras e condições de fluxo.
- **Operadores Lógicos**: Modificam operadores que combinam expressões booleanas. Também pode envolver negações ou substituições entre conectores lógicos.
- **Alteração ou Remoção de Constantes**: Substituem valores literais para simular erros típicos de codificação. Constantes mutadas verificam se os testes validam corretamente resultados esperados.
- **Remoção de Chamadas de Métodos / Declarações**: Elimina ou desabilita partes específicas do código para simular falta de efeito colateral ou lógica esquecida.
  - Por exemplo: Remover uma chamada de método importante ou uma instrução inteira. Esse tipo de mutante testa se os efeitos de um método são exigidos pelos testes.

---

## Processo de Mutation Testing

```mermaid
flowchart TD
    1(Iniciar: Testes unitários executados) --> 2(Gerar Mutantes)
    2 --> 3(Executar testes originais)
    3 --> 4(Executar testes nos mutantes)
    4 --> 5(Comparar resultados)
    5 -->  5.1(Mutante Morto)
    5 -->  5.2(Mutante Sobrevive)
    5.1 --> 6(Analisar mutantes sobreviventes)
    5.2 --> 6
    6 --> 6.1(Mutante equivalente?)
    6.1 -->|Sim| 6.1.1(Marcar e excluir)
    6.1 -->|Não| 6.1.2(Testes fracos/ Lacunas?)
    6.1.2 -->|Sim| 6.2.1(Atualizar/Adicionar testes)
    6.1.2 -->|Não| 7(Reexecutar testes mutantes)
    6.2.1 --> 7
    6.1.1 --> 7
    7 --> 8(Calcular mutation score)
    8 --> 9(Fim)

```

---

## Ferramentas populares

### PIT (Mutation Testing for Java)

Ferramenta amplamente usada para testes de mutação em Java e na plataforma JVM. É considerada um estado da arte em mutation testing para Java.

Principais características:

- Integração com ecossistema Java (Maven, Gradle, JUnit, etc.).
- Gera mutantes modificando bytecode para simular erros reais no código.
- Relatórios combinam cobertura tradicional com cobertura de mutação.
- Focado em desempenho e escalabilidade em projetos Java de médio/grande porte.

### Stryker (Mutation Testing Framework)

Framework de teste de mutação open source com suporte a múltiplas linguagens e ambientes.

Linguagens suportadas:

- JavaScript / TypeScript (StrykerJS) – principal foco inicial.
- C# (.NET) — via Stryker.NET.
- Scala — via Stryker4s no ecossistema JVM.

Principais características:

- Suporta mais de 30 operadores de mutação configuráveis.
- Test runner agnostic: funciona com vários test runners existentes.
- Relatórios detalhados que ajudam a identificar mutantes sobreviventes.
- Projetado para modularidade e velocidade, com execução paralela para melhorar performance.

### Mutmut (Mutation Testing Tool for Python)

Mutmut é uma ferramenta de mutation testing para Python com foco em simplicidade de uso, rapidez e interatividade, ideal para avaliar a qualidade de suas suítes de teste automatizadas em código Python.

Principais características:

- Fácil de iniciar e usar
- Test runner agnóstico
- Execução rápida e paralela
- UI interativo para mutantes
- Filtro por cobertura e configuração
- Configuração via arquivo de projeto
- Mutantes aplicáveis ao disco

---

## Vantagens e desvantagens

### Vantagens

- Mede efetividade real dos testes
- Ajuda a escrever testes melhores
- Detecta testes fracos ou redundantes

### Desvantagens

- Alto custo computacional
- Tempo de execução elevado
- Complexidade na análise dos resultados
- Mutantes equivalentes
