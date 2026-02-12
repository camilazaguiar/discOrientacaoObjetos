public final class Endereco {
    private String rua;
    private String cidade;
    
    public String getRua(){
        return rua;
    }

    public void setRua(String rua){
        this.rua = rua;
    }

    public String getCidade(){
        return cidade;
    }

    public void setCidade(String cidade){
        this.cidade = cidade;
    }

    public Endereco(String rua, String cidade){
        setRua(rua);
        setCidade(cidade);
    }

    public void imprimeEndereco(){
        System.out.println("Rua: " + getRua());
        System.out.println("Cidade: " + getCidade());
    }
}
