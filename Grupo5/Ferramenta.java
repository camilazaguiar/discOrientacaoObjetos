public final class Ferramenta {
    private String nome;
    private Boolean disponivel;
    private Double preco;
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Boolean getDisponivel() {
        return disponivel;
    }
    
    public void setDisponivel(Boolean disponivel) {
        this.disponivel = disponivel;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public void imprimeFerramenta(){
        System.out.println("Ferramenta: "+getNome());
        System.out.println("Preço: "+ getPreco());
    }

    public Ferramenta(String nome, Boolean disponivel, Double preco) {
        setNome(nome);
        setDisponivel(disponivel);
        setPreco(preco);
    }
}
