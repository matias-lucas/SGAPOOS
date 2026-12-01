import java.time.LocalDate;

public class Pagamento {

    private final int numeroParcela;
    private LocalDate vencimento;
    private double valorAluguel;    //colocar em um contrutor;
    private LocalDate dataPagamento;
    private double valorMulta;  //colocar em um construtor;
    private double valorJuros;  //colocar em um contrutor;
    private double valorTotalPago;  //fazer ele cauculado
    private boolean pago;
    private boolean repassado;

    public Pagamento(int numeroParcela, LocalDate vencimento, double valorAluguel) {
        if (numeroParcela <= 0) {
            throw new IllegalArgumentException("O número da parcela deve ser maior que zero");
        }
        this.numeroParcela = numeroParcela;
        setVencimento(vencimento);
        setValorAluguel(valorAluguel);
        this.valorMulta = 0;
        this.valorJuros = 0;
        this.valorTotalPago = 0;
        this.pago = false;
        this.repassado = false;
    }

<<<<<<< HEAD
    // baixa sem multa e sem juros
    public double darBaixa(LocalDate data) {
        if (data == null) {
            throw new IllegalArgumentException("Precisa ter data de pagamento");
=======
    public double calcularValorDevido(LocalDate data) {     //fodase
        if (data == null) {
            throw new IllegalArgumentException("Data invalida");
        }
        if (data.compareTo(vencimento) <= 0) {
            return valorAluguel;
        }
        long dias = ChronoUnit.DAYS.between(vencimento, data);
        double multa = valorAluguel * MULTA;
        double juros = valorAluguel * (JUROS_AO_MES / 30.0) * dias;
        return valorAluguel + multa + juros;
    }

    public double darBaixa(LocalDate data) {        //vai receber data, valor juros e valor multa;
        if (data == null) {                             
            throw new IllegalArgumentException("Data de pagamento invalida");
>>>>>>> origin/matheus
        }
        if (data.compareTo(this.vencimento) > 0) {
            throw new IllegalStateException("A parcela está atrasada, informe a multa e os juros");
        }
        return darBaixa(data, 0, 0);
    }

    // baixa com multa e juros informados
    public double darBaixa(LocalDate data, double multa, double juros) {
        if (data == null) {
            throw new IllegalArgumentException("Precisa ter data de pagamento");
        }
        if (this.pago) {
            throw new IllegalStateException("parcela ja foi paga");
        }
        if (data.compareTo(this.vencimento) <= 0) {
            if (multa > 0 || juros > 0) {
                throw new IllegalArgumentException("Pagamento OK, sem multa ou juros");
            }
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

    public boolean estaAtrasado(LocalDate hoje) {       //
        if (hoje == null) {
            throw new IllegalArgumentException("Precisa da data para verificar se ta atrasado");
        }
        if (this.pago) {
            return false;
        }
        if (hoje.compareTo(this.vencimento) > 0) {
            return true;
        } else {
            return false;
        }
<<<<<<< HEAD
=======
        return !pago && hoje.compareTo(vencimento) > 0;
    }

    public void atualizarValor(double novoValor) {      //fodase;
        setValorAluguel(novoValor);
>>>>>>> origin/matheus
    }

    public void marcarComoRepassado() {
        if (!this.pago) {
            throw new IllegalStateException("Parcela não foi paga");
        }
        if (this.repassado) {
            throw new IllegalStateException("Parcela foi repassada");
        }
        this.repassado = true;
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

    public boolean isRepassado() {
        return repassado;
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