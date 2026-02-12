import java.time.LocalDate;
import java.util.*;

public final class Banho_Tosa extends Servico{
    private final List<Ferramenta> ferramentas = new ArrayList<>();
    private final static Double DURACAO = 1.5;

    public Double calculaPreco(){
        Double price = 0.0;
        for(Ferramenta ferramenta : ferramentas){
            price += ferramenta.getPreco();
        }

        return price;
    }

    public List<Ferramenta> getFerramentas(){
        return ferramentas;
    }

    public void addFerramenta(Ferramenta ferramenta) throws Exception{
        if(ferramenta.getDisponivel()){
            ferramentas.add(ferramenta);
        }else{
            throw new Exception("Ferramenta não disponível!");
        }
    }

    @Override
    public void imprimeInformacoes(){
        imprimeInformacoesBasicas();
        System.out.println("Serviço: Banho e Tosa");
        System.out.println("Preço: " + calculaPreco());
    }

    @Override
    public void realizarServico(){
        for(Ferramenta ferramenta : ferramentas){
            System.out.println("Usando ferramenta:");
            ferramenta.imprimeFerramenta();
        }

        setDuracao(DURACAO);
        System.out.println("O custo total do serviço foi: " + calculaPreco());
    }

    public Banho_Tosa(String nome, LocalDate data, String descricao, Animal animal, Cuidador cuidador,
            Funcionario funcionario) {
        super(nome, data, descricao, animal, cuidador, funcionario);
    }
}
