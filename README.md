# Sistema-de-gerenciamento-de-matricula-escolar

---

## 📌 Classe `Aluno`

Representa um aluno do sistema.

**Atributos:**
- `nome`
- `e_mail`
- `matricula`

**Responsabilidades:**
- Armazenar dados do aluno
- Possuir getters e setters
- Exibir informações do aluno via `toString()`

---

## 📌 Classe `Diciplina`

Representa uma disciplina disponível para matrícula.

**Atributos:**
- `codigo`
- `titulo`
- `capacidadeMxima`
- Lista interna de alunos inscritos

**Responsabilidades:**
- Controlar o limite de vagas
- Verificar se a disciplina está lotada
- Retornar uma **cópia defensiva** da lista de alunos
- Proteger a lista interna contra alterações externas

---

## 📌 Classe `Matriculador`

Classe responsável pelas regras de negócio do sistema.

**Funcionalidades:**
- Cadastrar disciplinas
- Impedir códigos de disciplina duplicados
- Cadastrar alunos
- Gerar matrícula automaticamente
- Matricular alunos em disciplinas
- Validar:
    - Existência do aluno
    - Existência da disciplina
    - Matrícula duplicada
    - Capacidade máxima
- Listar alunos inscritos
- Buscar aluno por matrícula

---

## 📌 Classe `Main`

Classe responsável por **executar e testar o sistema** via console.

**Fluxo executado no `main`:**
- Criação de disciplinas
- Cadastro de disciplinas
- Criação de alunos
- Cadastro de alunos
- Testes de matrícula
- Listagem de alunos por disciplina
- Busca de aluno por matrícula
- Teste de disciplina com capacidade excedida

---

## 🔐 Regras de Negócio Implementadas

- Não permite disciplina nula
- Não permite código de disciplina duplicado
- Não permite aluno nulo
- Matrícula gerada automaticamente
- Não permite matrícula em disciplina inexistente
- Não permite matrícula de aluno inexistente
- Não permite matrícula duplicada
- Não permite matrícula em disciplina lotada
- Lista interna protegida por cópia defensiva

---

## ▶️ Como Executar o Projeto

1. Clone o repositório:
   ```bash
git@github.com:AndersonSantosOliveira/Sistema-de-gerenciamento-de-matricula-escolar.git

