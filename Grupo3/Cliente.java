import java.time.LocalDate;
import java.util.HashMap;

public class Cliente extends Usuario {
    private HashMap<Long,Atendimento> hashAtend;

    public void addAtendimento(Atendimento atend) {
        long id = atend.getId();
        if (this.hashAtend.containsKey(id))
            throw new IllegalArgumentException("Atendimento ja estah presente.");

        this.hashAtend.put(id, atend);
    }
    public Atendimento getAtendimento(long id) {
        return this.hashAtend.get(id);
    }



    public Cliente(String nome, LocalDate dtNsc, String telefone, String email) {
        super(nome, dtNsc, telefone, email);
        this.hashAtend = new HashMap<>();
    }

    @Override
    public String toString() {
        Integer id = getId();
        String  str = "Cliente ";
        str = str.concat(id.toString());
        str = str.concat("\n");
        return str.concat(getNome());
    }

    public void exibirCliente(){
        exibirDadosUsuario();
        
    }
}