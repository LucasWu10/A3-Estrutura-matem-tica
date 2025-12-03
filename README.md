# 📘 VennSolver – Diagrama de Venn 

Este projeto implementa um **solucionador de operações com conjuntos**, incluindo **união, interseção, diferença** e verificação de elementos pertencentes **exatamente a um único conjunto**, tudo baseado em um **Diagrama de Venn com 4 conjuntos** (A, B, C e D).

O programa é totalmente interativo: ele lê os elementos digitados pelo usuário e realiza automaticamente todos os cálculos entre os conjuntos.

---

## 📌 Funcionalidades

O programa realiza:

### ✔️ Entrada de dados
- Leitura dos conjuntos A, B, C e D.
- Elementos digitados separados por espaço.
- Aceita conjuntos vazios.

### ✔️ Operações implementadas
- União: `A ∪ B ∪ C ∪ D`
- Interseções de pares:
  - `A ∩ B`, `A ∩ C`, `A ∩ D`
  - `B ∩ C`, `B ∩ D`, `C ∩ D`
- Interseções múltiplas:
  - `A ∩ B ∩ C`
  - `A ∩ B ∩ C ∩ D`
- Diferença de conjuntos:
  - `A - (B ∪ C ∪ D)`
- Elementos presentes **exatamente em um** dos conjuntos.

### ✔️ Estrutura organizada em funções:
- `readSet()` → lê um conjunto digitado
- `union()` → calcula união de vários conjuntos
- `intersection()` → interseção múltipla
- `difference()` → diferença entre conjuntos
- `exactlyOne()` → elementos que aparecem em apenas um conjunto

---

## 🖥️ Como executar

### **1. Clone o repositório**
```bash
git clone https://github.com/seu-usuario/VennSolver.git
cd VennSolver
```

### **2. Compile o programa**
```bash
javac VennSolver.java
```

### **3. Execute**
```bash
java VennSolver
```

---

## ⌨️ Exemplo de uso

**Entrada:**
```
Digite os elementos do conjunto A:
1 2 3 4
Digite os elementos do conjunto B:
3 4 5
Digite os elementos do conjunto C:
2 6
Digite os elementos do conjunto D:
1 7 8
```

**Saída (resumida):**
```
A = [1, 2, 3, 4]
B = [3, 4, 5]
C = [2, 6]
D = [1, 7, 8]

União A ∪ B ∪ C ∪ D = [1, 2, 3, 4, 5, 6, 7, 8]
A ∩ B = [3, 4]
A ∩ C = [2]
A ∩ D = [1]
B ∩ C = []
...
Elementos em exatamente UM conjunto = [5, 6, 7, 8]
```

---

## 📂 Estrutura do código

- **`readSet()`**  
  Lê os elementos de um conjunto a partir do teclado.

- **`union()`**  
  Recebe múltiplos conjuntos e retorna a união de todos.

- **`intersection()`**  
  Retorna a interseção entre 2 ou mais conjuntos.

- **`difference()`**  
  Executa `A - B`, removendo de A os elementos dos outros conjuntos informados.

- **`exactlyOne()`**  
  Retorna os elementos que pertencem a somente um dos 4 conjuntos.

- **`main()`**  
  Controla o fluxo principal do programa.

---

## 🚀 Objetivo do projeto

Este código foi desenvolvido para:

- Estudos de **Teoria dos Conjuntos**
- Demonstração prática de operações de conjuntos em Java
- Uso em projetos de **matemática discreta, lógica e diagramas de Venn**
- Exercícios acadêmicos e apresentação de trabalhos

---

## 🧑‍💻 Tecnologias utilizadas

- **Java 8+**
- `TreeSet` para manter elementos ordenados
- `Scanner` para leitura dos conjuntos
- Métodos genéricos com *varargs*

---
