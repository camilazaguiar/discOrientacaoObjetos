public enum StatusAdocao {
    PENDENTE("Pendente"),
    APROVADA("Aprovada"),
    CANCELADA("Cancelada");

    private final String descricao;

    StatusAdocao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}