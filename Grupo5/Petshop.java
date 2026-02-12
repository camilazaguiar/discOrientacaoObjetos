import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public final class Petshop {
    private String nome;   
    private Endereco endereco;
    private String telefone;

    private final List<Profissional> profissionais = new ArrayList<>();
    private final List<Animal> animais = new ArrayList<>(); 
    private final List<Servico> servicos = new ArrayList<>();
    private final List<Cuidador> cuidadores = new ArrayList<>();

    public String getNome() {
        return nome;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public List<Profissional> getProfissionais() {
        return profissionais;
    }

    public List<Animal> getAnimais() {
        return animais;
    }

    public List<Servico> getServicos() {
        return servicos;
    }

    public List<Cuidador> getCuidadores() {
        return cuidadores;
    }
    
    public int getTotalProfissionais() {
        return profissionais.size();
    }

    public int getTotalServicos() {
        return servicos.size();
    }

    public void cadastraProfissional(Profissional profissional) {
        profissionais.add(profissional);
    }
    
    public void cadastraAnimal(Animal animal) {
        animais.add(animal);
    }

    public void cadastraServico(Servico servico) {
        servicos.add(servico);
    }

    public void cadastraCuidador(Cuidador cuidador){
        cuidadores.add(cuidador);
    }

    public boolean removerProfissional(String cpf) {
        return profissionais.removeIf(p -> p.getCpf().equals(cpf));
    }

    public Profissional buscarProfissional(String cpf) throws Exception {
        for (Profissional p : profissionais) {
            if (p.getCpf().equals(cpf)) {
                return p;
            }
        }
        throw new Exception("Profissional não encontrado.");
    }

    public Petshop(String nome, Endereco endereco, String telefone) {
        setNome(nome);
        setEndereco(endereco);
        setTelefone(telefone);
    }

    public void imprimirDadosPetshop(){
        System.out.println("\n--- Petshop " + this.getNome() + " ---");
        this.getEndereco().imprimeEndereco();
        System.out.println("Telefone: " + getTelefone());
        System.out.println("Quantidade de Profissionais: " + profissionais.size());
        System.out.println("Quantidade de Animais: " + animais.size());
        System.out.println("Quantidade de Cuidadores: " + cuidadores.size());
        System.out.println("Quantidade de Serviços: " + servicos.size());
        System.out.println("-------------------------------");
    }

    public void consultarServicos(String nomeParaBusca) throws Exception {
    
        if(servicos == null || servicos.isEmpty()) {
            throw new Exception("Não há serviços cadastrados no sistema para consulta.");
        }

        boolean encontrado = false;
        System.out.println("--- Resultado da Consulta ---");

        for(Servico s : servicos) {
           
            if (s.getNome().equalsIgnoreCase(nomeParaBusca)) {
                s.imprimeInformacoes(); 
                encontrado = true;
            }
        }
        if(!encontrado) {
            System.out.println("O serviço '" + nomeParaBusca + "' não foi encontrado no catálogo.");
        }
    }

    public void listarPetsParaAdocao() throws Exception{
        if(animais == null || animais.isEmpty()) {
            throw new Exception("Nenhum animal registrado no momento.");
        }

        System.out.println("--- Lista de Animais para Adoção ---");
        for(Animal a : animais) {
            if (!a.isAdotado()) {
                a.imprimeInformacoesBasicas();
            }
        }
    }

    public void listarTodosOsServicos() throws Exception {
        if(servicos == null || servicos.isEmpty()) {
            throw new Exception("Nenhum serviço registrado no momento.");
        }

        System.out.println("\n--- Lista Completa de Serviços ---");
        for(Servico s : servicos) {
            s.imprimeInformacoesBasicas();
        }

    }

    public void imprimeMenu() {
        System.out.println("\n===== MENU PETSHOP: " + this.getNome() + " =====");
        System.out.println("1 - Imprimir dados do Petshop");
        System.out.println("2 - Consultar serviços por nome");
        System.out.println("3 - Listar pets para adoção");
        System.out.println("4 - Listar todos os serviços");
        System.out.println("5 - Cadastrar Profissional");
        System.out.println("6 - Cadastrar Animal");
        System.out.println("7 - Cadastrar Servico");
        System.out.println("8 - Notificar Chegada de Pet");
        System.out.println("0 - Sair");
        System.out.println("================================");
        System.out.print("Escolha uma opção: ");
    }

    public Cuidador buscaCuidadorPetShop(String key) throws Exception{
        for(Cuidador cuidador : cuidadores){
            if(cuidador.getCadastro().equals(key)){
                return cuidador;
            }
        }

        throw new Exception("O PetShop não tem um cuidador com esse cadastro!");
    }

    public Animal buscaAnimalPetShop(String key) throws Exception{
        for(Animal animal : animais){
            if(animal.getNome().equals(key)){
                return animal;
            }
        }

        throw new Exception("O PetShop não tem um animal com esse nome!");
    }

    public Funcionario buscaFuncionarioPetShop(String key) throws Exception{
        for(Profissional funcionario : profissionais){
            if(funcionario.getCpf().equals(key)){
                return funcionario;
            }
        }

        throw new Exception("O PetShop não tem um Funcionario com esse CPF!");
    }

    public Cuidador auxiliaCadastroCuidadorPetshop(Scanner sc){
        System.out.println("\n--- Cadastro do Cuidador ---");

        System.out.print("Nome: ");
        String nomeCuidador = sc.nextLine();
        System.out.print("Cadastro: ");
        String cadastroCuidador = sc.nextLine();

        try{
            Cuidador cuidador = buscaCuidadorPetShop(cadastroCuidador);
            System.out.println("Cuidador já encontrado no registro!");
            return cuidador;
        }catch(Exception e){
            System.out.print("CPF: ");
            String cpfCuidador = sc.nextLine();
            System.out.print("Telefone: ");
            String telCuidador = sc.nextLine();
            System.out.print("Data de nascimento (dd/MM/yyyy): ");
            String dataNascStrCuidador = sc.nextLine();
            DateTimeFormatter fmtCuidador = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate dataNascCuidador = LocalDate.parse(dataNascStrCuidador, fmtCuidador);
            Cuidador cuidador = new Cuidador(nomeCuidador, cpfCuidador, telCuidador, dataNascCuidador, cadastroCuidador);
            this.cadastraCuidador(cuidador);

            return cuidador;
        }
    }

    public void notificarTodosCuidadores(Animal animal) {
        if (cuidadores.isEmpty()) {
            return; 
        }

        System.out.println("ALERTA: NOVO PET DISPONÍVEL! NOTIFICANDO CUIDADORES.");
        
        for (Cuidador cuidador : cuidadores) {
            String msgAviso = "Olá " + cuidador.getNome() + "! O " + animal.getNome() + 
                              " (" + animal.getRaca() + ") acabou de chegar e procura um lar!";

            Notificacao notificacao = new Notificacao(
                "Alerta de Adoção",       
                LocalDate.now(),          
                "Envio Automático",      
                animal,                   
                cuidador,                 
                null,                     
                msgAviso                  
            );

            notificacao.realizarServico();
            
      
        }
        System.out.println("------------------------------------------------------------------");
    }

}