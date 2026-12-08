import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Contrato {
    public enum StatusLocacao {
        ATIVA, VENCIDO, ATIVA_PRORROGADA, ENCERRADA;
    }
    public final static double PORC_ADM_PADRAO = 10.0;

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
    private List<Pagamento> pagamentos = new ArrayList<>();
    private LocalDate dataUltimoReajuste;

    public Contrato(Imovel imovel, List<Inquilino> inquilino, Garantia garantia, double valorAluguel,
                    LocalDate dataInicio, int prazoMeses, double porcAdministracao) {
        if(imovel.getValorAluguel() != valorAluguel) {
            System.out.println("\n\n=-=-=-= AVISO =-=-=-=\n" +
                    "O valor do aluguel informado difere do valor pré-cadastrado ao imóvel.\n" +
                    "Valor pré cadastrado foi automaticamente alterado.\n\n");
            imovel.setValorAluguel(valorAluguel);
        }
        if(!imovel.isDisponivel()){
            throw new IllegalStateException("Esse imóvel já está alugado!");
        }
        for(Inquilino i : inquilino){
            if(!i.getNomeLimpo()){
                throw new IllegalArgumentException("O inquilino não possui nome limpo!");
            }
        }
        if(!garantia.validarGarantia(imovel.getValorAluguel())){
            throw new IllegalArgumentException("A garantia não cumpre os requisitos!");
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
        this.dataUltimoReajuste = dataInicio;

        imovel.setAlugado();
        gerarPagamentos();
    }
    public Contrato(Imovel imovel, List<Inquilino> inquilino, Garantia garantia, double valorAluguel,
                    LocalDate dataInicio, int prazoMeses){
        this(imovel, inquilino, garantia, valorAluguel, dataInicio, prazoMeses, PORC_ADM_PADRAO);
    }

    public int getNumero(){
        return numero;
    }
    public double getValorAluguel() {
        return valorAluguel;
    }
    public void setValorAluguel(double valorAluguel) {
        this.valorAluguel = valorAluguel;
    }
    public LocalDate getDataInicio() {
        return dataInicio;
    }
    public void setPrazoMeses(int prazoMeses) {
        this.prazoMeses = prazoMeses;
    }
    public double getPorcAdministracao() {
        return porcAdministracao;
    }
    public void setPorcAdministracao(double porcAdministracao) {
        this.porcAdministracao = porcAdministracao;
    }
    public StatusLocacao getSituacaoVigencia() {
        return situacaoVigencia;
    }
    public Imovel getImovel() {
        return imovel;
    }
    public List<Inquilino> getInquilino() {
        return inquilino;
    }
    public List<Pagamento> getPagamentos() {
        return pagamentos;
    }

    private void gerarPagamentos(){
        for (int i = 1; i <= prazoMeses; i++){
            pagamentos.add(new Pagamento(i, dataInicio.plusMonths(i), valorAluguel)); // Um por mês até o fim do prazo
        }
    }

    public Pagamento registrarPagamento(int numeroParcela, LocalDate dataPagamento, double multa, double juros){
        Pagamento p = buscarPagamento(numeroParcela);
        if(p == null){
            throw new IllegalArgumentException("Parcela informada não existe!");
        }
        if(p.isPago()){
            throw new IllegalArgumentException("A parcela informada já está paga!");
        }
        if(p.estaAtrasado(dataPagamento) && ((multa == 0.0) || (juros == 0.0))){
            throw new IllegalArgumentException("Parcela vencida deve haver multa e juros calculado e informado!");
        }
        if(!p.estaAtrasado(dataPagamento) && ((multa == 0.0) || (juros == 0.0))){
            p.darBaixa(dataPagamento);
        } else {
            p.darBaixa(dataPagamento, multa, juros);
        }
        return p;
    }
    public Pagamento registrarPagamento(int numeroParcela, LocalDate dataPagamento){
        return registrarPagamento(numeroParcela, dataPagamento, 0.0, 0.0);
    }

    public Pagamento buscarPagamento(int id){
        boolean achou = false;
        for (Pagamento p : pagamentos){
            if(p.getNumeroParcela() == id){
                achou = true;
                return p;
            }
        }
        if(!achou){
            throw new IllegalArgumentException("Parcela informada não existe!");
        }
        return null;
    }
    public Pagamento buscarPagamento(LocalDate dataVencimento){
        boolean achou = false;
        for(Pagamento p : pagamentos){
            if(p.getVencimento().equals(dataVencimento)){
                achou = true;
                return p;
            }
        }
        throw new IllegalArgumentException("O referido contrato não possui nenhuma parcela que vence na data informada!");
    }

    public void reajustar(double porcentagem, LocalDate data){
        if(data.isBefore(dataUltimoReajuste.plusMonths(12))){ // se a data menos q 12 meses após o ultimo reajuste
            throw new IllegalStateException("Reajuste somente de 12 em 12 meses!");
        }
        int soma = 0;
        double novoValor = getValorAluguel() + (porcentagem / 100 * valorAluguel);
        for (Pagamento p : pagamentos){
            if(p.getVencimento().isAfter(data) && !p.isPago()){ //se o vencimento da parcela está posterior à data informada e não está pago
                this.setValorAluguel(novoValor);
                p.atualizarValor(novoValor);
                soma++;
            }
        }
        this.dataUltimoReajuste = data;
        System.out.println("Próximas " + soma + " Parcelas reajustadas!");
    }

    public boolean estaInadimplente(LocalDate hoje){
        for(Pagamento p : pagamentos){
            if(p.estaAtrasado(hoje)) return true;
        } return false;
    }

    public void encerrarContrato(LocalDate data){
        if(this.situacaoVigencia == StatusLocacao.ENCERRADA){
            throw new IllegalStateException("Contrato já encerrado)");
        }
        List<Pagamento> semVencerNemPagar = new ArrayList<>();
        for(Pagamento p : pagamentos){
            if(p.getVencimento().isAfter(data) && !p.isPago()){ // Remove pagamentos que não venceram e não foram pagos
                semVencerNemPagar.add(p);
            }
        }
        pagamentos.removeAll(semVencerNemPagar);
        this.situacaoVigencia = StatusLocacao.ENCERRADA;
        this.getImovel().setDisponivel();
    }

    public List<Repasse> gerarRepasse(int numeroParcela, LocalDate data){
        Pagamento p = buscarPagamento(numeroParcela);
        List<Repasse> repasse = new ArrayList<>();

        if(!p.isPago()){
            throw new IllegalArgumentException("Repasse é feito somente após o pagamento do aluguel.");
        }
        if(p.isRepassado()){
            throw new IllegalArgumentException("Esse pagamento já foi repassado em " + p.getDataRepasse());
        }

        double valorBruto = p.getValorTotalPago();
        double taxaImobiliaria = valorBruto * (this.getPorcAdministracao() / 100);
        double valorLiquido = valorBruto - taxaImobiliaria;

        if(this.getImovel().getProprietarios().size() == 1){
            repasse.add(new Repasse(data, valorBruto, valorLiquido, this.getImovel().getProprietarios().getFirst(), p));
        } else {
            List<Proprietario> donos = this.getImovel().getProprietarios();
            double brutoPorDono = valorBruto / donos.size();
            double liquidoPorDono = valorLiquido / donos.size();
            for(Proprietario dono : donos){
                repasse.add(new Repasse(data, brutoPorDono, liquidoPorDono, dono, p));
            }
        }
        p.marcarComoRepassado(data);
        return repasse;
    }
}