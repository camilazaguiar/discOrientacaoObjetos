import java.time.LocalDate;

public class Atendimento {
    private Reserva reserva;
    public Reserva getReserva() {
        return reserva;
    }
    public void setReserva(Reserva reserva) {
        this.reserva = reserva;
    }

    private Servico servico;
    public Servico getServico() {
        return servico;
    }
    public void setServico(Servico servico) {
        this.servico = servico;
    }

    private Usuario cliente;
    public Usuario getCliente() {
        return cliente;
    }
    public void setCliente(Usuario cliente) {
        this.cliente = cliente;
    }

    private Integer Id;
    public Integer getId() {
        return Id;
    }
    public void setId(Integer id) {
        Id = id;
    }

    private Float valor;
    public Float getValor() {
        return valor;
    }
    public void setValor(Float valor) {
        this.valor = valor;
    }

    private Float multa;
    public Float getMulta() {
        return multa;
    }
    public void setMulta(Float multa) {
        this.multa = multa;
    }

    private LocalDate data_agendamento;
    public LocalDate getData_agendamento() {
        return data_agendamento;
    }
    public void setData_agendamento() {
        this.data_agendamento = LocalDate.now();
    }

    private LocalDate data_consulta;
    public LocalDate getData_consulta() {
        return data_consulta;
    }
    public void setData_consulta(LocalDate data_consulta) throws Exception{
        if(data_consulta.isBefore(LocalDate.now()))
            throw new Exception("Data da consulta Inválida - Dia expirado");
        this.data_consulta = data_consulta;
    }

    private EnumStatsAg status;
    public EnumStatsAg getStatus() {
        return status;
    }
    public void setStatus(EnumStatsAg status){
        this.status = status;
    }

    private static int idsetter = 0;
    public static int getIdsetter() {
        return idsetter;
    }
    public static void setIdsetter() {
        Atendimento.idsetter++;
    }

    private Profissional profissional;
    public Profissional getProfissional() {
        return profissional;
    }
    public void setProfissional(Profissional profissional) {
        this.profissional = profissional;
    }

    private Cancelamento cancelamento;
    public Cancelamento getCancelamento() {
        return cancelamento;
    }
    public void setCancelamento(Cancelamento cancelamento) {
        this.cancelamento = cancelamento;
    }

    
    public Atendimento(Cliente cliente, Servico servico, Profissional profissional, Reserva reserva) throws Exception{
        setData_agendamento();
        setData_consulta(reserva.getInicio().toLocalDate());
        setIdsetter();
        setId(Atendimento.idsetter);
        setStatus(EnumStatsAg.SOLICITADO);
        setValor(servico.getPreco());
        setMulta(0.0f);
        setCliente(cliente);
        setServico(servico);
        setProfissional(profissional);
        setReserva(reserva);
    }

    public void exibirAtendimento() {
        System.out.println("||");
        System.out.println("|| Atendimento "+getId()+":");
        System.out.println("|| Cliente: "+cliente.getNome());
        System.out.println("|| Tipo de Serviço: "+getServico().getModelo());
        System.out.println("|| Valor da Consulta: "+getValor());
        System.out.println("|| Data agendada: "+getData_consulta());
        System.out.println("|| Status do agendamento: "+getStatus());
        if (getStatus().equals(EnumStatsAg.CANCELADO) && multa!=0.0) {
            System.out.println("|| Multa por cancelamento: "+getMulta());
        }
        System.out.println("||");
        System.out.println();
    }
}
