import java.util.List;

public abstract class Imovel {
    private static int proximoCodigo = 1;
    private final int codigo;
    private boolean disponivel = true;
    private String tituloImovel;
    private String endereco;
    private Double areaTotal;
    private double valorAluguel;
    private String descCompleta;
    private List<Proprietario> proprietario;

    protected Imovel(String tituloImovel, String endereco, double valorAluguel, Double areaTotal,
                     String descCompleta, List<Proprietario> proprietario) {
        this.codigo = proximoCodigo++;
        this.tituloImovel = tituloImovel;
        this.endereco = endereco;
        this.valorAluguel = valorAluguel;
        this.areaTotal = areaTotal;
        this.descCompleta = descCompleta;
        this.proprietario = proprietario;
    }
    protected Imovel(String tituloImovel, String endereco, double valorAluguel,
                     String descCompleta, List<Proprietario> proprietario){
        this(tituloImovel, endereco, valorAluguel, null,
                descCompleta, proprietario);
    }

    public int getCodigo(){
        return codigo;
    }

    public List<Proprietario> getProprietarios(){
        return proprietario;
    }
    public void alterarProprietario(Proprietario atualProprietario, Proprietario novoProprietario){
        for (Proprietario p : proprietario){

        }
    }
    public void addProprietario(Proprietario proprietario){

    }
    public void removerProprietario(Proprietario proprietario){
        List<Proprietario> proprietariosAtuais = this.getProprietarios();
        for (Proprietario p : proprietariosAtuais){
            if (p.equals(proprietario) || ){

            }
        }
    }

    public String getTituloImovel() {
        return tituloImovel;
    }
    public void setTituloImovel(String tituloImovel) {
        this.tituloImovel = tituloImovel;
    }

    public String getEndereco() {
        return endereco;
    }
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Double getAreaTotal() {
        return areaTotal;
    }
    public void setAreaTotal(Double areaTotal) {
        this.areaTotal = areaTotal;
    }

    public double getValorAluguel() {
        return valorAluguel;
    }
    public void setValorAluguel(double valorAluguel) {
        this.valorAluguel = valorAluguel;
    }

    public boolean isDisponivel() {
        return disponivel;
    }
    public void setAlugado(){
        this.disponivel = false;
    }
    public void setDisponivel(){
        this.disponivel = true;
    }

    public String getDescCompleta() {
        return descCompleta;
    }
    public void setDescCompleta(String descCompleta) {
        this.descCompleta = descCompleta;
    }
}
