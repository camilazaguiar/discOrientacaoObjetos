import java.time.LocalDate;
import java.time.Period;

public abstract class Animal {
    private final String nome;
    private final String sexo;
    private final String raca;
    private final LocalDate nascimento;
    private Double peso;
    private boolean adotado;

    public Animal(String nome, Double peso, String sexo, String raca, LocalDate nascimento, boolean adotado) {
        this.nome = nome;
        this.peso = peso;
        this.sexo = sexo;
        this.raca = raca;
        this.nascimento = nascimento;
        this.adotado = adotado;
    }

    private Integer calculaIdade() {
        if (nascimento == null)
            return 0;
        return Period.between(nascimento, LocalDate.now()).getYears();
    }

    public abstract void imprimeInformacoes();

    public final void imprimeInformacoesBasicas() {
        System.out.println("Nome: " + this.getNome());
        System.out.println("Raça: " + this.getRaca());
        System.out.println("Idade: " + this.getIdade() + " anos");
        System.out.println("Peso: " + this.getPeso() + " kg");
        System.out.println("Adotado: " + (this.isAdotado() ? "Sim" : "Não"));
    }

    public final String getNome() {
        return nome;
    }

    public final String getSexo() {
        return sexo;
    }

    public final String getRaca() {
        return raca;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public Integer getIdade() {
        return calculaIdade();
    }

    public LocalDate getNascimento() {
        return nascimento;
    }

    public boolean isAdotado() {
        return adotado;
    }

    public void setAdotado(boolean adotado) {
        this.adotado = adotado;
    }
}