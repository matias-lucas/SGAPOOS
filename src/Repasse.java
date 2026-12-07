import java.time.LocalDate;

public class Repasse {

    private LocalDate data;
    private double valorBruto;
    private double valorLiquido;
    private Proprietario proprietario;
    private Pagamento pagamento;

    public Repasse(LocalDate data, double valorBruto, double valorLiquido, Proprietario proprietario, Pagamento pagamento) {
        if (data == null || proprietario == null || pagamento == null) {
            throw new IllegalArgumentException("Valores NULOS identificados");
        }
        if (valorBruto < 0 || valorLiquido < 0) {
            throw new IllegalArgumentException("Os valores não podem ser negativos");
        }
        if (valorLiquido > valorBruto) {
            throw new IllegalArgumentException("O valor líquido não pode ser maior que o valor bruto");
        }
        this.data = data;
        this.proprietario = proprietario;
        this.pagamento = pagamento;
        this.valorBruto = valorBruto;
        this.valorLiquido = valorLiquido;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        if (data == null) {
            throw new IllegalArgumentException("A data não pode ser nula");
        }
        this.data = data;
    }

    public double getValorBruto() {
        return valorBruto;
    }

    public void setValorBruto(double valorBruto) {
        if (valorBruto < 0) {
            throw new IllegalArgumentException("O valor bruto não pode ser negativo");
        }
        this.valorBruto = valorBruto;
    }

    public double getValorLiquido() {
        return valorLiquido;
    }

    public void setValorLiquido(double valorLiquido) {
        if (valorLiquido < 0) {
            throw new IllegalArgumentException("O valor líquido não pode ser negativo");
        }
        this.valorLiquido = valorLiquido;
    }

    public Proprietario getProprietario() {
        return proprietario;
    }

    public void setProprietario(Proprietario proprietario) {
        if (proprietario == null) {
            throw new IllegalArgumentException("O proprietário não pode ser nulo");
        }
        this.proprietario = proprietario;
    }

    public Pagamento getPagamento() {
        return pagamento;
    }

    public void setPagamento(Pagamento pagamento) {
        if (pagamento == null) {
            throw new IllegalArgumentException("O pagamento não pode ser nulo");
        }
        this.pagamento = pagamento;
    }

    public String gerarExtrato() {

        return "Data: " + this.data
                + "\nProprietário: " + this.proprietario.getNome()
                + "\nValor Bruto: R$ " + String.format("%.2f", this.valorBruto)
                + "\nValor Líquido: R$ " + String.format("%.2f", this.valorLiquido);

        return "Data: " + this.getData() +
                "\nProprietário: " + this.getProprietario().getNome() +
                "\nValor Bruto: R$" + this.getValorBruto() +
                "\nValor Líquido: R$" + this.getValorLiquido();

    }
}