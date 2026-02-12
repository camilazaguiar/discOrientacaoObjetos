import java.time.LocalDate;

public class Usuario {
    private int id;
    private String nome;
    private LocalDate dtNsc;
    private String telefone;
    private String email;
    private static int numUsuario = 0;


    public static int getNumUsuario() {
        return numUsuario;
    }
    public static void incrementarNumUsuario() {
        Usuario.numUsuario++;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }    
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public LocalDate getDtNsc() {
        return dtNsc;
    }
    public void setDtNsc(LocalDate dtNsc) {
        this.dtNsc = dtNsc;
    }
    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Usuario(String nome, LocalDate dtNsc, String telefone, String email){
        setDtNsc(dtNsc);
        setNome(nome);
        setTelefone(telefone);
        setEmail(email);
        incrementarNumUsuario();
        setId(getNumUsuario());
    }

    public void exibirDadosUsuario(){
        System.out.println("||");
        System.out.println("|| USUÁRIO " +getId() +":");
        System.out.println("|| NOME: " +getNome());
        System.out.println("|| DATA DE NASCIMENTO: " +getDtNsc());
        System.out.println("|| TELEFONE: " +getTelefone());
        System.out.println("|| E-MAIL: " +email);
        System.out.println("||");
    }

}
