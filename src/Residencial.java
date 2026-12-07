import java.util.List;

public class Residencial extends Imovel {
    public enum TiposResidenciais{
        APARTAMENTO, CASA, KITNET;
    }

    private TiposResidenciais tipoImovel;
    private int qtdQuartos;
    private int qtdBanheiros;
    private int qtdVagasGaragem;

    public Residencial(String tituloImovel, String endereco, double valorAluguel, Double areaTotal,
                       String descCompleta, List<Proprietario> proprietario,
                       TiposResidenciais tipoImovel, int qtdQuartos, int qtdBanheiros, int qtdVagasGaragem) {
        super(tituloImovel, endereco, valorAluguel, areaTotal,  descCompleta, proprietario);
        this.tipoImovel = tipoImovel;
        this.qtdQuartos = qtdQuartos;
        this.qtdBanheiros = qtdBanheiros;
        this.qtdVagasGaragem = qtdVagasGaragem;
    }
    public Residencial(String tituloImovel, String endereco, double valorAluguel, // Sem área
                       String descCompleta, List<Proprietario> proprietario,
                       TiposResidenciais tipoImovel, int qtdQuartos, int qtdBanheiros, int qtdVagasGaragem) {
        this(tituloImovel, endereco, valorAluguel, null,
                descCompleta, proprietario,
                tipoImovel, qtdQuartos, qtdBanheiros, qtdVagasGaragem);
    }
    public Residencial(String tituloImovel, String endereco, double valorAluguel, // Sem área e sem descrição
                       List<Proprietario> proprietario,
                       TiposResidenciais tipoImovel, int qtdQuartos, int qtdBanheiros, int qtdVagasGaragem) {
        this(tituloImovel, endereco, valorAluguel, null, null,
                proprietario, tipoImovel, qtdQuartos, qtdBanheiros, qtdVagasGaragem);
    }

    public TiposResidenciais getTipoImovel() {
        return tipoImovel;
    }
    public void setTipoImovel(TiposResidenciais tipoImovel) {
        this.tipoImovel = tipoImovel;
    }
    public int getQtdQuartos() {
        return qtdQuartos;
    }
    public void setQtdQuartos(int qtdQuartos) {
        this.qtdQuartos = qtdQuartos;
    }
    public int getQtdBanheiros() {
        return qtdBanheiros;
    }
    public void setQtdBanheiros(int qtdBanheiros) {
        this.qtdBanheiros = qtdBanheiros;
    }
    public int getQtdVagasGaragem() {
        return qtdVagasGaragem;
    }
    public void setQtdVagasGaragem(int qtdVagas) {
        this.qtdVagasGaragem = qtdVagas;
    }
}