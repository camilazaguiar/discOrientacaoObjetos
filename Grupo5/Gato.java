import java.time.LocalDate;

public final class Gato extends Animal {
    private boolean sociavel;
    private boolean unhaCortada;

    public Gato(String nome, Double peso, String sexo, String raca, LocalDate nascimento, boolean adotado) {
        super(nome, peso, sexo, raca, nascimento, adotado);
    }

    @Override
    public void imprimeInformacoes() {
        System.out.println("============== Gato ==============");
        super.imprimeInformacoesBasicas();
        System.out.println("Sociável: " + (this.isSociavel() ? "Sim" : "Não"));
        System.out.println("Unha Cortada: " + (this.isUnhaCortada() ? "Sim" : "Não"));
        System.out.println("==================================\n");
    }

    public boolean isSociavel() {
        return sociavel;
    }

    public void setSociavel(boolean sociavel) {
        this.sociavel = sociavel;
    }

    public boolean isUnhaCortada() {
        return unhaCortada;
    }

    public void setUnhaCortada(boolean unhaCortada) {
        this.unhaCortada = unhaCortada;
    }
}