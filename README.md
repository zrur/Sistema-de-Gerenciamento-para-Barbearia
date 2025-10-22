# 💈 Sistema de Gerenciamento para Barbearia

<div align="center">

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![POO](https://img.shields.io/badge/POO-Orientação%20a%20Objetos-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Concluído-success?style=for-the-badge)

**Sistema de agendamento e controle desenvolvido em Java com foco em Programação Orientada a Objetos**

</div>

---

## 📋 Sobre o Projeto

Sistema desenvolvido para gerenciar agendamentos, clientes e serviços de uma barbearia. O projeto foi criado como prática dos conceitos de **Programação Orientada a Objetos (POO)** aprendidos no curso da Alura, aplicando conhecimentos em um contexto do mundo real.

## ✨ Funcionalidades

- ✅ Cadastro de clientes com nome e telefone
- ✅ Cadastro de serviços com nome e preço
- ✅ Criação de agendamentos vinculando cliente e serviço
- ✅ Controle de status dos agendamentos (Agendado, Concluído, Cancelado)
- ✅ Listagem detalhada de todos os agendamentos
- ✅ Registro de data para cada agendamento

## 🏗️ Arquitetura do Sistema

O projeto utiliza **4 classes principais**:

### 📦 Classes

**`Cliente`**
- Armazena informações do cliente (nome e telefone)
- Método para exibir dados do cliente

**`Servico`**
- Representa os serviços oferecidos pela barbearia
- Atributos: nome do serviço e preço
- Método para exibir detalhes do serviço

**`Agendamento`**
- Classe de composição que relaciona Cliente e Serviço
- Atributos: cliente (objeto), servico (objeto), data e status
- Método para exibir todos os detalhes do agendamento

**`Main`**
- Classe principal que gerencia o sistema
- Utiliza ArrayLists para armazenar múltiplos clientes, serviços e agendamentos
- Demonstra o funcionamento do sistema com dados de exemplo

## 🎯 Conceitos de POO Aplicados

- **Encapsulamento**: Atributos e métodos organizados dentro de classes
- **Composição**: Classe `Agendamento` utiliza objetos das classes `Cliente` e `Servico`
- **Abstração**: Modelagem de entidades do mundo real (Cliente, Serviço, Agendamento)
- **Coleções**: Uso de `ArrayList` para gerenciar múltiplos objetos

## 💻 Tecnologias Utilizadas

- **Linguagem**: Java
- **Paradigma**: Programação Orientada a Objetos
- **Estruturas de Dados**: ArrayList

## 🚀 Como Executar

### Pré-requisitos
- JDK 8 ou superior instalado
- IDE Java (IntelliJ IDEA, Eclipse, VS Code) ou terminal

### Passos

1. Clone o repositório:
```bash
git clone https://github.com/seu-usuario/sistema-barbearia.git
```

2. Navegue até o diretório do projeto:
```bash
cd sistema-barbearia
```

3. Compile os arquivos:
```bash
javac *.java
```

4. Execute o programa:
```bash
java Main
```

## 📊 Exemplo de Saída

```
=== AGENDAMENTOS DA BARBEARIA ===

--- Detalhes do Agendamento ---
Cliente: João Silva | Telefone: 11-91234-5678
Serviço: Corte | Preço: R$ 30.00
Data: 21/10/2025
Status: Agendado

--- Detalhes do Agendamento ---
Cliente: Maria Santos | Telefone: 11-98765-4321
Serviço: Barba | Preço: R$ 20.00
Data: 22/10/2025
Status: Concluído
```

## 🔄 Possíveis Melhorias Futuras

- [ ] Implementar menu interativo para o usuário
- [ ] Adicionar funcionalidade de busca por cliente ou data
- [ ] Permitir cancelamento e edição de agendamentos
- [ ] Implementar relatórios de faturamento
- [ ] Adicionar validações de entrada (telefone, data, etc.)
- [ ] Persistência de dados (salvar em arquivo ou banco de dados)
- [ ] Calcular horários disponíveis automaticamente
- [ ] Sistema de notificações para clientes

## 📚 Aprendizados

Este projeto me permitiu consolidar conhecimentos em:
- Criação e manipulação de classes em Java
- Relacionamento entre objetos (composição)
- Uso de construtores e métodos
- Trabalho com coleções (ArrayList)
- Organização e estruturação de código

## 👨‍💻 Autor

Desenvolvido como parte dos estudos em *Java* e práticas do curso de Java da Alura.

**GitHub**: [@zrur](https://github.com/zrur)  
**LinkedIn**: [Seu LinkedIn](https://www.linkedin.com/in/arthur-ramos-dos-santos-689a30230/)

## 📄 Licença

Este projeto está sob a licença MIT. Sinta-se livre para usar, modificar e distribuir.

---

<div align="center">


⭐ Se este projeto te ajudou de alguma forma, considere dar uma estrela!

</div>
