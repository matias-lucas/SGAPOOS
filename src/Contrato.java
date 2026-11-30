import java.time.LocalDate;

public class Contrato {
    private enum Status {
        ATIVO, VENCIDO, ATIVO_PRORROGADO, ENCERRADO;
    }

    private int proximoNumero = 1;
    private final int numero;
    private LocalDate dataInicio;
    private int prazoMeses;
    private double porcAdministracao;
    private Status situacaoVigencia;
    Imovel imovel;
    Inquilino inquilino;

    public Contrato(Imovel imovel, Inquilino inquilino,
                    LocalDate dataInicio, int prazoMeses, double porcAdministracao) {
        this.numero = proximoNumero++;

    }


}
