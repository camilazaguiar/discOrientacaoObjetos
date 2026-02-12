import java.time.LocalDate;

public final class Adocao extends Servico{
    private StatusAdocao status;

    public StatusAdocao getStatus() {
        return status;
    }

    private void setStatus(StatusAdocao status) {
        this.status = status;
    }

    public void imprimeAdocao(){
        System.out.println("Serviço: Adocao");
        System.out.println("\n----- Detalhes da Adocao -----");
        System.out.println("Status: "+ status);
        System.out.println("Data: "+this.getData());
        System.out.println("Finalizado: " + this.isFinalizado());
        System.out.println("------------------------------\n");
    }

    public void aprovarAdocao() throws Exception{
        if(!this.isFinalizado()) {
            if(this.getCuidador().getIdade() < 18 || this.getAnimal().getIdade() < 1){
                throw new Exception("Cuidador ou animal muito novos para adoção!");
            }
            setStatus(StatusAdocao.APROVADA);
            this.getCuidador().adicionarAnimal(this.getAnimal());
            this.getAnimal().setAdotado(true);
            this.setFinalizado(true);
            System.out.println("Adoção aprovada!");
        }
    }

    public void cancelarAdocao() {
        if(!this.isFinalizado()) {
            setStatus(StatusAdocao.CANCELADA);
            this.setFinalizado(true);
        }
    }

    @Override
    public void imprimeInformacoes(){
        imprimeInformacoesBasicas();
        imprimeAdocao();
    }

    @Override
    public void realizarServico(){
        if(status != null && status.equals(StatusAdocao.APROVADA)){
            System.out.println("Serviço de adoção realizado!");
        }else{
            System.out.println("Serviço de adoção não realizado!");
        }
    }

    public Adocao(String nome, LocalDate data, String descricao, 
                Animal animal, Cuidador cuidador, Funcionario funcionario){
        super(nome, data, descricao, animal, cuidador, funcionario);
        setStatus(StatusAdocao.PENDENTE);
    }
}
