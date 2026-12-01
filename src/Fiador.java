public class Fiador extends Pessoa {

    private Double rendaMensal;
    private Boolean possuiImovel;
    private boolean nomeLimpo;

    public Fiador (String nome, String cpf, String telefone,
                   Double rendaMensal, Boolean possuiImovel, boolean nomeLimpo) {
        super(nome, cpf, telefone);
        this.rendaMensal = rendaMensal;
        this.nomeLimpo = nomeLimpo;
        this.possuiImovel = possuiImovel;
    }
    public Fiador (String nome, String cpf, String telefone, boolean nomeLimpo){
        this(nome, cpf, telefone, null, null, nomeLimpo);
    }

    public Double getRendaMensal(){
        return rendaMensal;
    }
    public void setRendaMensal(Double rendaMensal){
        this.rendaMensal = rendaMensal;
    }
    public Boolean getPossuiImovel(){
        return possuiImovel;
    }
    public void setPossuiImovel(Boolean possuiImovel){
        this.possuiImovel = possuiImovel;
    }
    public Boolean getNomeLimpo(){
        return nomeLimpo;
    }
    public void setNomeLimpo(Boolean nomeLimpo){
        this.nomeLimpo = nomeLimpo;
    }
}