# Sistema de Diário Pessoal

## 🎯 Objetivo
Sistema de diário pessoal para criar entradas com título, conteúdo e tags(palavas-chave), permitindo buscar entradas por título ou tag.  
O projeto aplica os padrões de projeto: **Factory, Singleton, Observer e Strategy**.

---

## 🛠️ Requisitos
- Java 17 ou superior
- IDE: IntelliJ IDEA (ou outra de sua preferência)

---

## 🏗️ Estrutura do Projeto
src/
└── diario/
├── app/ -> Classe Main
├── factory/ -> Factory Method
├── model/ -> Modelo EntradaDiario
├── observer/ -> Observer e Subject
├── repository/ -> Singleton RepositorioDiario
└── strategy/ -> Strategy de busca

---

## 🚀 Como executar
1. Abra o projeto no IntelliJ IDEA.
2. Certifique-se de que o JDK está configurado.
3. Navegue até a classe `diario.app.Main`.
4. Clique em **Run**.
5. Use o menu do console para:
   - Criar novas entradas
   - Listar entradas
   - Buscar entradas por título ou tag
   - Sair do sistema

---

## 📝 Comentários sobre os padrões

- **Factory Method:** usado em `EntradaFactory` para criar entradas de diário.
- **Singleton:** usado em `RepositorioDiario` para garantir instância única do repositório.
- **Observer:** `RepositorioDiario` notifica `LogObserver` quando novas entradas são adicionadas.
- **Strategy:** diferentes estratégias de busca (`BuscaPorTitulo`, `BuscaPorTag`) implementam a interface `BuscaStrategy`.

---

## 📌 Observações
- As tags ajudam a organizar entradas e permitem buscas rápidas.
- As buscas são case-insensitive.
- O sistema atualmente salva entradas em memória; para persistência, pode-se integrar um banco de dados.
