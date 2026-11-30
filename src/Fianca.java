import java.util.List;

public class Fianca implements Garantia {

    List<Fiador> fiador;

    public Fianca(List<Fiador> fiador) {
        this.fiador = fiador;
    }

    @Override
    public boolean validarGarantia(double valorAluguel) {
        if(fiador == null || fiador.isEmpty()){
            return false;
        }
        double somaRendaFiadores = 0;
        boolean alguemTemImovel = false;
        for(Fiador f : fiador){
            if(!f.getNomeLimpo()){
                return false;
            }
            if(f.getPossuiImovel()){
                alguemTemImovel = true;
            }
            somaRendaFiadores += f.getRendaMensal();
        }
        return somaRendaFiadores >= valorAluguel * 3 || alguemTemImovel;
    }

    @Override
    public String getDescricao(){
        return null;
    }

}





