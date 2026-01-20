public class Aluno {
    private String nome;
    private String e_mail;
    private int matricula;

    public Aluno(String nome, String e_mail) {
        this.nome = nome;
        this.e_mail = e_mail;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setE_mail(String e_mail) {
        this.e_mail = e_mail;
    }

    public String getE_mail() {
        return e_mail;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public int getMatricula() {
        return matricula;
    }

    @Override
    public String toString() {
        return "Aluno {" +
                "nome='" + nome + '\'' +
                ", email='" + e_mail + '\'' +
                ", matricula=" + matricula +
                '}';
    }
}

