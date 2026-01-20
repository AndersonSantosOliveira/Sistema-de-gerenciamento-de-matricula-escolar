import java.util.ArrayList;
import java.util.List;

public class Diciplina {
    private String codigo;
    private String titulo;
    private int capacidadeMxima;


    List<Aluno> inscritos = new ArrayList<>();

    boolean isLotada() {
        return inscritos.size() >= capacidadeMxima;
    }

    public List<Aluno> getAlunos() {
        return new ArrayList<>(inscritos);
    }

    public Diciplina(String codigo, String titulo, int capacidadeMxima) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.capacidadeMxima = capacidadeMxima;

    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setCapacidadeMxima(int capacidadeMxima) {
        this.capacidadeMxima = capacidadeMxima;
    }

    public int getCapacidadeMxima() {
        return capacidadeMxima;
    }

    public List<Aluno> getInscritosInterno() {
        return inscritos; // Apenas para o Matriculador usar internamente
    }

    @Override
    public String toString() {
        return titulo;
    }

}


