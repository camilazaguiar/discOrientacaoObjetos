import java.time.LocalDate;

public final class Notificacao extends Servico{
    private String msg;
    private Boolean lida;

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public Boolean isLida() {
        return lida;
    }

    public void setLida(Boolean lida) {
        this.lida = lida;
    }

    @Override
    public void imprimeInformacoes(){
        imprimeInformacoesBasicas();
        System.out.println("Serviço: Notificacao");
        if(isLida()){
            System.out.println("Mensagem: Lida");
        }else{
            System.out.println("Mensagem: Não Lida");
        }
    }

    private void enviar(){
        String nomeCuidador = (this.getCuidador() != null) ? this.getCuidador().getNome() : "Todos";
        
        System.out.println(">> Notificação enviada para: " + nomeCuidador +
        " | Assunto: Novo animal " + this.getAnimal().getNome());
    }

    @Override
    public void realizarServico(){
        enviar();
        System.out.println("Serviço de notificação realizado!");
    }

    public Notificacao(String nome, LocalDate data, String descricao, Animal animal, Cuidador cuidador,
            Funcionario funcionario, String msg) {
        
        super(nome, data, descricao, animal, cuidador, funcionario);
        setMsg(msg);
        setLida(false);
    }
}
