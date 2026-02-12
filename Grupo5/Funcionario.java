import java.time.LocalDate;

public class Funcionario extends Pessoa{
    private Double salario;
    private String expediente;

    public Double getSalario() {
        return salario;
    }

    public final void setSalario(Double salario) {
        this.salario = salario;
    }

    public String getExpediente() {
        return expediente;
    }

    public final void setExpediente(String expediente) {
        this.expediente = expediente;
    }

    public Funcionario(String nome, String cpf, String telefone, LocalDate dataNascimento, Double salario, String expediente){
        super(nome, cpf, telefone, dataNascimento);
        setSalario(salario);
        setExpediente(expediente);
    }
}
