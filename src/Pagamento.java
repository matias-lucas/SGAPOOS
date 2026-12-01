import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Pagamento {

    private static final double MULTA = 0.02;
    private static final double JUROS_AO_MES = 0.01;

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
            throw new IllegalArgumentException("Numero da parcela invalido");
        }
        this.numeroParcela = numeroParcela;
        setVencimento(vencimento);
        setValorAluguel(valorAluguel);
    }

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
        }
        if (pago) {
            throw new IllegalStateException("Essa parcela ja foi paga");
        }

        this.dataPagamento = data;

        if (data.compareTo(vencimento) > 0) {
            long dias = ChronoUnit.DAYS.between(vencimento, data);
            this.valorMulta = valorAluguel * MULTA;
            this.valorJuros = valorAluguel * (JUROS_AO_MES / 30.0) * dias;
        }

        this.valorTotalPago = valorAluguel + valorMulta + valorJuros;
        this.pago = true;
        return valorTotalPago;
    }

    public boolean estaAtrasado(LocalDate hoje) {       //
        if (hoje == null) {
            throw new IllegalArgumentException("Data invalida");
        }
        return !pago && hoje.compareTo(vencimento) > 0;
    }

    public void atualizarValor(double novoValor) {      //fodase;
        setValorAluguel(novoValor);
    }

    public void marcarComoRepassado() {
        if (!pago) {
            throw new IllegalStateException("Parcela ainda nao foi paga");
        }
        if (repassado) {
            throw new IllegalStateException("Parcela ja repassada");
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
            throw new IllegalArgumentException("Vencimento nao pode ser nulo");
        }
        this.vencimento = vencimento;
    }

    public double getValorAluguel() {
        return valorAluguel;
    }
    public void setValorAluguel(double valorAluguel) {
        if (valorAluguel <= 0) {
            throw new IllegalArgumentException("Valor do aluguel deve ser maior que zero");
        }
        if (pago) {
            throw new IllegalStateException("Parcela ja paga nao pode ser alterada");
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
        String situacao = "Em aberto";
        if (pago) {
            situacao = "Pago em " + dataPagamento;
            if (repassado) {
                situacao += " (Repassado)";
            }
        }
        return "Parcela " + numeroParcela + " | Vencimento: " + vencimento + " | " + situacao
                + " | Aluguel: R$ " + String.format("%.2f", valorAluguel)
                + " | Multa: R$ " + String.format("%.2f", valorMulta)
                + " | Juros: R$ " + String.format("%.2f", valorJuros)
                + " | Total: R$ " + String.format("%.2f", valorTotalPago);
    }
}