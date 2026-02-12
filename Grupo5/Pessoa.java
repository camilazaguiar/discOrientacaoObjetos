import java.time.LocalDate;
import java.time.Period;

public abstract class Pessoa {
    private final String nome;
    private final String cpf;
    private final String telefone;
    private final LocalDate dataNascimento;

    public Pessoa(String nome, String cpf, String telefone, LocalDate dataNascimento) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.dataNascimento = dataNascimento;
    }

    public void imprimeInformacoes() {
        System.out.println("============ Pessoa ============");
        System.out.println("Nome: " + this.getNome());
        System.out.println("CPF: " + this.getCpf());
        System.out.println("==================================\n");
    }

    public int getIdade(){
        return calculaIdade();
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public int calculaIdade() {
        if (this.dataNascimento != null) {
            // Pega a data de hoje
            LocalDate hoje = LocalDate.now();
            
            // Calcula o período (tempo) entre o nascimento e hoje
            Period periodo = Period.between(this.dataNascimento, hoje);
            
            // Retorna apenas os anos
            return periodo.getYears();
        }
        return 0;
    }
    
}
