# 🎮 Prototype - Padrão de Projeto

Um exemplo prático e educativo do padrão de design **Prototype** implementado em Java puro.

## 📚 O que é Prototype?

O padrão **Prototype** é um padrão de design criacional que permite criar objetos baseado em um protótipo (molde) através de clonagem. Em vez de criar novos objetos do zero, você cria uma cópia de um objeto já existente e personaliza-a conforme necessário.

Em outras palavras, você cria um "modelo" (protótipo) e depois clona esse modelo para criar múltiplas instâncias, cada uma podendo ter suas próprias características.

### 🎯 Problema que Resolve

Imagine que você está criando um jogo e precisa de centenas de inimigos similares. Sem o padrão Prototype, você teria:

```java
// ❌ Sem o padrão - Criar cada inimigo do zero
for (int i = 0; i < 1000; i++) {
    Enemy goblin = new Enemy("Goblin", 30, 0, 8, 2, "Adaga", "Goblin", 25);
    // Executar construtor 1000 vezes - LENTO!
}
```

**Com Prototype, você clona rapidamente:**

```java
// ✅ Com o padrão - Clonar é muito mais rápido!
Enemy prototype = new Enemy("Goblin", 30, 0, 8, 2, "Adaga", "Goblin", 25);
for (int i = 0; i < 1000; i++) {
    Enemy goblin = (Enemy) prototype.clone();  // Rápido!
}
```

---

## 🎯 Estrutura do Padrão

```
┌──────────────────────────────────┐
│    Character (Protótipo)         │
│  - implements Cloneable          │
│  - clone(): Object               │
└──────────────┬───────────────────┘
               │
        ┌──────┴──────┐
        │             │
┌───────▼─────┐  ┌────▼──────────┐
│   Enemy     │  │    Player     │
│  (Inimigo)  │  │  (Jogador)    │
└─────────────┘  └───────────────┘
        ↓              ↓
   clone()        clone()
        ↓              ↓
   Cópia 1        Cópia 1
   Cópia 2        Cópia 2
   Cópia 3        Cópia 3
```

### 🔧 Componentes Principais

1. **Character**: Classe abstrata que implementa `Cloneable`
2. **Enemy**: Classe concreta de inimigo que pode ser clonada
3. **Player**: Classe concreta de jogador que pode ser clonada
4. **clone()**: Método que cria uma cópia independente do objeto
5. **Protótipos**: Instâncias usadas como moldes para clonar

---

## 💡 Quando Usar?

Use o padrão Prototype quando:

✅ Você precisa criar muitos objetos similares rapidamente  
✅ A criação do objeto é custosa computacionalmente  
✅ Quer evitar executar construtores complexos múltiplas vezes  
✅ Precisa de um pool de objetos pré-configurados  
✅ Quer criar variações de um objeto base (protótipo)  

**Exemplos reais:**
- 🎮 Criação de inimigos em jogos (prototype de cada tipo)
- 🌍 Geração procedural de mapa (terrenos, objetos)
- 👥 Clonagem de usuários/perfis de teste
- 🎨 Duplicação de elementos gráficos
- 🔧 Pool de conexões de banco de dados

---

## 🚀 Como Executar

### Requisitos
- Java 8 ou superior
- IDE (IntelliJ IDEA, Eclipse, Visual Studio Code com extensões Java)

### Passos

1. **Clone ou baixe o projeto**
```bash
git clone <seu-repositorio>
cd untitled
```

2. **Compile os arquivos Java**
```bash
javac src/*.java
```

3. **Execute a classe Main**
```bash
java -cp src Main
```

## 📤 Resultado Esperado

```
=== PADRÃO PROTOTYPE ===

--- Criando Protótipo de Inimigo ---
Protótipo: Enemy - Player {HP=30, Mana=0, STR=8, DEF=2, Weapon='Adaga'}, Type='Goblin', XP=25

--- Clonando Protótipo para Criar Inimigos Únicos ---
Inimigo 1: Enemy - Player {HP=30, Mana=0, STR=12, DEF=2, Weapon='Machado'}, Type='Goblin', XP=25
Inimigo 2: Enemy - Player {HP=30, Mana=50, STR=5, DEF=2, Weapon='Cajado'}, Type='Goblin', XP=25
Inimigo 3: Enemy - Player {HP=80, Mana=0, STR=15, DEF=8, Weapon='Grande Espada'}, Type='Goblin', XP=25

--- Criando Protótipo de Jogador ---
Template: Player - Player {HP=100, Mana=50, STR=15, DEF=10, Weapon='Espada de Ferro'}, Level=1, XP=0

--- Clonando Protótipo para Criar Jogadores ---
Jogador 1: Player - Player {HP=100, Mana=50, STR=15, DEF=10, Weapon='Excalibur'}, Level=1, XP=0
Jogador 2: Player - Player {HP=100, Mana=200, STR=10, DEF=10, Weapon='Cajado Mágico'}, Level=1, XP=0

--- Simulação de Combate com Clones ---
Jogador: Player - Player {HP=100, Mana=50, STR=15, DEF=10, Weapon='Espada de Ferro'}, Level=1, XP=0
Inimigo: Enemy - Player {HP=30, Mana=0, STR=8, DEF=2, Weapon='Adaga'}, Type='Goblin', XP=25

Combate:
Aventureiro recebeu 6 de dano. HP: 94
Inimigo Aleatório recebeu 13 de dano. HP: 17
Aventureiro subiu para o nível 2!

Jogador após combate: Player - Player {HP=94, Mana=70, STR=20, DEF=13, Weapon='Espada de Ferro'}, Level=2, XP=0
Inimigo após combate: Enemy - Player {HP=17, Mana=0, STR=8, DEF=2, Weapon='Adaga'}, Type='Goblin', XP=25

--- Vantagens do Padrão Prototype ---
✓ Rápido criar novos objetos (por clonagem)
✓ Evita criar do zero cada vez
✓ Perfeito para geradores de conteúdo (inimigos, itens)
✓ Reduz overhead de inicialização
✓ Fácil criar variações de um protótipo
```

---

## 📁 Estrutura do Projeto

```
src/
├── Main.java                    # Demonstração do padrão
├── Character.java              # Classe abstrata base (Cloneable)
├── Enemy.java                  # Classe de inimigo
└── Player.java                 # Classe de jogador
```

---

## 🎓 Exemplo Prático no Código

```java
// 1. Criar um protótipo
Enemy goblinPrototype = new Enemy("Goblin", 30, 0, 8, 2, "Adaga", "Goblin", 25);

// 2. Clonar para criar cópias independentes
Enemy goblin1 = (Enemy) goblinPrototype.clone();
Enemy goblin2 = (Enemy) goblinPrototype.clone();
Enemy goblin3 = (Enemy) goblinPrototype.clone();

// 3. Customizar cada cópia
goblin1.setName("Goblin Guerreiro");
goblin1.setStrength(12);
goblin1.setWeapon("Machado");

goblin2.setName("Goblin Mago");
goblin2.setMana(50);
goblin2.setStrength(5);

goblin3.setName("Goblin Chefe");
goblin3.setHealth(80);
goblin3.setDefense(8);

// 4. Cada um é um objeto independente!
```

**Resultado:**
- `goblin1`: Guerreiro forte com machado
- `goblin2`: Mago com mana
- `goblin3`: Chefe resistente
- `goblinPrototype`: Permanece intacto!

---

## ✨ Benefícios do Padrão

| Benefício | Descrição |
|-----------|-----------|
| ⚡ **Performance** | Clone é muito mais rápido que new/construtor |
| 🎯 **Reutilização** | Reutiliza protótipos pré-configurados |
| 🔄 **Variações** | Crie variações rapidamente do protótipo |
| 🛡️ **Segurança** | Protótipo permanece intacto |
| 🧬 **Geração** | Perfeito para geradores procedurais |
| 💾 **Memória** | Mais eficiente em uso de memória |

---

## 🔄 Fluxo de Execução

```
Main.java
  │
  ├─→ new Enemy("Goblin", 30, ...)
  │     └─→ Cria protótipo original
  │
  ├─→ (Enemy) prototype.clone()
  │     └─→ Implementa Cloneable
  │           └─→ super.clone() cria uma CÓPIA bit-a-bit
  │                 └─→ Novo objeto independente
  │
  ├─→ goblin1.setName("Goblin Guerreiro")
  │     └─→ Modificação APENAS em goblin1
  │
  ├─→ goblin2.setName("Goblin Mago")
  │     └─→ Modificação APENAS em goblin2
  │
  └─→ Protótipo permanece: "Goblin" ✓
        Cada clone é independente ✓
```

---

## 🎁 Comparação: Antes e Depois

### ❌ Antes - Sem Prototype

```java
// LENTO: Construtor executado 1000 vezes
for (int i = 0; i < 1000; i++) {
    Enemy goblin = new Enemy("Goblin", 30, 0, 8, 2, "Adaga", "Goblin", 25);
    // Executa lógica de inicialização 1000 vezes!
}
```

### ✅ Depois - Com Prototype

```java
// RÁPIDO: Clone executado 1000 vezes
Enemy prototype = new Enemy("Goblin", 30, 0, 8, 2, "Adaga", "Goblin", 25);
for (int i = 0; i < 1000; i++) {
    Enemy goblin = (Enemy) prototype.clone();
    // Clone é muito mais rápido!
}
```

**Performance:** Clone pode ser **10x+ mais rápido** que construtor!

---

## 📊 Comparação com Outros Padrões

| Padrão | Uso | Diferença |
|--------|-----|-----------|
| **Prototype** | Clona objetos existentes | Cria CÓPIAS de objetos |
| **Builder** | Construção passo a passo | Constrói UM objeto novo |
| **Factory Method** | Criação de um tipo | Cria novos objetos |
| **Abstract Factory** | Famílias de objetos | Cria FAMÍLIAS de produtos |

---

## 👨‍💻 Tecnologias Utilizadas

- **Linguagem**: Java 8+
- **Paradigma**: Programação Orientada a Objetos
- **Padrão**: Prototype (Creational Pattern)
- **Interface**: Cloneable (para implementar clone)

---

## 📧 Feedback

Se este projeto foi útil para você, considere:
- ⭐ Dar uma estrela no GitHub
- 📢 Compartilhar no LinkedIn
- 💬 Deixar feedback e sugestões
- 🔄 Contribuir com melhorias

---

## 📄 Licença

Este projeto é de código aberto e está disponível para fins educacionais.

---

**Feito com ❤️ para aprender e ensinar Design Patterns**
