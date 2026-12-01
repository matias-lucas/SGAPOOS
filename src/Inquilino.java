public class Inquilino extends Pessoa {

    private boolean nomeLimpo;

    public Inquilino(String nome, String cpf, String telefone, Double rendaMensal,  Boolean nomeLimpo){
        super(nome, cpf, telefone);
        this.nomeLimpo = nomeLimpo;
    }

    public Boolean getNomeLimpo(){
        return nomeLimpo;
    }
    public void setNomeLimpo(Boolean nomeLimpo){
        this.nomeLimpo = nomeLimpo;
    }
}
