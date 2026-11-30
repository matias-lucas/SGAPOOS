public class Caucao implements Garantia {

    private double valorDepositado;

    public Caucao(double valorDepositado) {
        if (valorDepositado <= 0) {
            throw new IllegalArgumentException("O valor do caução deve ser maior que zero");
        }
        this.valorDepositado = valorDepositado;
    }

    @Override
    public boolean validarGarantia(double valorAluguel) {
        if(this.valorDepositado >= 3 * valorAluguel) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String getDescricao() {
        return "caução no valor de R$ " + this.valorDepositado;
    }
}

