# Composite Pattern - Sistema de Arquivos

## 📋 Descrição do Projeto

Este projeto demonstra a implementação do padrão de projeto **Composite**, um dos principais padrões estruturais (Structural Design Patterns) da programação orientada a objetos. O exemplo utilizado é um **sistema hierárquico de arquivos e pastas**, permitindo gerenciar estruturas complexas de forma simples e elegante.

## 🎯 O que é o Padrão Composite?

O padrão Composite é utilizado para:
- Compor objetos em estruturas de árvore para representar hierarquias parte-todo
- Permitir que os clientes tratem objetos individuais e composições de objetos uniformemente
- Criar estruturas recursivas e compostas de forma transparente

### Conceitos Principais:

1. **Component (Interface)**: Define a interface comum para objetos simples e compostos
2. **Leaf (Folha)**: Representa objetos terminais (arquivo no exemplo)
3. **Composite (Composto)**: Representa objetos que podem conter outros objetos (diretório no exemplo)

## 📁 Estrutura do Projeto

```
untitled/
├── src/
│   ├── FileSystemComponent.java    # Interface Component
│   ├── File.java                   # Classe Leaf
│   ├── Directory.java              # Classe Composite
│   └── Main.java                   # Classe de demonstração
├── README.md                       # Este arquivo
└── LinkedInPost.txt               # Post pronto para LinkedIn
```

## 🔧 Classes do Projeto

### FileSystemComponent.java
Interface que define o contrato para todos os componentes do sistema de arquivos.

**Métodos:**
- `void display()`: Exibe o componente
- `long getSize()`: Retorna o tamanho em KB

### File.java
Implementa um arquivo individual (Leaf do padrão).

**Características:**
- Armazena nome e tamanho
- Implementa a interface FileSystemComponent
- Retorna seu próprio tamanho

### Directory.java
Implementa um diretório (Composite do padrão).

**Características:**
- Pode conter múltiplos componentes (File ou Directory)
- Implementa a interface FileSystemComponent
- Calcula tamanho recursivamente
- Métodos: `add()` e `remove()` para gerenciar conteúdo

### Main.java
Classe de demonstração que mostra:
1. Criação de estrutura hierárquica
2. Exibição da estrutura completa
3. Cálculo de tamanhos recursivos
4. Tratamento uniforme de diferentes tipos de objetos

## 💡 Como o Padrão Funciona

### Exemplo Prático Usado:

```
Documentos (Directory)
├── readme.txt (File)
├── config.ini (File)
├── Projetos (Directory)
│   ├── projeto1.java (File)
│   ├── projeto2.java (File)
│   ├── projeto3.java (File)
│   └── Arquivos (Directory)
│       ├── dados.csv (File)
│       └── log.txt (File)
└── Imagens (Directory)
    ├── foto1.jpg (File)
    ├── foto2.png (File)
    └── Backup (Directory)
        ├── backup_foto1.jpg (File)
        └── backup_foto2.jpg (File)
```

### Vantagens do Padrão:

✅ **Simplicidade**: Estruturas complexas podem ser criadas recursivamente
✅ **Flexibilidade**: Fácil adicionar novos tipos de componentes
✅ **Transparência**: Cliente trata File e Directory da mesma forma
✅ **Manutenibilidade**: Código limpo e bem organizado
✅ **Escalabilidade**: Funciona com estruturas de qualquer profundidade

## 🚀 Como Usar

### Compilar o Projeto:
```bash
cd src
javac *.java
```

### Executar:
```bash
java Main
```

### Saída Esperada:
```
=== COMPOSITE PATTERN - SISTEMA DE ARQUIVOS ===

ESTRUTURA COMPLETA:
📁 Pasta: Documentos
├── Arquivo: readme.txt (10 KB)
├── Arquivo: config.ini (5 KB)
📁 Pasta: Projetos
├── Arquivo: projeto1.java (50 KB)
...
```

## 📚 Aplicações Práticas do Composite

1. **Sistemas de Arquivos**: Como demonstrado neste projeto
2. **Menu de Aplicações**: Itens simples e submenus
3. **Organizações**: Departamentos e subdepartamentos
4. **Gráficos Vetoriais**: Formas simples e grupos de formas
5. **XML/DOM**: Elementos e elementos compostos
6. **Estruturas de Projeto**: Arquivos e diretórios
7. **Sistemas de Permissões**: Hierarquias de acesso

## 📖 Características Demonstradas

### 1. Estrutura Hierárquica
O projeto cria uma árvore de componentes em múltiplos níveis.

### 2. Interface Uniforme
Tanto `File` quanto `Directory` implementam `FileSystemComponent`, permitindo tratamento uniforme.

### 3. Operações Recursivas
O método `getSize()` da `Directory` calcula o tamanho total incluindo conteúdo aninhado.

### 4. Composição Transparente
Diretórios podem conter arquivos ou outros diretórios sem diferença de implementação.

## 🔍 Trechos de Código Importantes

### Criar um Diretório e Adicionar Componentes:
```java
Directory projetos = new Directory("Projetos");
projetos.add(new File("projeto1.java", 50));
projetos.add(new File("projeto2.java", 75));

Directory arquivos = new Directory("Arquivos");
arquivos.add(new File("dados.csv", 200));
projetos.add(arquivos);  // Adicionar Composite dentro de Composite
```

### Tratar Uniformemente:
```java
FileSystemComponent arquivo = new File("documento.pdf", 150);
FileSystemComponent pasta = new Directory("Temporário");

arquivo.display();  // Funciona para File
pasta.display();    // Funciona para Directory

System.out.println(arquivo.getSize());  // Ambos retornam tamanho
System.out.println(pasta.getSize());
```

## 🎓 Conceitos OOP Demonstrados

- ✅ Interfaces (Polimorfismo)
- ✅ Herança e Implementação
- ✅ Composição
- ✅ Encapsulamento
- ✅ Recursão
- ✅ ArrayList para armazenar compostos

## 📝 Requisitos

- Java 8 ou superior
- IDE ou editor de texto (IntelliJ IDEA, Eclipse, VSCode, etc.)
- Terminal/Console para executar

## 🎯 Objetivo de Aprendizado

Este projeto é ideal para:
- Entender o padrão Composite na prática
- Aprender como implementar padrões de design em Java
- Compreender estruturas hierárquicas
- Praticar polimorfismo e interfaces

## 💻 Tecnologias

- **Linguagem**: Java 8+
- **Paradigma**: Programação Orientada a Objetos
- **Padrão**: Composite (Structural Design Pattern)

## 📌 Notas Importantes

- Projeto sem dependências externas
- Código 100% Java puro
- Facilmente extensível para novos tipos de componentes
- Ideal para fins educacionais