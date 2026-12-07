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
        this.data = data;
        this.proprietario = proprietario;
        this.pagamento = pagamento;
        this.valorBruto = valorBruto;
        this.valorLiquido = valorLiquido;
    }

    public LocalDate getData() {
        return data;
    }
    public void setData(LocalDate data){
        this.data = data;
    }

    public double getValorBruto() {
        return valorBruto;
    }
    public void setValorBruto(double valorBruto){
        this.valorBruto = valorBruto;
    }

    public double getValorLiquido() {
        return valorLiquido;
    }
    public void setValorLiquido(double valorLiquido){
        this.valorLiquido = valorLiquido;
    }

    public Proprietario getProprietario() {
        return proprietario;
    }
    public void setProprietario(Proprietario proprietario) {
        this.proprietario = proprietario;
    }

    public Pagamento getPagamento() {
        return pagamento;
    }
    public void setPagamento(Pagamento pagamento){
        this.pagamento = pagamento;
    }

    public String gerarExtrato() {
        return "Data: " + this.getData() +
                "\nProprietário: " + this.getProprietario().getNome() +
                "\nValor Bruto: R$" + this.getValorBruto() +
                "\nValor Líquido: R$" + this.getValorLiquido();
    }
}