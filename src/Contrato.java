import java.time.LocalDate;
import java.util.List;

public class Contrato {
    private enum StatusLocacao {
        ATIVA, VENCIDO, ATIVA_PRORROGADA, ENCERRADA;
    }
    private final static double PORC_ADM_PADRAO = 10.0;

    private static int proximoNumero = 1;
    private final int numero;
    private double valorAluguel;
    private LocalDate dataInicio;
    private int prazoMeses;
    private double porcAdministracao;
    private StatusLocacao situacaoVigencia;
    private Imovel imovel;
    private List<Inquilino> inquilino;
    private Garantia garantia;
    private List<Pagamento> pagamentos;
    private LocalDate dataUltimoReajuste;

    public Contrato(Imovel imovel, List<Inquilino> inquilino, Garantia garantia, double valorAluguel,
                    LocalDate dataInicio, int prazoMeses, double porcAdministracao) {
        for(Inquilino i : inquilino){
            if(!i.getNomeLimpo()){
                throw new IllegalArgumentException("O inquilino não possui nome limpo!");
            }
        }
        if(!garantia.validarGarantia(imovel.getValorAluguel())){
            throw new IllegalArgumentException("A garantia não cumpre os requisitos!");
        }
        if(imovel.getValorAluguel() != valorAluguel){
            System.out.println("\n\n=-=-=-= AVISO =-=-=-=\n" +
                    "O valor do aluguel informado difere do valor pré-cadastrado ao imóvel.\n" +
                    "Valor pré cadastrado foi automaticamente alterado.\n\n");
        }
        this.numero = proximoNumero++;
        this.imovel = imovel;
        this.inquilino = inquilino;
        this.garantia = garantia;
        this.valorAluguel = valorAluguel;
        this.dataInicio = dataInicio;
        this.prazoMeses = prazoMeses;
        this.porcAdministracao = porcAdministracao;
        this.situacaoVigencia = StatusLocacao.ATIVA;
        imovel.setAlugado();
        this.dataUltimoReajuste = dataInicio;
    }
    public Contrato(Imovel imovel, List<Inquilino> inquilino, Garantia garantia, double valorAluguel,
                    LocalDate dataInicio, int prazoMeses){
        this(imovel, inquilino, garantia, valorAluguel, dataInicio, prazoMeses, PORC_ADM_PADRAO);
    }

    public double getValorAluguel() {
        return valorAluguel;
    }
    public void setValorAluguel(double valorAluguel) {
        this.valorAluguel = valorAluguel;
    }

    public void reajustar(double porcentagem, LocalDate data){
        if(!dataUltimoReajuste.isBefore(data.plusMonths(12))){
            throw new IllegalStateException();
        }
        for (Pagamento p : pagamentos){
            if(p.getVencimento().isAfter(data) && !p.isPago()){
                setValorAluguel(getValorAluguel() + (porcentagem / 100 * valorAluguel));
            }
        }
        System.out.println("Parcelas " + pagamentos.getFirst() + " à " + pagamentos.getLast() + "reajustadas!");
    }

    public boolean estaInadimplente(LocalDate hoje){
        for(Pagamento p : pagamentos){
            if(p.estaAtrasado(hoje)) return true;
        } return false;
    }

    public void encerrar(LocalDate data){
        this.situacaoVigencia =  StatusLocacao.ENCERRADA;
    }

}
