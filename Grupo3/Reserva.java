import java.time.LocalDateTime;

public class Reserva implements Comparable<Reserva>{
    private LocalDateTime inicio;
    private LocalDateTime fim;
    private DiaSemana     dia;
    private Profissional  profissional;
    private Sala          sala;

    public LocalDateTime getInicio() {
        return inicio;
    }

    public void setInicio(LocalDateTime _inicio) {
        this.inicio = _inicio;
    }

    public LocalDateTime getFim() {
        return fim;
    }

    public void setFim(LocalDateTime _fim) {
        this.fim = _fim;
    }

    public DiaSemana getDia() {
        return dia;
    }

    public void setDia(DiaSemana _dia) {
        this.dia = _dia;
    }

    public boolean verificarSobreposicao(Reserva reserva) {
        if (reserva == null) {
        return false;
    }
        return !(!this.fim.isAfter(reserva.inicio) || !this.inicio.isBefore(reserva.fim));
    }
    
    public Profissional getProfissional(){
        return profissional;
    }
    
    public void setProfissional(Profissional profissional){
        this.profissional = profissional;
    }

    public Sala getSala(){
        return sala;
    }

    public void setSala(Sala sala){
        this.sala = sala;
    }
    
    @Override
    public int compareTo(Reserva outraReserva) {
        return this.inicio.compareTo(outraReserva.getInicio());
    }

    public Reserva(LocalDateTime _inicio, LocalDateTime _fim, DiaSemana _dia, Profissional _pro, Sala _sala){
        setInicio(_inicio);
        setFim(_fim);
        setDia(_dia);
        setProfissional(_pro);
        setSala(_sala);
    }

    public void imprimeReserva(){
        System.out.println("Reserva - Dia: " + getDia() + " Hora Inicio: " + getInicio() + " Hora Final: " + getFim());
    }
}