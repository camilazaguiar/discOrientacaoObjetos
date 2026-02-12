import java.time.LocalDate;

public final class Administrador extends Funcionario {
    private int qtdMaxProfissionais;
    private final Petshop petshop;

    public Administrador(String nome, String cpf, String telefone, LocalDate dataNascimento, Double salario,
            String expediente, int qtdMaxProfissionais, Petshop petshop) {
        super(nome, cpf, telefone, dataNascimento, salario, expediente);
        this.qtdMaxProfissionais = qtdMaxProfissionais;
        this.petshop = petshop;
    }

    public int getQtdMaxProfissionais() {
        return qtdMaxProfissionais;
    }

    public void setQtdMaxProfissionais(int qtd) {
        this.qtdMaxProfissionais = qtd;

    }

    public Petshop getPetshop() {
        return petshop;
    }

    // Ação nos funcionarios
    public void cadastrarProfissional(Profissional profissional) throws Exception {
        if (petshop.getTotalProfissionais() >= qtdMaxProfissionais) {
            throw new Exception("Limite máximo de profissionais atingido.");
        }
        petshop.cadastraProfissional(profissional);
    }

    public void removerProfissional(String cpf) throws Exception {
        boolean removido = petshop.removerProfissional(cpf);
        if (!removido) {
            throw new Exception("Profissional não encontrado.");
        }
    }

    public Profissional buscarProfissional(String cpf) throws Exception {
        return petshop.buscarProfissional(cpf);
    }

    public void listarProfissionais() {
        System.out.println("--- Profissionais do Petshop ---");
        for (Profissional p : petshop.getProfissionais()) {
            p.imprimeInformacoes();
        }
    }

    // Ação nos serviços
    public void cadastrarServico(Servico servico) {
        petshop.cadastraServico(servico);
    }

    public void atribuirServico(String cpfProfissional, Servico servico) throws Exception {
        Profissional profissional = buscarProfissional(cpfProfissional);
        servico.setFuncionario(profissional);
    }

    public Servico criarServico(SolicitacaoServico solicitacao, Profissional profissional) throws Exception {
        Servico servico;
        switch (solicitacao.getTipo()) {
            case ADOCAO -> servico = new Adocao(
                        "Adoção",
                        solicitacao.getData(),
                        solicitacao.getDescricao(),
                        solicitacao.getAnimal(),
                        solicitacao.getCuidador(),
                        profissional);

            case BANHO_TOSA -> servico = new Banho_Tosa(
                        "Banho e Tosa",
                        solicitacao.getData(),
                        solicitacao.getDescricao(),
                        solicitacao.getAnimal(),
                        solicitacao.getCuidador(),
                        profissional);

            case NOTIFICACAO -> servico = new Notificacao(
                        "Notificação",
                        solicitacao.getData(),
                        solicitacao.getDescricao(),
                        solicitacao.getAnimal(),
                        solicitacao.getCuidador(),
                        profissional,
                        "Mensagem automática");

            default -> throw new Exception("Tipo de serviço inválido.");
        }

        //petshop.cadastraServico(servico);
        return servico;
    }

    public void aprovaAdocaoAdmin(Adocao adocao) throws Exception{
        adocao.aprovarAdocao();
    }

    public void cancelaAdocaoAdmin(Adocao adocao) throws Exception{
        adocao.cancelarAdocao();
    }
}