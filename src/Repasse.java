import java.time.LocalDate;

public final class Repasse {

    private LocalDate data;
    private double valorBruto;
    private double valorLiquido;
    private Proprietario proprietario;
    private Pagamento pagamento;

    public Repasse(LocalDate data, double valorBruto, double valorLiquido, Proprietario proprietario, Pagamento pagamento) {

        if (data == null || proprietario == null || pagamento == null) {

            throw new IllegalArgumentException("Valores NULOS identificados");
        }
        this.data = data;
        this.proprietario = proprietario;
        this.pagamento = pagamento;
        this.valorBruto = valorBruto;
        this.valorLiquido = valorLiquido;
    }

    public String gerarExtrato() {
        return "Data: " + this.data + " Proprietário: " + this.proprietario + " Valor Bruto: " + this.valorBruto + " Valor Líquido: " + this.valorLiquido;
    }

    public LocalDate getData() {
        return data;
    }

    public double getValorBruto() {
        return valorBruto;
    }

    public double getValorLiquido() {
        return valorLiquido;
    }

    public Proprietario getProprietario() {
        return proprietario;
    }

    public Pagamento getPagamento() {
        return pagamento;
    }
}
