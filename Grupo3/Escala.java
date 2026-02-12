
import java.time.LocalTime;

public class Escala implements Comparable<Escala>{
    private LocalTime horaInicio;
    private LocalTime horaFinal;
    private DiaSemana     dia;


    public LocalTime getHoraFinal() {
        return horaFinal;
    }

    public void setHoraFinal(LocalTime _horaFinal) {
        this.horaFinal = _horaFinal;
    }

    public LocalTime getHoraIncio() {
        return horaInicio;
    }

    public void setHoraIncio(LocalTime _horaIncio) {
        this.horaInicio = _horaIncio;
    }

    public DiaSemana getDia() {
        return dia;
    }

    public void setDia(DiaSemana _dia) {
        this.dia = _dia;
    }

    //consulta = horario livre no profissional ?
    public boolean consulta(Reserva reserva){
        return this.dia.equals(reserva.getDia()) && this.horaInicio.isBefore(reserva.getInicio().toLocalTime()) && this.horaFinal.isAfter(reserva.getFim().toLocalTime());
    }
    @Override
    public int compareTo(Escala outra) {
    // Apenas uma escala por dia?
    // Se for o mesmo dia, retorna 0.
        return this.dia.ordinal() - outra.dia.ordinal();
    }

    public void imprimeEscala(){
        System.out.println("Escala - Dia: " + getDia() + " Hora Inicio: " + getHoraIncio() + " Hora Final: " + getHoraFinal());
    }

    public Escala(LocalTime _horaIncio, LocalTime _horaFinal,  DiaSemana _dia){
        setDia(_dia);
        setHoraFinal(_horaFinal);
        setHoraIncio(_horaIncio);
    }

}
