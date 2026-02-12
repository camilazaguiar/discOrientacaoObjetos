import java.time.LocalDate;

public final class SolicitacaoServico {

    private final TipoServicoEnum tipo;
    private final Animal animal;
    private final Cuidador cuidador;
    private final String descricao;
    private final LocalDate data;

    public SolicitacaoServico(
            TipoServicoEnum tipo,
            Animal animal,
            Cuidador cuidador,
            String descricao,
            LocalDate data) {

        this.tipo = tipo;
        this.animal = animal;
        this.cuidador = cuidador;
        this.descricao = descricao;
        this.data = data;
    }

    public TipoServicoEnum getTipo() {
        return tipo;
    }

    public Animal getAnimal() {
        return animal;
    }

    public Cuidador getCuidador() {
        return cuidador;
    }

    public String getDescricao() {
        return descricao;
    }

    public LocalDate getData() {
        return data;
    }
}