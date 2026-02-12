public class Politica {
    private Integer prazo; //dias
    public Integer getPrazo() {
        return prazo;
    }
    public void setPrazo(Integer prazo) throws Exception{
        if(prazo<0) throw new Exception("O prazo não pode ser negativo");
        this.prazo = prazo;
    }

    private Float multa;
    public Float getMulta() {
        return multa;
    }
    public void setMulta(Float multa) {
        this.multa = multa;
    }

    public Politica(Integer prazo, Float multa) throws Exception{
        setPrazo(prazo);
        setMulta(multa);
    }

}
