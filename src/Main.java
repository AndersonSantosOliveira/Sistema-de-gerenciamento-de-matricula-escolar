public class Main {
    public static void main(String[] args) {
        Matriculador M = new Matriculador();

        //Criar disciplinas...
        Diciplina d1 = new Diciplina("mat01", "Matematica", 3);
        Diciplina d2 = new Diciplina("bio01", "Biologia", 3);
        Diciplina d3 = new Diciplina("qui01", "quimica", 3);

        //Cadastrar disciplinas
        System.out.println("CADASTRANDO DISCIPLINAS");
        M.cadastrarDisciplina(d1);
        M.cadastrarDisciplina(d2);
        M.cadastrarDisciplina(d3);

        //Criar alunos...
        Aluno A1 = new Aluno("Anderson Santos Oliveira", "Andersonsantos@gmail.com");
        Aluno A2 = new Aluno("Maria Clara Correia Alves", "Mariaclara02@gmail.com");
        Aluno A3 = new Aluno("Pedro Henrique Marques Costa", "Henrique4444@gmail.com");
        Aluno A4 = new Aluno("Sthepanny Sophia Dutra Silva", "Sthpepanny01@gmail.com");
        Aluno A5 = new Aluno("Kevin Debruiny Neves Oliveira", "Debruiny995@gamil.com");

        //Cadastrar aluno...
        System.out.println("\nCADASTRO DE ALUNOS");
        M.cadastrarAluno(A1);
        M.cadastrarAluno(A2);
        M.cadastrarAluno(A3);
        M.cadastrarAluno(A4);
        M.cadastrarAluno(A5);

        //Testar matricúla...
        System.out.println("\nTESTANDO MATRICULA");
        M.matricular(1, "mat01");
        M.matricular(2, "bio01");
        M.matricular(3, "qui01");
        M.matricular(4, "qui01");
        M.matricular(5, "mat01");


        //Listar inscritos em matematica...
        System.out.println("\nLISTA DE INSCRITOS EM MATEMÁTICA");
        for (Aluno a : M.listarInscritos("mat01")) {
            System.out.println(a);
        }

        //Listar inscritos em biologia...
        System.out.println("\nLISTA DE INSCRITOS EM BIOLOGIA");
        for (Aluno b : M.listarInscritos("bio01")) {
            System.out.println(b);
        }

        //Lista inscritos em quimica...
        System.out.println("\n-LISTA DE INSCRITOS EM QUIMICA");
        for (Aluno c : M.listarInscritos("qui01")) {
            System.out.println(c);
        }

        //Buscar aluno...
        System.out.println("\nBUSCAR ALUNO");
        Aluno encontrado = M.buscarAluno(2);
        if (encontrado != null) {
            System.out.println("Aluno encontrado " + encontrado);
        } else {
            System.out.println("Aluno não encontrado");
        }

        //pra essa condição ser quebrada e nescessario matricúla mais um aluno em matematica;
        //no menu "testar matricula"...
        System.out.println("\nTESTE DE CAPACIDADE ESTOURADA");
        M.matricular(4, "mat01");

    }
}