public class Fianca implements Garantia {

    private String nomeFiador;
    private double rendaMensal;

    public Fianca(String nomeFiador, double rendaMensal) {
        if (nomeFiador == null || nomeFiador.isBlank() || rendaMensal <= 0) {

            throw new IllegalArgumentException("Nome ou renda de fiador NÃO encontrado");

        }
        this.nomeFiador = nomeFiador;
        this.rendaMensal = rendaMensal;
    }

    @Override
    public boolean validar(double valorAluguel) {
        if (this.rendaMensal >= 3 * valorAluguel) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String getDescricao() {
        return "Fiador " + this.nomeFiador + " com renda mensal no valor de R$ " + this.rendaMensal;
    }

}





