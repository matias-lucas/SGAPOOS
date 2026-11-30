import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class Pagamento {

    
    private static final double MULTA = 0.02;
    private static final double JUROS_AO_MES = 0.01;
    private final int numeroParcela;
    private LocalDate vencimento;
    private double valorAluguel;
    private LocalDate dataPagamento;
    private double valorMulta;
    private double valorJuros;
    private double valorTotalPago;
    private boolean pago;
    private boolean repassado;

    public Pagamento(int numeroParcela, LocalDate vencimento, double valorAluguel) {
        if (numeroParcela <= 0) {
            throw new IllegalArgumentException("O número da parcela deve ser maior que zero.");
        }
        this.numeroParcela = numeroParcela;
        setVencimento(vencimento);
        setValorAluguel(valorAluguel);
    }

    public double calcularValorDevido(LocalDate data) {
        if (data == null) {
            throw new IllegalArgumentException("A data para cálculo não pode ser nula.");
        }
        
        if (data.compareTo(this.vencimento) <= 0) {
            return this.valorAluguel;
        }

        long diasAtraso = ChronoUnit.DAYS.between(this.vencimento, data);
        double multa = this.valorAluguel * MULTA;
        double juros = this.valorAluguel * (JUROS_AO_MES / 30.0) * diasAtraso;
        return this.valorAluguel + multa + juros;
    }
    
    public double darBaixa(LocalDate data) {
        if (data == null) {
            throw new IllegalArgumentException("A data de pagamento não pode ser nula.");
        }
        if (this.pago) {
            throw new IllegalStateException("A parcela " + this.numeroParcela + " já está paga.");
        }

        this.dataPagamento = data;

        if (data.compareTo(this.vencimento) > 0) {
            long diasAtraso = ChronoUnit.DAYS.between(this.vencimento, data);
            this.valorMulta = this.valorAluguel * MULTA;
            this.valorJuros = this.valorAluguel * (JUROS_AO_MES / 30.0) * diasAtraso;
        }

        this.valorTotalPago = this.valorAluguel + this.valorMulta + this.valorJuros;
        this.pago = true;
        return this.valorTotalPago;
    }

    public boolean estaAtrasado(LocalDate hoje) {
        if (hoje == null) {
            throw new IllegalArgumentException("A data de referência não pode ser nula.");
        }
        return !this.pago && hoje.compareTo(this.vencimento) > 0;
    }

    public void atualizarValor(double novoValor) {
        setValorAluguel(novoValor);
    }

    public void marcarComoRepassado() {
        if (!this.pago) {
            throw new IllegalStateException("Não é possível repassar uma parcela que ainda não foi paga.");
        }
        if (this.repassado) {
            throw new IllegalStateException("A parcela " + this.numeroParcela + " já foi repassada.");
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
            throw new IllegalArgumentException("A data de vencimento não pode ser nula.");
        }
        this.vencimento = vencimento;
    }

    public double getValorAluguel() {
        return valorAluguel;
    }

    public void setValorAluguel(double valorAluguel) {
        if (valorAluguel <= 0) {
            throw new IllegalArgumentException("O valor do aluguel deve ser maior que zero.");
        }
        if (this.pago) {
            throw new IllegalStateException("Não é possível alterar o valor de uma parcela já paga.");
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
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String status = "EM ABERTO";

        if (this.pago) {
            status = "PAGA em " + this.dataPagamento.format(formato);
            if (this.repassado) {
                status += " (Repassada)";
            }
        }

        return String.format(
                "Parcela %d | Vencimento: %s | Status: %s%n"
                + "  Aluguel: R$ %.2f | Multa: R$ %.2f | Juros: R$ %.2f | Total Pago: R$ %.2f",
                this.numeroParcela,
                this.vencimento.format(formato),
                status,
                this.valorAluguel,
                this.valorMulta,
                this.valorJuros,
                this.valorTotalPago
        );
    }
}
