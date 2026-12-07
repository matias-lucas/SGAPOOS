import java.util.List;

public class Comercial extends Imovel{
    public enum TiposComerciais {
        LOJA, SALA, GALPAO;
    }

    private TiposComerciais tipoImovel;
    private int qtdBanheiros;
    private int vagasEstacionamento;

    public Comercial(String tituloImovel, String endereco, double valorAluguel, Double areaTotal,
                     String descCompleta, List<Proprietario> proprietario,
                     TiposComerciais tipoImovel, int qtdBanheiros, int vagasEstacionamento) {
        super(tituloImovel, endereco, valorAluguel, areaTotal,  descCompleta, proprietario);
        this.tipoImovel = tipoImovel;
        this.qtdBanheiros = qtdBanheiros;
        this.vagasEstacionamento = vagasEstacionamento;
    }
    public Comercial(String tituloImovel, String endereco, double valorAluguel,     // Sem área informada
                     String descCompleta, List<Proprietario> proprietario,
                     TiposComerciais tipoImovel, int qtdBanheiros, int vagasEstacionamento) {
        this(tituloImovel, endereco, valorAluguel, null,
                descCompleta, proprietario,
                tipoImovel, qtdBanheiros, vagasEstacionamento);
    }
    public Comercial(String tituloImovel, String endereco, double valorAluguel,         // Sem área e sem descrição
                     List<Proprietario> proprietario,
                     TiposComerciais tipoImovel, int qtdBanheiros, int vagasEstacionamento){
        this(tituloImovel, endereco, valorAluguel, null, null,
                proprietario, tipoImovel, qtdBanheiros, vagasEstacionamento);
    }

    public TiposComerciais getTipoImovel() {
        return tipoImovel;
    }
    public void setTipoImovel(TiposComerciais tipoImovel) {
        this.tipoImovel = tipoImovel;
    }
    public int getQtdBanheiros() {
        return qtdBanheiros;
    }
    public void setQtdBanheiros(int qtdBanheiros) {
        this.qtdBanheiros = qtdBanheiros;
    }
    public int getVagasEstacionamento() {
        return vagasEstacionamento;

    }
    public void setVagasEstacionamento(int vagasEstacionamento) {
        this.vagasEstacionamento = vagasEstacionamento;
    }
}
