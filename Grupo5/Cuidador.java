import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class Cuidador extends Pessoa{ //dono do animal.
    private String cadastro;

    private final List<Animal> animais = new ArrayList<>(); //lists de animais do dono. 

    public String getCadastro() {
        return cadastro;
    }

    public void setCadastro(String cadastro) {
        this.cadastro = cadastro;
    }

    public List<Animal> getAnimais(){
        return animais;
    }

    public Cuidador(String nome, String cpf, String telefone, LocalDate dataNascimento, String cadastro) {
        super(nome, cpf, telefone, dataNascimento);
        setCadastro(cadastro);
    }

    public void adicionarAnimal(Animal animal) {
        this.animais.add(animal);
    }
    
    public void removerAnimal(Animal animal) {
        this.animais.remove(animal);
    }

    public Animal buscaAnimalCuidadorPeloNome(String key) throws Exception{
        for(Animal animal : animais){
            if(animal.getNome().equals(key)){
                return animal;
            }
        }

        throw new Exception("O cuidador não tem um animal com esse nome!");
    }
}
