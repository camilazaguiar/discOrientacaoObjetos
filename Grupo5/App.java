import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Endereco addr_petshop = new Endereco("Rua do Petshop", "Cidade do Petshop");
        Petshop petshop = new Petshop("Lar dos Animais", addr_petshop, "999888877");
        petshop.imprimirDadosPetshop();

        Administrador adm = new Administrador("Pedro", "111", "33001122", LocalDate.of(1999, 02, 21), 15300.00, "Manhã", 20, petshop);

        try (Scanner sc = new Scanner(System.in)) {
            int opcao;
            do {
                petshop.imprimeMenu();
                opcao = sc.nextInt();
                sc.nextLine(); // consumir quebra de linha
                
                switch (opcao) {
                    case 1 -> petshop.imprimirDadosPetshop();
                    case 2 -> {
                        System.out.print("Digite o nome do serviço: ");
                        String nomeServico = sc.nextLine();
                        try {
                            petshop.consultarServicos(nomeServico);
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    case 3 -> {
                        try {
                            petshop.listarPetsParaAdocao();
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    case 4 -> {
                        try {
                            petshop.listarTodosOsServicos();
                        } catch (Exception e) {
                            System.err.println(e.getMessage());
                        }
                    }
                    case 5 -> {
                        try {
                             System.out.println("\n--- Cadastro do Profissional ---");
        
                            System.out.print("Nome: ");
                            String nomeProf = sc.nextLine();
                            
                            System.out.print("CPF: ");
                            String cpfProf = sc.nextLine();
                            
                            System.out.print("Telefone: ");
                            String telProf = sc.nextLine();
                            
                            System.out.print("Data de nascimento (dd/MM/yyyy): ");
                            String dataNascStr = sc.nextLine();
                            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                            LocalDate dataNascProf = LocalDate.parse(dataNascStr, fmt); // converte String para LocalDate
                            
                            System.out.print("Salário: ");
                            Double salarioProf = sc.nextDouble();
                            sc.nextLine(); // consome o \n
                            
                            System.out.print("Expediente (ex.: 08h-18h): ");
                            String expedienteProf = sc.nextLine();
                            
                            System.out.print("Especialidade (ex.: Veterinário, Tosador): ");
                            String especialidadeProf = sc.nextLine();
                            
                            Profissional profissional = new Profissional(
                                    nomeProf,
                                    cpfProf,
                                    telProf,
                                    dataNascProf,
                                    salarioProf,
                                    expedienteProf,
                                    especialidadeProf
                            );
                            
                            adm.cadastrarProfissional(profissional);
                            System.out.println("Profissional cadastrado!");
                        } catch (Exception e) {
                            System.err.println(e.getMessage());
                        }
                    }
                    case 6 -> {
                        try {
                            System.out.println("\n--- Cadastro do Animal ---");
                            
                            final int GATO = 0;
                            final int CAO = 1;
                            System.out.println("Gato ou Cão:\n" + GATO + " - Gato\n" + CAO + " - Cão\nEscolha: ");
                            Integer tipo = sc.nextInt();
                            sc.nextLine();
                            
                            System.out.print("Nome: ");
                            String nomeAnimal = sc.nextLine();
                            
                            System.out.print("Peso: ");
                            Double pesoAnimal = sc.nextDouble();
                            sc.nextLine(); // consome o \n
                            
                            System.out.print("Sexo: ");
                            String sexoAnimal = sc.nextLine();
                            
                            System.out.print("Raça: ");
                            String racaAnimal = sc.nextLine();
                            
                            System.out.print("Data de nascimento (dd/MM/yyyy): ");
                            String dataNascStrAnimal = sc.nextLine();
                            DateTimeFormatter fmtAnimal = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                            LocalDate dataNascAnimal = LocalDate.parse(dataNascStrAnimal, fmtAnimal); // converte String para LocalDate
                            
                            Boolean adotado;
                            do{
                                System.out.print("Adotado - (y/n): ");
                                String opt_adotado = sc.nextLine();
                                if(opt_adotado.toLowerCase().equals("y")){
                                    adotado = true;
                                    break;
                                }else if(opt_adotado.toLowerCase().equals("n")){
                                    adotado = false;
                                    break;
                                }
                                System.out.println("Escreva apenas y para sim/ n para não!");
                            }while(true);
                            
                            if(tipo == GATO){
                                Gato cat = new Gato(
                                        nomeAnimal,
                                        pesoAnimal,
                                        sexoAnimal,
                                        racaAnimal,
                                        dataNascAnimal,
                                        adotado);
                                
                                petshop.cadastraAnimal(cat);
                                if(adotado == true){//tem cuidador
                                    Cuidador owner = petshop.auxiliaCadastroCuidadorPetshop(sc);
                                    owner.adicionarAnimal(cat);
                                }

                            }else if(tipo == CAO){
                                Cachorro dog = new Cachorro(
                                        nomeAnimal,
                                        pesoAnimal,
                                        sexoAnimal,
                                        racaAnimal,
                                        dataNascAnimal,
                                        adotado);
                                
                                petshop.cadastraAnimal(dog);
                                if(adotado == true){//tem cuidador
                                    Cuidador owner = petshop.auxiliaCadastroCuidadorPetshop(sc);
                                    owner.adicionarAnimal(dog);
                                }
                            }
                            
                            System.out.println("Animal cadastrado!");
                        }
                        catch(Exception e) {
                            System.err.println(e.getMessage());
                        }
                    }
                    case 7 -> {
                        try {
                            System.out.println("\n--- Solicitação de Serviço ---");

                            System.out.print("Data do Serviço (dd/MM/yyyy): ");
                            String dataStrServ = sc.nextLine();
                            DateTimeFormatter fmtServ = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                            LocalDate dataServ = LocalDate.parse(dataStrServ, fmtServ);

                            System.out.print("Busca cuidador por cadastro (-1 para adoção): ");
                            String buscaCuidador = sc.nextLine();

                            Cuidador cuidador = null;
                            if(!buscaCuidador.equals("-1")){
                                cuidador = petshop.buscaCuidadorPetShop(buscaCuidador);
                            }else{
                                cuidador = petshop.auxiliaCadastroCuidadorPetshop(sc);
                            }

                            System.out.print("Busca animal por nome: ");
                            String nomeAnimal = sc.nextLine();
                            Animal animal;
                            if(!buscaCuidador.equals("-1")){//Se for adocao, então o cuidador não vai ter o animal
                                animal = cuidador.buscaAnimalCuidadorPeloNome(nomeAnimal);
                            }else{
                                animal = petshop.buscaAnimalPetShop(nomeAnimal);
                            }

                            System.out.print("Descrição do serviço: ");
                            String descricaoServ = sc.nextLine();

                            System.out.println("Tipo do Serviço:");
                            System.out.println("1 - Adoção");
                            System.out.println("2 - Banho e Tosa");
                            System.out.println("3 - Notificação");
                            System.out.print("Escolha: ");
                            int tipo = sc.nextInt();
                            sc.nextLine();

                            TipoServicoEnum tipoEnum = switch (tipo) {
                                case 1 -> TipoServicoEnum.ADOCAO;
                                case 2 -> TipoServicoEnum.BANHO_TOSA;
                                case 3 -> TipoServicoEnum.NOTIFICACAO;
                                default -> throw new IllegalArgumentException("Tipo inválido.");
                            };

                            System.out.print("CPF do funcionário executor: ");
                            String cpfProf = sc.nextLine();
                            Profissional profissional = petshop.buscarProfissional(cpfProf);

                            SolicitacaoServico solicitacao = new SolicitacaoServico(
                                    tipoEnum,
                                    animal,
                                    cuidador,
                                    descricaoServ,
                                    dataServ
                            );

                            Servico servico = adm.criarServico(solicitacao, profissional);
                            adm.cadastrarServico(servico);
                            System.out.println("Serviço criado e registrado com sucesso!");
                            /* Aprovando a Adocao */
                            if(tipoEnum.equals(TipoServicoEnum.ADOCAO)){
                                adm.aprovaAdocaoAdmin((Adocao) servico);
                            }

                            /* Cancelando a adocao*/
                            // if(tipoEnum.equals(TipoServicoEnum.ADOCAO)){
                            //     adm.cancelaAdocaoAdmin((Adocao) servico);
                            // }
                        }
                        catch (Exception e) {
                            System.out.println("Erro ao criar serviço: " + e.getMessage());
                        }
                    }
                    case 8 -> {
                        try{
                            System.out.println("\n--- Notificar Chegada de Pet ---");
                            System.out.print("Digite o nome do animal para notificar: ");
                            String nomePetNotificacao = sc.nextLine();
        
                            Animal animalParaNotificar = petshop.buscaAnimalPetShop(nomePetNotificacao);
                            
                            if(!animalParaNotificar.isAdotado()){
                                petshop.notificarTodosCuidadores(animalParaNotificar);
                
                                System.out.println("Notificações enviadas com sucesso!");
                            }else{
                                System.out.println("Animal já adotado! Não é possível notificar outros cuidadores!");
                            }
                        }catch(Exception e){
                            System.out.println("Erro ao notificar: " + e.getMessage());
                        }
                    }
                }
                
            }
            while(opcao != 0);
        }
        catch(Exception e) {
            System.err.println(e.getMessage());
        }
    }
}