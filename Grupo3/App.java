import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Scanner;
import java.util.TreeMap;


public class App {
    private static final HashMap<Integer,Cliente> hashClients = new HashMap<>();
    private static final HashMap<Integer,Profissional> hashPros = new HashMap<>();
    private static final HashMap<Integer,Administrador> hashAdmins = new HashMap<>();

    private static final int SIZE_SERV = ModeloServico.getSize();
    private static final ArrayList<TreeMap<LocalDate,Servico>> arrayServs = new ArrayList<>(SIZE_SERV);

    private static final HashMap<Integer,Sala> hashSalas = new HashMap<>();
    
    private static LocalDateTime instante;
    private static final HashMap<Integer,Atendimento> hashAtends = new HashMap<>();
    private static final ArrayList<Atendimento> atendRealizados = new ArrayList<>();
    private static final ArrayList<Atendimento> atendCancelados = new ArrayList<>();
    private static final LinkedList<Notificacao> notifPrevistas = new LinkedList<>();
    
    public static void main(String[] args) throws Exception {
        int i;
        // Inicializando arvores de servicos
        for (i=0; i < SIZE_SERV; i++)
            arrayServs.add(new TreeMap<>());

        //PRÉ INICIALIZAÇÕES PARA TESTE
        Cliente c1 = new Cliente("Carlos ANDRADE", LocalDate.of(1990, 9, 17), "999872314", "carlim@gmail.com");
        hashClients.put(c1.getId(), c1);
        c1 = new Cliente("Rosane LIMA", LocalDate.of(2002, 5, 30), "999999865", "limarosam@gmail.com");
        hashClients.put(c1.getId(), c1);
        Administrador a1 = new Administrador("José Roberto BAIÃO", LocalDate.of(1974, 12, 4), "999879874", "baiao@gmail.com");
        hashAdmins.put(a1.getId(), a1);
        Profissional p1 = new Profissional("Roberto MARRACINI", LocalDate.of(1999, 10, 4), "988884534", "robertomar@hotmail.com", 12345, 2500);
        hashPros.put(p1.getId(), p1);
        Sala s1 = new Sala(true);
        hashSalas.put(s1.getId(), s1);
        s1 = new Sala(true);
        hashSalas.put(s1.getId(), s1);
         //Criação serviço Limpeza
        TreeMap<LocalDate,Servico> treeServs = arrayServs.get(ModeloServico.getEnum("LIMPEZA").ordinal());
        treeServs.put(LocalDate.parse("2026-01-29"), new Servico(60, 250, 50, LocalDate.parse("2026-01-29"), ModeloServico.getEnum("LIMPEZA"), s1));




        int op, op2, numNotif;
        float lucro;
        Scanner sc = new Scanner(System.in);
        Notificacao notif;
        Atendimento atend;
        Servico serv;
        while (true) {
            // Atualizacao do momento atual na iteracao
            instante = LocalDateTime.now();

            System.out.println();
            System.out.println("||-------------------------------------------------||");
            System.out.println("||             Bem-vindo(a) ao portal!             ||");
            System.out.println("||-------------------------------------------------||");
            System.out.println("||                                                 ||");
            System.out.println("|| Digite [1] para Criar Cadastro                  ||");
            System.out.println("||                                                 ||");
            System.out.println("|| Digite [2] para Gerir Atendimentos              ||");
            System.out.println("||                                                 ||");
            System.out.println("|| Digite [3] para Alterar Dados do Profissional   ||");
            System.out.println("||                                                 ||");
            System.out.println("|| Digite [4] para Imprimir Dados                  ||");
            System.out.println("||                                                 ||");
            System.out.println("||-------------------------------------------------||");
            System.out.println("||                                                 ||");
            System.out.println("|| Digite [0] para Encerrar o Programa             ||");
            System.out.println("||                                                 ||");
            System.out.println("||-------------------------------------------------||");
            System.out.println();
            System.out.println();

            // Processamento da opcao escolhida
            op = sc.nextInt();
            switch (op) {
                case 1:
                    //CRIAÇÃO
                    System.out.println();
                    System.out.println("||-------------------------------------------------||");
                    System.out.println("||                    CADASTROS                    ||");
                    System.out.println("||-------------------------------------------------||");
                    System.out.println("||                                                 ||");
                    System.out.println("|| Digite [1] para Criar um Usuário                ||");
                    System.out.println("||                                                 ||");
                    System.out.println("|| Digite [2] para Criar um Serviço                ||");
                    System.out.println("||                                                 ||");
                    System.out.println("|| Digite [3] para Criar uma nova Sala             ||");
                    System.out.println("||                                                 ||");
                    System.out.println("||-------------------------------------------------||");
                    System.out.println("||                                                 ||");
                    System.out.println("|| Digite [0] para Retornar ao Menu                ||");
                    System.out.println("||                                                 ||");
                    System.out.println("||-------------------------------------------------||");
                    System.out.println();
                    System.out.println();

                    op2 = sc.nextInt();
                    switch (op2){
                        case 1:
                            criarUsuario(sc);
                            break;

                        case 2:
                            criarServico(sc);
                            break;

                        case 3:
                            criarSala(sc);
                            break;
                        
                        case 0:
                            break;
                    }

                    break;

                case 2:
                    //ATENDIMENTO
                    System.out.println();
                    System.out.println("||-------------------------------------------------||");
                    System.out.println("||                   ATENDIMENTO                   ||");
                    System.out.println("||-------------------------------------------------||");
                    System.out.println("||                                                 ||");
                    System.out.println("|| Digite [1] para Agendar um Atendimento          ||");
                    System.out.println("||                                                 ||");
                    System.out.println("|| Digite [2] para Remarcar um Atendimento         ||");
                    System.out.println("||                                                 ||");
                    System.out.println("|| Digite [3] para Cancelar um Atendimento         ||");
                    System.out.println("||                                                 ||");
                    System.out.println("||-------------------------------------------------||");
                    System.out.println("||                                                 ||");
                    System.out.println("|| Digite [0] para Retornar ao Menu                ||");
                    System.out.println("||                                                 ||");
                    System.out.println("||-------------------------------------------------||");
                    System.out.println();
                    System.out.println();

                    op2 = sc.nextInt();
                    switch (op2){
                        case 1:
                            agendarAtendimento(sc);
                            break;
                
                        case 2:
                            remarcarAtendimento(sc);
                            break;
                
                        case 3:
                            cancelarAtendimento(sc);
                            break;

                        case 0:
                            break;
                    }

                    break;

                case 3:
                    //PROFISSIONAL
                    System.out.println();
                    System.out.println("||-------------------------------------------------||");
                    System.out.println("||               ÁREA DO PROFISSIONAL              ||");
                    System.out.println("||-------------------------------------------------||");
                    System.out.println("||                                                 ||");
                    System.out.println("|| Digite [1] para modificar Disponibilidade       ||");
                    System.out.println("||                                                 ||");
                    System.out.println("|| Digite [2] para Politica de Cancelamento        ||");
                    System.out.println("||                                                 ||");
                    System.out.println("||-------------------------------------------------||");
                    System.out.println("||                                                 ||");
                    System.out.println("|| Digite [0] para Retornar ao Menu                ||");
                    System.out.println("||                                                 ||");
                    System.out.println("||-------------------------------------------------||");
                    System.out.println();
                    System.out.println();

                    op2 = sc.nextInt();
                    switch (op2){
                        case 1:
                            modificarDisponibilidade(sc);
                            break;

                        case 2:
                            modificarPolitica(sc);
                            break;

                        case 0:
                            break;
                    }

                    break;
                
                case 4:
                    //IMPRESSÕES
                    System.out.println();
                    System.out.println("||-------------------------------------------------||");
                    System.out.println("||                    IMPRESSÃO                    ||");
                    System.out.println("||-------------------------------------------------||");
                    System.out.println("||                                                 ||");
                    System.out.println("|| Digite [1] para Imprimir Usuários               ||");
                    System.out.println("||                                                 ||");
                    System.out.println("|| Digite [2] para Imprimir Serviços               ||");
                    System.out.println("||                                                 ||");
                    System.out.println("|| Digite [3] para Imprimir Salas                  ||");
                    System.out.println("||                                                 ||");
                    System.out.println("|| Digite [4] para Imprimir Atendimentos           ||");
                    System.out.println("||                                                 ||");
                    System.out.println("||-------------------------------------------------||");
                    System.out.println("||                                                 ||");
                    System.out.println("|| Digite [0] para Retornar ao Menu                ||");
                    System.out.println("||                                                 ||");
                    System.out.println("||-------------------------------------------------||");
                    System.out.println();
                    System.out.println();

                    op2 = sc.nextInt();
                    switch (op2){
                        case 1:
                            exibirUsuarios(sc);
                            break;

                        case 2:
                            exibirServicos();
                            break;

                        case 3:
                            exibirSalas();
                            break;

                        case 4:
                            exibirAtendimentos(sc);
                            break;

                        case 0:
                            break;
                    }
            }

            if (op == 0){
                break;
            }
            System.out.println(); // Separando operacao dos relatorios

            // Varre lista de notificacoes para remover as antigas
            numNotif = notifPrevistas.size();
            for (i=0; i < numNotif; i++) {
                notif = notifPrevistas.get(i);

                // Verifica se deve enviar a notificacao
                if (!notif.getAlarme().isAfter(instante)) {
                    notif.setEstado(EstadoNotificacao.ENVIADA);
                    notif.imprimirDados();
                    System.out.println();
                }

                // Caso tenha sido enviada ou cancelada
                if (!notif.getEstado().equals(EstadoNotificacao.PREVISTA)) {
                    notifPrevistas.remove(i);

                    i--;
                    numNotif--;
                }
            }

            // Varre hash de atendimentos para verificar os realizados
            for (int keyAtend : hashAtends.keySet()) {
                atend = hashAtends.get(keyAtend);

                if (!atend.getReserva().getInicio().isAfter(instante)) {
                    serv = atend.getServico();
                    lucro = serv.getPreco() - serv.getCusto();

                    atend.setStatus(EnumStatsAg.REALIZADO);
                    if (lucro < 0)
                        atend.getProfissional().addComissao(0f);
                    else
                        atend.getProfissional().addComissao(lucro);
                    atend.exibirAtendimento();
                    System.out.println();

                    hashAtends.remove(keyAtend);
                    atendRealizados.add(atend);
                }
            }
        }

        sc.close();
    }



    public static void criarUsuario(Scanner sc) {
        int       op;
        String    nome, telefone, email;
        LocalDate dtNsc;
        Usuario   usr;

        try {
            // Escolha do tipo de usuario

            System.out.println();
            System.out.println("||-------------------------------------------------||");
            System.out.println("||                CRIAÇÃO DE USUÁRIO               ||");
            System.out.println("||-------------------------------------------------||");
            System.out.println("||                                                 ||");
            System.out.println("|| Digite [0] para Criar Cliente                   ||");
            System.out.println("||                                                 ||");
            System.out.println("|| Digite [1] para Criar Profissional              ||");
            System.out.println("||                                                 ||");
            System.out.println("|| Digite [2] para Criar Admin                     ||");
            System.out.println("||                                                 ||");
            System.out.println("||-------------------------------------------------||");
            System.out.println("||                                                 ||");
            System.out.println("|| Digite [4] para Retornar ao Menu                ||");
            System.out.println("||                                                 ||");
            System.out.println("||-------------------------------------------------||");
            System.out.println();
            System.out.println();

            op = sc.nextInt();
            sc.nextLine(); // Limpando a linha com '\n'
            if ((op < 0) || (op > 2))
                return;

            // Leitura dos atributos comuns
            System.out.println("|| INSIRA O NOME DO USUÁRIO:                       ||");
            nome = sc.nextLine();
            System.out.println("|| INSIRA A DATA DE NASCIMENTO (DD/MM/AAAA)        ||");
            dtNsc = LocalDate.parse(sc.nextLine(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            System.out.println("|| INSIRA O TELEFONE DE CONTATO                    ||");
            telefone = sc.nextLine();
            System.out.println("|| INSIRA O E-MAIL DO USUÁRIO                      ||");
            email = sc.nextLine();

            // Criacao do objeto apropriado
            switch (op) {
                case 0:
                    usr = new Cliente(nome, dtNsc, telefone, email);
                    hashClients.put(usr.getId(), (Cliente)usr);
                    break;

                case 1:
                    // Coleta de dados adicionais
                    int inscricao;
                    float salario;
                    System.out.println("|| INSIRA A INSCRIÇÃO DO PROFISSIONAL              ||");
                    inscricao = sc.nextInt();
                    System.out.println("|| INSIRA O SALÁRIO   DO PROFISSIONAL              ||");
                    salario = sc.nextFloat();

                    usr = new Profissional(nome, dtNsc, telefone, email, inscricao, salario); 
                    hashPros.put(usr.getId(), (Profissional)usr);

                    // Oferece modificacoes na mesma iteracao
                    boolean mod;
                    System.out.println("|| DESEJA MODIFICAR A DISPONIBILIDADE DO PROFISSIONAL?  ||");
                    mod = sc.nextBoolean();
                    if (mod)
                        modificarDisponibilidadeInterno((Profissional)usr, sc);

                    System.out.println("|| DESEJA MODIFICAR A POLITICA DE CANCELAMENTO?     ||");
                    mod = sc.nextBoolean();
                    if (mod)
                        modificarPoliticaInterno((Profissional)usr, sc);
                    break;

                case 2:
                    usr = new Administrador(nome, dtNsc, telefone, email);
                    hashAdmins.put(usr.getId(), (Administrador)usr);
            }

            System.out.println("Usuario cadastrado!");
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }


    public static void criarServico(Scanner sc) {
        int           duracao;
        float         preco, custo;
        LocalDate     inicioVigencia;
        ModeloServico modelo;
        Sala          sala;
        TreeMap<LocalDate,Servico> treeServs;
        
        try {
            // Leitura dos atributos
            System.out.println("|| INSIRA A DURAÇÃO DO SERVIÇO:                    ||");
            duracao = sc.nextInt();
            System.out.println("|| INSIRA O PREÇO DE VENDA DO SERVIÇO:             ||");
            preco = sc.nextFloat();
            System.out.println("|| INSIRA O CUSTO PARA EXECUTAR O SERVIÇO:         ||");
            custo = sc.nextFloat();
            sc.nextLine(); // Limpando a linha com '\n'
            System.out.println("|| INSIRA A DATA DE INÍCIO DE VIGÊNCIA (DD/MM/AAAA) ||");
            inicioVigencia = LocalDate.parse(sc.nextLine(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            System.out.println("|| INSIRA O MODELO DO SERVIÇO:                     ||");
            modelo = ModeloServico.getEnum(sc.nextLine());
            System.out.println("|| INSIRA O ID DA SALA PARA O SERVIÇO:             ||");
            sala = hashSalas.get(sc.nextInt());

            // Tenta incluir no registro de servicos
            treeServs = arrayServs.get(modelo.ordinal());
            if (treeServs.containsKey(inicioVigencia) && !inicioVigencia.isAfter(instante.toLocalDate()))
                throw new Exception("Nao se pode substituir um servico em vigencia.");
        
            treeServs.put(inicioVigencia, new Servico(duracao, preco, custo, inicioVigencia, modelo, sala));
            System.out.println("Servico cadastrado!");
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void criarSala(Scanner sc) {
        try {
            System.out.println("|| A SALA ESTÁ UTILIZÁVEL? (true/false)            ||");  
            boolean utilizavel = sc.nextBoolean();
            Sala novaSala = new Sala(utilizavel);
            hashSalas.put(novaSala.getId(), novaSala);
            System.out.println("|| SALA ID [" +novaSala.getId() + "] CADASTRADA                          ||");
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static Reserva criarReserva(LocalDateTime inicio, int duracao, Profissional pro, Sala sala) throws Exception {
        LocalDateTime fim = inicio.plusMinutes(duracao);
       
        // System.out.println(inicio.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.forLanguageTag("pt-BR")));
        DiaSemana dia = DiaSemana.converter(inicio.getDayOfWeek());
        Reserva res = new Reserva(inicio, fim, dia, pro, sala);
        addReservaComum(res);

        return res;
    }

    public static void addReservaComum(Reserva res) throws Exception {
        res.getProfissional().addReserva(res);
        res.getSala().setReservas(res);
    }

    public static void removeReservaComum(Reserva res) throws Exception {
        res.getProfissional().removeReserva(res);
        res.getSala().removeReserva(res);
    }



    // TO-DO: CRIAR NOTIFICACAO

    public static void agendarAtendimento(Scanner sc) {
        int idClient, idPro;
        String modelo;
        LocalDateTime inicio;

        Cliente cliente;
        Profissional pro;
        TreeMap<LocalDate,Servico> treeServs;
        LocalDate chaveServ;
        Servico servico;
        Sala sala;
        Reserva reserva;
        Atendimento atend;

        try {
            // Leitura dos atributos
            System.out.println("|| INSIRA O ID DO CLIENTE:                         ||");
            idClient = sc.nextInt();
            sc.nextLine(); // Limpando a linha com '\n'
            cliente = hashClients.get(idClient);
            if (cliente == null)
                throw new Exception("Cliente nao encontrado.");

            System.out.println("|| INSIRA O MODELO DO SERVIÇO:                     ||");
            modelo = sc.nextLine();
            treeServs = arrayServs.get(ModeloServico.getEnum(modelo).ordinal());
            chaveServ = treeServs.floorKey(LocalDate.now());
            if (chaveServ == null)
                throw new Exception("Servico nao eh prestado.");
            servico = treeServs.get(chaveServ);

            // TO-DO: VERIFICAR DESEJO E IMPRIMIR LISTA DE PROFISSIONAIS DISPONIVEIS 
            System.out.println("Profissionais disponiveis:");
            for(Integer key : hashPros.keySet()){
                pro = hashPros.get(key);
                if (pro.isDisponivel() && pro.getServicosHash().contains(servico)){
                    pro.exibirProfissional();
                }
                System.out.println();
            }
            System.out.println();

            System.out.println("|| INSIRA O ID DO PROFISSIONAL:                    ||");
            System.out.println("|| Digite [0] PARA CANCELAR                        ||");
            idPro = sc.nextInt();
            sc.nextLine(); // Limpando a linha com '\n'
            if (idPro <= 0)
                return;
            pro = hashPros.get(idPro);
            if (pro == null)
                throw new Exception("Profissional nao encontrado.");
            if (!pro.getServicosHash().contains(servico))
                throw new Exception("Profissional nao realiza esse servico.");

            System.out.println("|| INSIRA O HORÁRIO (DD/MM/AAAA HH:mm):         ||");
            inicio = LocalDateTime.parse(sc.nextLine(), DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));



            // Tenta inserir Reserva na lista
            sala = servico.getSala();

            reserva = criarReserva(inicio, servico.getDuracao(),pro, sala);

            // Insere Atendimento na lista
            atend = new Atendimento(cliente, servico, pro, reserva);
            cliente.addAtendimento(atend);
            hashAtends.put(atend.getId(), atend);

            // TO-DO: CRIAR NOTIFICACOES
            
            System.out.println("Atendimento agendado!");
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void remarcarAtendimento(Scanner sc){
        int id;
        Atendimento atend;
        LocalDateTime iniAntigo, fimAntigo, iniNovo;
        DiaSemana diaAntigo;

        try {
            // Identifica Atendimento a remarcar
            System.out.println("|| INSIRA O ID DO ATENDIMENTO:                  ||");
            id = sc.nextInt();
            sc.nextLine(); // Limpando a linha com '\n'
            atend = hashAtends.get(id);
            if (atend == null)
                throw new Exception("Atendimento nao encontrado.");
            
            // Remove Reserva atual para nao interferir
            // Tambem recupera os atributos atuais para uso eventual
            Reserva res = atend.getReserva();
            removeReservaComum(res);
            iniAntigo = res.getInicio();
            fimAntigo = res.getFim();
            diaAntigo = res.getDia();

            // Redefine atributos temporais da Reserva
            System.out.println("|| INSIRA O NOVO HORARIO: (DD/MM/AAAA HH:mm)    ||");
            iniNovo = LocalDateTime.parse(sc.nextLine(), DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
            res.setInicio(iniNovo);
            res.setFim(iniNovo.plusMinutes(atend.getServico().getDuracao()));
            res.setDia(DiaSemana.getEnum(iniNovo.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.forLanguageTag("pt-BR"))));

            // Tenta reinserir Reserva na lista
            try {
                addReservaComum(res);

                // TO-DO: REDEFINIR OU CANCELAR E CRIAR NOTIFICACOES

                System.out.println("Atendimento remarcado!");
            }
            catch (Exception e) {
                System.out.println(e);
                System.out.println("|| DESEJA RESTAURAR O ATENDIMENTO ORIGINAL? ||");
                boolean op = sc.nextBoolean();

                if (op) {
                    res.setInicio(iniAntigo);
                    res.setFim(fimAntigo);
                    res.setDia(diaAntigo);
                    
                    addReservaComum(res);
                }
                else {
                    cancelarAtendimentoInterno(atend);
                }
            }
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void cancelarAtendimento(Scanner sc){
        int id;
        Atendimento atend;

        try {
            // Identifica Atendimento a cancelar
            System.out.println("|| INSIRA O ID DO ATENDIMENTO :                    ||");
            id = sc.nextInt();
            atend = hashAtends.get(id);
            if (atend == null)
                throw new Exception("Atendimento nao encontrado.");

            // Remove Reserva atual para nao interferir
            removeReservaComum(atend.getReserva());

            cancelarAtendimentoInterno(atend);
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void cancelarAtendimentoInterno(Atendimento atend) throws Exception {
        // Cria Cancelamento para verificar compensacao
        Profissional pro = atend.getProfissional();
        atend.setCancelamento(new Cancelamento(atend, pro.getCancelamento()));
        pro.addComissao(atend.getMulta());

        // Remove Atendimento da lista
        hashAtends.remove(atend.getId());
        atendCancelados.add(atend);

        // TO-DO: CANCELAR NOTIFICACOES

        System.out.println("Atendimento cancelado!");
    }



    public static void addEscalaProfissional(Profissional pro, Scanner sc) {
        int op;

        do {
            try {
                // Leitura dos atributos
                System.out.println("|| INSIRA O DIA DA SEMANA DA ESCALA:               ||");
                DiaSemana dia = DiaSemana.getEnum(sc.nextLine());

                System.out.println("|| INSIRA O HORÁRIO INICIAL: (HH:mm)               ||");
                LocalTime inicio = LocalTime.parse(sc.nextLine(), DateTimeFormatter.ofPattern("HH:mm"));

                System.out.println("|| INSIRA O HORÁRIO FINAL: (HH:mm)                 ||");
                LocalTime fim = LocalTime.parse(sc.nextLine(), DateTimeFormatter.ofPattern("HH:mm"));

                pro.addEscala(new Escala(inicio, fim, dia));
            }
            catch (Exception e) {
                System.out.println(e);
            }

            // TO-DO: ALTERAR FORMATO
            System.out.println("|| DIGITE [1] PARA ADICIONAR OUTRA ESCALA          ||");
            System.out.println("|| Digite [0] PARA FINALIZAR                       ||");
            op = sc.nextInt();
        } while (op == 1);
    }

    public static void removeEscalaProfissional(Profissional pro, Scanner sc) {
        int op;

        do {
            // TO-DO: ABORTAR SE NAO HA ESCALAS

            try {
                System.out.println("|| INSIRA O DIA DA SEMANA DA ESCALA:               ||");
                DiaSemana dia = DiaSemana.getEnum(sc.nextLine());
                // TO-DO: REMOCAO DE ESCALA
                System.out.println("Escala removida!");
            }
            catch (Exception e) {
                System.out.println(e);
            }

            // TO-DO: ALTERAR FORMATO
            System.out.println("|| DIGITE [1] PARA ADICIONAR OUTRO ESCALA          ||");
            System.out.println("|| Digite [0] PARA FINALIZAR                       ||");
            op = sc.nextInt();
        }
        while (op == 1);
    }

    public static void addServicoProfissional(Profissional pro, Scanner sc) {
        int op;
        LocalDate diaAtual = instante.toLocalDate();

        do {
            try {
                System.out.println("|| INSIRA O MODELO DO SERVICO                        ||");
                String modeloStr = sc.nextLine();
                ModeloServico modelo = ModeloServico.getEnum(modeloStr);
                if (modelo == null) {
                    throw new Exception("Servico nao existe");
                }

                TreeMap<LocalDate,Servico> treeServs = arrayServs.get(modelo.ordinal());
                pro.addServico(treeServs.get(treeServs.floorKey(diaAtual)));
                System.out.println("Servico adicionado!");
            }
            catch (Exception e) {
                System.out.println(e);
            }

            // TO-DO: ALTERAR FORMATO
            System.out.println("|| DIGITE [1] PARA ADICIONAR OUTRO SERVICO         ||");
            System.out.println("|| Digite [0] PARA FINALIZAR                       ||");
            op = sc.nextInt(); 
            sc.nextLine(); // Limpando a linha com '\n'
        } while (op == 1);
    }

    public static void removeServicoProfissional(Profissional pro, Scanner sc) {
        int op;

        do {
            // TO-DO: ABORTAR SE NAO HA SERVICOS

            try {
                System.out.println("|| INSIRA O MODELO DO SERVIÇO:                     ||");
                String modeloStr = sc.nextLine();
                ModeloServico modelo = ModeloServico.getEnum(modeloStr);
                if (modelo == null) {
                    throw new Exception("Servico nao existe");
                }

                // TO-DO: REMOCAO DE SERVICO
                System.out.println("Servico removido!");
            }
            catch (Exception e) {
                System.out.println(e);
            }

            // TO-DO: ALTERAR FORMATO
            System.out.println("|| DIGITE [1] PARA REMOVER OUTRO SERVICO            ||");
            System.out.println("|| Digite [0] PARA FINALIZAR                        ||");
            op = sc.nextInt(); 
            sc.nextLine(); // Limpando a linha com '\n'
        } while (op == 1);
    }

    public static void modificarDisponibilidade(Scanner sc) {
        int id;
        Profissional pro;

        try {
            // Identifica Profissional a manipular
            System.out.println("|| INSIRA O ID DO PROFISSIONAL:                    ||");
            id = sc.nextInt();
            pro = hashPros.get(id);
            if (pro == null)
                throw new Exception("Profissional nao encontrado.");

            modificarDisponibilidadeInterno(pro, sc);
            System.out.println("Disponibilidade atualizada!");
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void modificarDisponibilidadeInterno(Profissional pro, Scanner sc) {
        boolean op;

        try {
            System.out.println("|| DEFINA A DISPONIBILIDADE DO PROFISSIONAL:            ||");
            op = sc.nextBoolean();
            pro.setDisponivel(op);

            System.out.println("|| DESEJA ADICIONAR UMA ESCALA AO PROFISSIONAL?         ||");
            op = sc.nextBoolean();
            sc.nextLine(); // Limpando a linha com '\n'
            if (op)
                addEscalaProfissional(pro, sc);

            System.out.println("|| DESEJA REMOVER UMA ESCALA DO PROFISSIONAL?           ||");
            op = sc.nextBoolean();
            sc.nextLine(); // Limpando a linha com '\n'
            if (op)
                removeEscalaProfissional(pro, sc);

            System.out.println("|| DESEJA ADICIONAR UM SERVIÇO AO PROFISSIONAL?         ||");
            op = sc.nextBoolean();
            sc.nextLine(); // Limpando a linha com '\n'
            if (op)
                addServicoProfissional(pro, sc);

            System.out.println("|| DESEJA REMOVER UM SERVIÇO DO PROFISSIONAL?           ||");
            op = sc.nextBoolean();
            sc.nextLine(); // Limpando a linha com '\n'
            if (op)
                removeServicoProfissional(pro, sc);
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void modificarPolitica(Scanner sc) {
        int id;
        Profissional pro;

        try {
            // Identifica Profissional a manipular
            System.out.println("Insira o id do profissional.");
            id = sc.nextInt();
            pro = hashPros.get(id);
            if (pro == null)
                throw new Exception("Profissional nao encontrado.");

            modificarPoliticaInterno(pro, sc);
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void modificarPoliticaInterno(Profissional pro, Scanner sc){
        try {
            // Leitura dos atributos
            System.out.println("|| INSIRA O PRAZO DE CANCELAMENTO, EM MINUTOS:     ||");
            int prazo = sc.nextInt();
            System.out.println("|| INSIRA O VALOR DA MULTA:                        ||");
            float multa = sc.nextFloat();

            // Atualiza politica de cancelamento
            pro.setCancelamento(new Politica(prazo, multa));
            System.out.println("Politica de cancelamento atualizada!");
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void exibirUsuarios(Scanner sc) {

        System.out.println();
        System.out.println("||-------------------------------------------------||");
        System.out.println("||               IMPRESSÃO DE USUÁRIO              ||");
        System.out.println("||-------------------------------------------------||");
        System.out.println("||                                                 ||");
        System.out.println("|| Digite [0] para Imprimir Todos os Usuários      ||");
        System.out.println("||                                                 ||");
        System.out.println("|| Digite [1] para Imprimir Clientes               ||");
        System.out.println("||                                                 ||");
        System.out.println("|| Digite [2] para Imprimir Profissionais          ||");
        System.out.println("||                                                 ||");
        System.out.println("|| Digite [3] para Imprimir Administradores        ||");
        System.out.println("||                                                 ||");
        System.out.println("||-------------------------------------------------||");
        System.out.println("||                                                 ||");
        System.out.println("|| Digite [4] para Retornar ao Menu                ||");
        System.out.println("||                                                 ||");
        System.out.println("||-------------------------------------------------||");
        System.out.println();
        System.out.println();

        int op = sc.nextInt();
        if ((op < 0) || (op > 3))
            return;

        if(op == 0){
            System.out.println("||");
            System.out.println("|| TOTAL DE USUÁRIOS CADASTRADOS " +Usuario.getNumUsuario());
            System.out.println("||");
            System.out.println();
        }

        if (op == 0 || op == 1){
            System.out.println("||");
            System.out.println("|| CLIENTES:");

            Cliente cliente;
            for (Integer key : hashClients.keySet()){
                cliente = hashClients.get(key);
                cliente.exibirCliente();
                System.out.println();
            }
            System.out.println();
        }

        if (op == 0 || op == 2) {
            System.out.println("||");
            System.out.println("|| PROFISSIONAIS:");

            Profissional pro;
            for (Integer key : hashPros.keySet()){
                pro = hashPros.get(key);
                pro.exibirProfissional();
                System.out.println();
            }
            System.out.println();
        }

        if (op == 0 || op == 3) {
            System.out.println("||");
            System.out.println("|| ADMINISTRADORES:");

            Administrador admin;
            for (Integer key : hashAdmins.keySet()){
                admin = hashAdmins.get(key);
                admin.exibirAdiministrador();
                System.out.println();
            }
            System.out.println();
        }

        System.out.println();

    }

    public static void exibirServicos() {
        System.out.println("||");
        System.out.println("|| SERVIÇOS DISPONÍVEIS:");
        
        Servico   serv;
        LocalDate dia = instante.toLocalDate(), chaveServ;
        for (TreeMap<LocalDate,Servico> map : arrayServs) {
            chaveServ = map.floorKey(dia);
            if (chaveServ != null) {
                serv = map.get(chaveServ);
                serv.exibirServico();
                System.out.println();
            }
        }
    }

    public static void exibirSalas() {
        System.out.println("||");
        System.out.println("|| SALAS:");

        Sala sala;
        for (Integer key : hashSalas.keySet()){
            sala = hashSalas.get(key);
            sala.exibirSala();
            System.out.println();
        }
    }

    public static void exibirAtendimentos(Scanner sc) {
        System.out.println();
        System.out.println("||-------------------------------------------------||");
        System.out.println("||             IMPRESSÃO DE ATENDIMENTO            ||");
        System.out.println("||-------------------------------------------------||");
        System.out.println("||                                                 ||");
        System.out.println("|| Digite [0] para Imprimir Todos os Atendimentos  ||");
        System.out.println("||                                                 ||");
        System.out.println("|| Digite [1] para Imprimir Atendimentos Agendados ||");
        System.out.println("||                                                 ||");
        System.out.println("|| Digite [2] para Imprimir Atendimentos Realizados||");
        System.out.println("||                                                 ||");
        System.out.println("|| Digite [3] para Imprimir Atendimentos Cancelados||");
        System.out.println("||                                                 ||");
        System.out.println("||-------------------------------------------------||");
        System.out.println("||                                                 ||");
        System.out.println("|| Digite [4] para Retornar ao Menu                ||");
        System.out.println("||                                                 ||");
        System.out.println("||-------------------------------------------------||");
        System.out.println();
        System.out.println();

        int op = sc.nextInt();
        if ((op < 0) || (op > 3))
            return;

        if (op == 0) {
            System.out.println("||");
            System.out.println("|| TOTAL DE ATENDIMENTOS: "+Atendimento.getIdsetter());
            System.out.println("||");
            System.out.println();
        }

        if ((op == 0) || (op == 1)) {
            System.out.println("||");
            System.out.println("ATENDIMENTOS AGENDADOS:");
        
            Atendimento atend;
            for (Integer key : hashAtends.keySet()) {
                atend = hashAtends.get(key);
                atend.exibirAtendimento();
                System.out.println();
            }
        }

        if ((op == 0) || (op == 2)) {
            System.out.println("||");
            System.out.println("ATENDIMENTOS REALIZADOS:");

            for (Atendimento atend : atendRealizados) {
                atend.exibirAtendimento();
                System.out.println();
            }
        }

        if ((op == 0) || (op == 3)) {
            System.out.println("||");
            System.out.println("ATENDIMENTOS CANCELADOS:");

            for (Atendimento atend : atendCancelados) {
                atend.exibirAtendimento();
                System.out.println();
            }
        }
    }
}
