import java.time.LocalDate;

public class Pagamento {

    private final int numeroParcela;
    private LocalDate vencimento;
    private double valorAluguel;    //colocar em um contrutor;
    private LocalDate dataPagamento;
    private double valorMulta = 0;  //colocar em um construtor;
    private double valorJuros = 0.0;  //colocar em um contrutor;
    private double valorTotalPago = 0.0;  //fazer ele cauculado
    private boolean pago = false;
    private boolean repassado = false;
    private LocalDate dataRepasse;

    public Pagamento(int numeroParcela, LocalDate vencimento, double valorAluguel) {
        if (numeroParcela <= 0) {
            throw new IllegalArgumentException("O número da parcela deve ser maior que zero");
        }
        this.numeroParcela = numeroParcela;
        setVencimento(vencimento);
        setValorAluguel(valorAluguel);
    }

    public double darBaixa(LocalDate data, double multa, double juros) {
        if (data == null) {
            throw new IllegalArgumentException("Precisa ter data de pagamento");
        }
        if (this.isPago()) {
            throw new IllegalStateException("parcela ja foi paga");
        }
        if(!(data.isAfter(this.getVencimento())) && (multa > 0 || juros > 0)){
            // Se for informado multa e juros mas não estiver vencido
            throw new IllegalStateException("Foram informados multa e/ou juros, mas o pagamento não está vencido.");
        }
        this.dataPagamento = data;
        this.valorMulta = multa;
        this.valorJuros = juros;
        this.valorTotalPago = this.valorAluguel;
        this.valorTotalPago += this.valorMulta;
        this.valorTotalPago += this.valorJuros;
        this.pago = true;
        return this.valorTotalPago;
    }
    // baixa sem multa e sem juros
    public double darBaixa(LocalDate data) {
        if (!data.isBefore(this.getVencimento())){
            throw new IllegalStateException("Parcela vencida, informe multa e juros");
        } else {
            return darBaixa(data, 0.0, 0.0);
        }
    }

    public boolean estaAtrasado(LocalDate hoje) {       //
        if (hoje == null) {
            throw new IllegalArgumentException("Precisa da data para verificar se ta atrasado");
        }
        if (this.pago) {
            return false;
        }
        if (hoje.isAfter(this.getVencimento())) {
            return true;
        } else {
            return false;
        }
    }

    public void atualizarValor(double novoValor) {
        if (novoValor > 0 && novoValor != this.getValorAluguel()){
            setValorAluguel(novoValor);
        } else {
            throw new IllegalArgumentException("Valor inválido!");
        }
    }
    public boolean isRepassado() {
        return this.repassado;
    }
    public void marcarComoRepassado(LocalDate data) {
        if (!this.pago) {
            throw new IllegalStateException("Parcela não foi paga");
        }
        if (this.repassado) {
            throw new IllegalStateException("Parcela já foi repassada");
        }
        this.dataRepasse = data;
        this.repassado = true;
    }
    public LocalDate getDataRepasse(){
        return this.dataRepasse;
    }

    public int getNumeroParcela() {
        return numeroParcela;
    }

    public LocalDate getVencimento() {
        return vencimento;
    }
    public void setVencimento(LocalDate vencimento) {
        if (vencimento == null) {
            throw new IllegalArgumentException("Vencimento tem que ter data");
        }
        this.vencimento = vencimento;
    }

    public double getValorAluguel() {
        return valorAluguel;
    }
    public void setValorAluguel(double valorAluguel) {
        if (valorAluguel <= 0) {
            throw new IllegalArgumentException("Valor do aluguel nao pode ser zero ou negativo");
        }
        if (this.pago) {
            throw new IllegalStateException("parcela foi paga, nao pode mudar o valor do aluguel");
        }
        this.valorAluguel = valorAluguel;
    }

    public LocalDate getDataPagamento() {
        return dataPagamento;
    }

    public double getValorMulta() {
        return valorMulta;
    }

    public double getValorJuros() {
        return valorJuros;
    }

    public double getValorTotalPago() {
        return valorTotalPago;
    }

    public boolean isPago() {
        return pago;
    }

    @Override
    public String toString() {
        String situacao;
        if (this.pago) {
            situacao = "Paga em " + this.dataPagamento;
            if (this.repassado) {
                situacao = situacao + " (repassada)";
            }
        } else {
            situacao = "Em aberto";
        }
        return "Parcela " + this.numeroParcela + " | Vencimento: " + this.vencimento + " | " + situacao
                + " | Aluguel: R$ " + this.valorAluguel
                + " | Multa: R$ " + this.valorMulta
                + " | Juros: R$ " + this.valorJuros
                + " | Total pago: R$ " + this.valorTotalPago;
    }
}