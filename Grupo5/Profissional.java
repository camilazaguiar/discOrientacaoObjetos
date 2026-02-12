import java.time.LocalDate;

public final class Profissional extends Funcionario{
    private String especialidade;

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public Profissional(String nome, String cpf, String telefone, LocalDate dataNascimento, Double salario,
            String expediente, String especialidade) {
        super(nome, cpf, telefone, dataNascimento, salario, expediente);
        setEspecialidade(especialidade);
    }
}
