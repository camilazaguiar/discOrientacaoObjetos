import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Cancelamento {
    private Politica politica;
    public Politica getPolitica() {
        return politica;
    }
    public void setPolitica(Politica politica) {
        this.politica = politica;
    }

    private Atendimento atendimento;
    public Atendimento getAtendimento() {
        return atendimento;
    }
    public void setAtendimento(Atendimento atendimento) {
        this.atendimento = atendimento;
    }

    private Boolean valido;
    public Boolean getValido() {
        return valido;
    }
    public void setValidoTrue() {
        this.valido = true;
    }
    public void setValidoFalse() {
        this.valido = false;
    }

    public Cancelamento(Atendimento atendimento, Politica politica){
        long prazo = ChronoUnit.DAYS.between(LocalDate.now(), atendimento.getData_consulta());
        atendimento.setStatus(EnumStatsAg.CANCELADO);
        if(prazo<politica.getPrazo()){
            setValidoFalse();
            atendimento.setMulta(politica.getMulta());
        }
    }
}
