import java.util.ArrayList;
import java.util.List;

public class Matriculador {

    List<Diciplina> diciplinas = new ArrayList<>();
    List<Aluno> alunos = new ArrayList<>();

    // CADASTRAR DISCIPLINA
    void cadastrarDisciplina(Diciplina d) {
        if (d == null) {
            System.out.println("Erro! Disciplina nula");
            return;
        }

        for (Diciplina existente : diciplinas) {
            if (existente.getCodigo().equals(d.getCodigo())) {
                System.out.println("Erro! Código duplicado: " + d.getCodigo());
                return;
            }
        }

        diciplinas.add(d);
        System.out.println("Disciplina cadastrada com sucesso!");
        System.out.println(d);
    }

    // CADASTRAR ALUNO
    void cadastrarAluno(Aluno a) {
        if (a == null) {
            System.out.println("Erro! Aluno nulo");
            return;
        }

        a.setMatricula(alunos.size() + 1);
        alunos.add(a);

        System.out.println("Aluno cadastrado com sucesso!");
        System.out.println(a.getNome());
    }

    // MATRICULAR
    boolean matricular(int matricula, String codigoDisciplina) {

        // Buscar aluno
        Aluno aluno = buscarAluno(matricula);
        if (aluno == null) {
            System.out.println("Aluno não encontrado!");
            return false;
        }

        // Buscar disciplina
        Diciplina d = null;
        for (Diciplina disc : diciplinas) {
            if (disc.getCodigo().equals(codigoDisciplina)) {
                d = disc;
                break;
            }
        }

        if (d == null) {
            System.out.println("Disciplina não encontrada!");
            return false;
        }

        // Verificar se já está inscrito
        for (Aluno inscrito : d.getInscritosInterno()) {
            if (inscrito.getMatricula() == matricula) {
                System.out.println("O aluno já está matriculado nessa disciplina!");
                return false;
            }
        }

        // Verificar vagas
        if (d.isLotada()) {
            System.out.println("A disciplina está lotada!");
            return false;
        }

        // Matricular
        d.getInscritosInterno().add(aluno);
        System.out.println("Aluno matriculado com sucesso!");
        System.out.println(d.getTitulo());
        return true;
    }

    // LISTAR INSCRITOS (CÓPIA DEFENSIVA)
    List<Aluno> listarInscritos(String codigoDisciplina) {
        for (Diciplina d : diciplinas) {
            if (d.getCodigo().equals(codigoDisciplina)) {
                return d.getAlunos(); // já retorna cópia
            }
        }
        return List.of();
    }

    // BUSCAR ALUNO
    Aluno buscarAluno(int matricula) {
        for (Aluno a : alunos) {
            if (a.getMatricula() == matricula) {
                return a;
            }
        }
        return null;
    }
}
