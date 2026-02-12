import java.time.LocalDate;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class Profissional extends Usuario{
    private static final float TAXA_COMISSAO = 1.20f; //constante tbm é private?
	private int inscricao; //manter int?
    private float salario;
    private float comissao;
    private boolean disponivel;
	private Politica cancelamento;
	private TreeSet<Escala> escalasTree;
	private TreeSet<Reserva> reservasTree;
	private Set<Servico> servicosHash;
	
	public static float getTaxaComissao() {
		return TAXA_COMISSAO;
	}

	public int getInscricao() {
		return inscricao;
	}
	public void setInscricao(int inscricao) {
		this.inscricao = inscricao;
	}
	public float getSalario() {
		return salario;
	}
	public void setSalario(float salario) throws Exception {
		if(salario <= 0){
			throw new Exception("O salário deve ter um valor positivo.");
		}
		this.salario = salario;
	}
	public float getComissao() {
		return comissao;
	}
	public void setComissao(float comissao) throws Exception{
		if(comissao < 0){
			throw new Exception("A comissão não pode ter um valor negativo.");
		}
		this.comissao = comissao;
	}
	public void addComissao(float valor) throws Exception{
		if(valor < 0){
			throw new Exception("A comissão não pode ter um valor negativo.");
		}
		this.comissao += calculaComissao(valor);
	}
	public float calculaComissao(float valor){
		return valor * getTaxaComissao();
	}

	public float getRemuneracao() {
		return this.comissao + this.salario;
	}
	public boolean isDisponivel() {
		return disponivel;
	}
	public void setDisponivel(boolean disponivel) {
		this.disponivel = disponivel;
	}
	public Politica getCancelamento() {
		return cancelamento;
	}
	public void setCancelamento(Politica cancelamento) {
		this.cancelamento = cancelamento;
	}


    
	//Reserva
	public TreeSet<Reserva> getReservasTree() { //manter?
		return reservasTree;
	}
	public void setReservasTree() { //mudar nome?
		this.reservasTree = new TreeSet<>();	
	}

	public void addReserva(Reserva reserva) throws Exception{
		if(this.isDisponivel() == false){
			throw new Exception("Este profissional não está disponível.");
		}
		verificaEscala(reserva);
		verificaConflitoReserva(reserva);		

		this.reservasTree.add(reserva);
	}
	private void verificaEscala(Reserva reserva) throws Exception{
		Escala escala = new Escala(reserva.getInicio().toLocalTime(), reserva.getFim().toLocalTime(), reserva.getDia());

		Escala anterior = escalasTree.floor(escala);
		Escala posterior = escalasTree.ceiling(escala);

		if( !(anterior.consulta(reserva) || posterior.consulta(reserva)) )
			throw new Exception("O profissional não está escalado para este dia/horário.");
	}
	private void verificaConflitoReserva(Reserva reserva) throws Exception{
		Reserva anterior = reservasTree.floor(reserva);
		Reserva posterior = reservasTree.ceiling(reserva);

		if((anterior != null && anterior.verificarSobreposicao(reserva)) || (posterior != null && posterior.verificarSobreposicao(reserva))){
            throw new Exception("Uma reserva com horário conflitante não pode ser atribuída ao profissional.");
        }
	}

	//Escala	
	public Set<Escala> getEscalasTree() { //manter?
		return escalasTree;
	}
	public void setEscalasTree() {
		this.escalasTree = new TreeSet<>();
	}

	public void addEscala(Escala escala) throws Exception{
		if (this.escalasTree.contains(escala)) {
        	this.escalasTree.remove(escala);
    	}

    	// Adiciona a nova escala com os novos horários
    	this.escalasTree.add(escala);
	}

	//Servicos
	public Set<Servico> getServicosHash() {
		return servicosHash;
	}
	public void setServicosHash(){
		this.servicosHash = new HashSet<>();
	}
	public void addServico(Servico servico) throws Exception{
		if(this.servicosHash.contains(servico)){
			throw new Exception("O profissional já realiza este tipo de serviço");
		}

		this.servicosHash.add(servico);
	}

	
	

	//Construtores
	public Profissional(String nome, LocalDate dtNsc, String telefone, String email, int inscricao, float salario, boolean disponivel) throws Exception{

		super(nome, dtNsc, telefone, email);
		setInscricao(inscricao);
		setSalario(salario);
		setComissao(0); //incializa o valor como 0
		setDisponivel(disponivel);
		setReservasTree();
		setEscalasTree();
		setServicosHash();
	}
	public Profissional(String nome, LocalDate dtNsc, String telefone, String email, int inscricao, float salario) throws Exception{

		super(nome, dtNsc, telefone, email);
		setInscricao(inscricao);
		setSalario(salario);
		setComissao(0); //incializa o valor como 0
		setDisponivel(true); //supõe que a disponibilidade é verdadeira
		setReservasTree();
		setEscalasTree();
		setServicosHash();
	}

	public void exibirProfissional(){ //dados básicos
		exibirDadosUsuario();
		System.out.println("|| PROFISSIONAL " +getInscricao() +":");
		System.out.println("|| SALÁRIO: " +getSalario());
		System.out.println("|| COMISSÃO: " +getComissao());
		System.out.println("|| REMUNERAÇÃO: " +getRemuneracao());
		if(isDisponivel() == true){
			System.out.println("|| DISPONÍVEL");
		}
		else{
			System.out.println("|| INDISPONIVEL"); //férias?
		}
		

		//exibir escala, reservas e servicos aqui?
		System.out.println("||");
	}

	public void exibirProfissionalCompleto(){
		exibirProfissional();

		System.out.println("Serviços realizados pelo profissional:");
		Iterator<Servico> iterator = servicosHash.iterator();
		while(iterator.hasNext()){
			System.out.println(iterator.next().getModelo());
		}
	}

	@Override
	public boolean equals(Object obj){
		if (this == obj) 
			return true;
    	if (obj == null || getClass() != obj.getClass()) 
			return false;

    	Profissional profissional = (Profissional) obj;
    	return this.inscricao == profissional.inscricao;
	}

	public void removeReserva(Reserva reserva) throws Exception{
		if(reservasTree.contains(reserva)){
			reservasTree.remove(reserva);
		}
		else{
			throw new Exception("O profissional não possui esta reserva.");
		}
	}

}	