import java.util.ArrayList;
import java.util.List;

public class Fianca implements Garantia {

    private final List<Fiador> fiadores;

    public Fianca(List<Fiador> fiadores) {
        this.fiadores = fiadores != null ? new ArrayList<>(fiadores) : new ArrayList<>();
    }

    @Override
    public boolean validarGarantia(double valorAluguel) {
        if (fiadores.isEmpty()) {
            return false;
        }

        double somaRendaFiadores = 0;
        boolean alguemTemImovel = false;

        for (Fiador f : fiadores) {
            if (f == null || !Boolean.TRUE.equals(f.getNomeLimpo())) {
                return false;
            }
            if (Boolean.TRUE.equals(f.getPossuiImovel())) {
                alguemTemImovel = true;
            }
            somaRendaFiadores += f.getRendaMensal();
        }

        return somaRendaFiadores >= valorAluguel * 3 || alguemTemImovel;
    }

    @Override
    public String getGarantia() {
        return "Fiança";
    }
}



