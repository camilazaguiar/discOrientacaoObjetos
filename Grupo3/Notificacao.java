import java.time.LocalDateTime;

public class Notificacao {
    private String            descricao;
    private LocalDateTime     alarme;
    private EstadoNotificacao estado;
    private MeioNotificacao   meio;
    private Cliente           cliente;

    public String getDescricao() {
        return this.descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDateTime getAlarme() {
        return this.alarme;
    }
    public void setAlarme(LocalDateTime alarme) {
        if (alarme.isBefore(LocalDateTime.now()))
            throw new IllegalArgumentException("Previsao de envio da notificacao expirada.");

        this.alarme = alarme;
    }

    public EstadoNotificacao getEstado() {
        return this.estado;
    }
    public void setEstado(EstadoNotificacao estado) {
        this.estado = estado;
    }

    public MeioNotificacao getMeio() {
        return this.meio;
    }
    public void setMeio(MeioNotificacao meio) {
        this.meio = meio;
    }

    public Cliente getCliente() {
        return this.cliente;
    }
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }


    public Notificacao(String _descricao, LocalDateTime _alarme, MeioNotificacao _meio, Cliente _cliente) {
        setDescricao(_descricao);
        setAlarme(_alarme);
        setEstado(EstadoNotificacao.PREVISTA);
        setMeio(_meio);
        setCliente(_cliente);
    }

    public void imprimirDados() {
        System.out.println("Notificacao "+this.estado.name()+
                               "em "+this.alarme.toString());

        switch (this.meio) {
            case SMS:
                System.out.println("SMS para o telefone "+this.cliente.getTelefone()+
                                           " do cliente de id "+this.cliente.getId());
                break;

            case EMAIL:
                System.out.println("E-mail para o endereco "+this.cliente.getEmail()+
                                           " do cliente de id "+this.cliente.getId());
                break;

            case PUSH:
                System.out.println("Notificacao push para o aparelho"+
                            " do cliente de id "+this.cliente.getId());
        }
    }
}