import java.time.LocalDate;

public abstract class Servico {
    private final String nome;
    private final LocalDate data;
    private final Animal animal;
    private final Cuidador cuidador;
    private Funcionario funcionario;
    private String descricao;
    private double duracao;
    private boolean finalizado;

    public Servico(String nome, LocalDate data, String descricao, Animal animal, Cuidador cuidador, Funcionario funcionario) {
        this.nome = nome;
        this.data = data;
        this.animal = animal;
        this.cuidador = cuidador;
        this.funcionario = funcionario;
        this.descricao = descricao;
        this.duracao = -1;
        this.finalizado = false;
    }
    
    public final void imprimeInformacoesBasicas() {
        System.out.println("Nome: " + this.getNome());
        System.out.println("Data: " + this.getData());
        System.out.printf("Animal: \n");
        this.getAnimal().imprimeInformacoes();
        if(this.getCuidador() != null){
            System.out.printf("Cuidador: \n");
            this.getCuidador().imprimeInformacoes();
        }
        System.out.printf("Funcionario: \n");
        this.getFuncionario().imprimeInformacoes();
    }
    
    public abstract void imprimeInformacoes();
    public abstract void realizarServico();
    
    public String getNome() {
        return this.nome;
    }
    
    public String getData() {
        return this.data.toString();
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getDuracao() {
        return duracao;
    }

    public void setDuracao(double duracao) {
        this.duracao = duracao;
    }

    public boolean isFinalizado() {
        return finalizado;
    }

    public void setFinalizado(boolean finalizado) {
        this.finalizado = finalizado;
    }

    public Animal getAnimal() {
        return animal;
    }

    public Cuidador getCuidador() {
        return cuidador;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }
}
