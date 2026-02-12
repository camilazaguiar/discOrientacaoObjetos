//essa classe precisa ser implementada? mesmo sem atributos e funções específicas?
import java.time.LocalDate;

public class Administrador extends Usuario {
	public Administrador(String nome, LocalDate dtNsc, String telefone, String email){
		super(nome, dtNsc, telefone, email);
	}

	public void exibirAdiministrador(){
		exibirDadosUsuario();
	}
	
}
