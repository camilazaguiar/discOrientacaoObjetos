import java.util.ArrayList;
import java.util.List;

public class Sala {
    private int        id; 
    private boolean    utilizavel;
    private static int numSala = 0;
    private List<Reserva> reservas; //usar HashMap?
    
    public void removeReserva(Reserva reserva) throws Exception {
        if (!this.reservas.remove(reserva)) {
            throw new IllegalArgumentException("Reserva nao encontrada na sala.");
        }
        
    }


    public void setReservas(Reserva reserva) throws Exception {
        //verificar se ja existe reserva conflitante
        for (Reserva r : this.reservas) {
            if (r.verificarSobreposicao(reserva)) {
                throw new IllegalArgumentException("Reserva conflitante ja existente na sala.");
            }
        }
        this.reservas.add(reserva);
    }

    public static int getNumSala() {
        return numSala;
    }

    public static void setNumSala() {
        Sala.numSala++;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isUtilizavel() {
        return utilizavel;
    }

    public void setUtilizavel(boolean _utilizavel) {
        this.utilizavel = _utilizavel;
    }


    public boolean comparaSala(Sala sala) throws Exception {
        if (sala == null) throw new IllegalArgumentException("Sala nula nao pode ser comparada.");
        return this.id == sala.id;
    }

    public void imprimeSalaReservas(){
        System.out.println("Sala ID: " + getId() + " Utilizavel: " + isUtilizavel());
        //imprime reservas
        for (Reserva r : this.reservas) {
            r.imprimeReserva();
        }
    }

    
    
    public Sala(boolean _utilizavel){   
        setUtilizavel(_utilizavel);
        setNumSala();
        setId(getNumSala());
        this.reservas = new ArrayList<Reserva>();
    }
    
    public void exibirSala(){
        System.out.println("||");
        System.out.println("|| SALA " +getId() +":");
        if(isUtilizavel()){
            System.out.println("|| Status: utilizável");
        }
        else{
            System.out.println("|| Status: não utilizável");
        }
        System.out.println("||");
    }
}   
