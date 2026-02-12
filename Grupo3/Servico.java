import java.time.LocalDate;

public class Servico {
    private int           duracao; //em minutos??
    private float         preco, custo;
    private LocalDate     inicioVigencia;
    private ModeloServico modelo;
    private Sala          sala;

    public int getDuracao() {
        return this.duracao;
    }
    public void setDuracao(int duracao) {
        if (duracao <= 0)
            throw new IllegalArgumentException("Servicos devem ter duracao positiva.");
        
        this.duracao = duracao;
    }

    public float getPreco() {
        return this.preco;
    }
    public void setPreco(float preco) {
        if (preco < 0)
            throw new IllegalArgumentException("Servicos nao podem ter preco negativo.");

        this.preco = preco;
    }

    public float getCusto() {
        return this.custo;
    }
    public void setCusto(float custo) {
        this.custo = custo;
    }

    public LocalDate getInicioVigencia() {
        return this.inicioVigencia;
    }
    public void setInicioVigencia(LocalDate inicioVigencia) {
        if (inicioVigencia.isBefore(LocalDate.now()))
            throw new IllegalArgumentException("Servicos nao podem ter vigencia retroativa.");

        this.inicioVigencia = inicioVigencia;
    }

    public ModeloServico getModelo() {
        return this.modelo;
    }
    public void setModelo(ModeloServico modelo) {
        if (modelo == null)
            throw new IllegalArgumentException("Modelo de servico invalido.");

        this.modelo = modelo;
    }

    public Sala getSala() {
        return this.sala;
    }
    public void setSala(Sala sala) {
        if (sala == null)
            throw new IllegalArgumentException("Sala do servico invalida.");
        
        this.sala = sala;
    }



    public Servico(int _duracao, float _preco, float _custo,
                                  LocalDate _inicioVigencia,
                          ModeloServico _modelo, Sala _sala) {
        setDuracao(_duracao);
        setPreco(_preco);
        setCusto(_custo);
        setInicioVigencia(_inicioVigencia);
        setModelo(_modelo);
        setSala(_sala);
    }

    public void exibirServico(){
        System.out.println("||");
        System.out.println("|| Serviço: " +getModelo());
        System.out.println("|| Duração: " +getDuracao());
        System.out.println("|| Preco: " +getPreco());
        System.out.println("|| Início vigência: "+getInicioVigencia());
        System.out.println("||");
    }
}