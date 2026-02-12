import java.time.LocalDate;

public final class Cachorro extends Animal {
    private Integer nivelAdestramento = 0;
    private boolean manso;

    public Cachorro(String nome, Double peso, String sexo, String raca, LocalDate nascimento, boolean adotado) {
        super(nome, peso, sexo, raca, nascimento, adotado);
    }

    @Override
    public void imprimeInformacoes() {
        System.out.println("============ Cachorro ============");
        super.imprimeInformacoesBasicas();
        System.out.println("Nível de Adestramento: " + this.getNivelAdestramento());
        System.out.println("Manso: " + (this.isManso() ? "Sim" : "Não"));
        System.out.println("==================================\n");
    }

    public void atualizarAdestramento(Integer novoNivel) {
        this.nivelAdestramento = novoNivel;
    }

    public Integer getNivelAdestramento() {
        return nivelAdestramento;
    }

    public boolean isManso() {
        return manso;
    }

    public void setManso(boolean manso) {
        this.manso = manso;
    }

}
