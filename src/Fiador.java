public class Fiador extends Pessoa {

    private double rendaMensal;
    private boolean possuiImovel;
    private boolean nomeLimpo;

    public Fiador (String nome, String cpf, String telefone,
                   Double rendaMensal, Boolean possuiImovel, boolean nomeLimpo) {
        super(nome, cpf, telefone);
        this.rendaMensal = rendaMensal;
        this.nomeLimpo = nomeLimpo;
        this.possuiImovel = possuiImovel;
    }

    public double getRendaMensal(){
        return rendaMensal;
    }
    public void setRendaMensal(Double rendaMensal){
        this.rendaMensal = rendaMensal;
    }
    public boolean getPossuiImovel(){
        return possuiImovel;
    }
    public void setPossuiImovel(Boolean possuiImovel){
        this.possuiImovel = possuiImovel;
    }
    public boolean getNomeLimpo(){
        return nomeLimpo;
    }
    public void setNomeLimpo(Boolean nomeLimpo){
        this.nomeLimpo = nomeLimpo;
    }
}