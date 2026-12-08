import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        //imobiliária
        Imobiliaria imob = new Imobiliaria();
        System.out.printf("Imobiliária aberta com %d imóveis e %d contratos.%n",
                imob.listarImoveis().size(), imob.listarContratos().size());

        //pessoas
        Proprietario matheus = new Proprietario("Matheus Barreto", "712.799.281-90", "62 99999-0001", "matheus@pix.com");
        Proprietario lucas = new Proprietario("Lucas Matias", "712.290.566.80", "62 99999-0002", "lucas@pix.com");
        Inquilino eduardo = new Inquilino("Eduardo Costa", "333.333.333-33", "62 99999-0003", 5000.0, true);
        Inquilino leandro = new Inquilino("Leandro Correa", "444.444.444-44", "62 99999-0004", 1800.0, false);
        Fiador luis = new Fiador("Luis Inacio", "555.555.555-55", "62 99999-0005", 6000.0, true, true);
        Fiador jair = new Fiador("Jair Messias", "666.666.666-66", "62 99999-0006", 2000.0, false, true);

        imob.cadastrarPessoa(matheus);
        imob.cadastrarPessoa(lucas);
        imob.cadastrarPessoa(eduardo);
        imob.cadastrarPessoa(leandro);
        imob.cadastrarPessoa(luis);
        imob.cadastrarPessoa(jair);
        System.out.printf("Proprietários: %s e %s%n", matheus.getNome(), lucas.getNome());
        System.out.printf("Inquilinos: %s e %s%n", eduardo.getNome(), leandro.getNome());
        System.out.printf("Fiadores: %s e %s%n", luis.getNome(), jair.getNome());

        try {
            Proprietario repetida = new Proprietario("Matheus Clone", "712.799.281-90", "62 99999-0000", "repetido@pix.com");
            imob.cadastrarPessoa(repetida);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.printf("Repetiu um cadastro existente: %s%n", e.getMessage());
        }


        //imovel
        List<Proprietario> donosApartamento = new ArrayList<>();
        donosApartamento.add(matheus);
        Residencial apartamento = new Residencial("Apartamento Goiabao", "Rua 10, 123 - Vale das Goiabeiras", 1500.0,
                donosApartamento, Residencial.TiposResidenciais.APARTAMENTO, 2, 1, 1);

        List<Proprietario> donosLoja = new ArrayList<>();
        donosLoja.add(matheus);
        Comercial loja = new Comercial("Loja Correntão", "Av. Universitaria, 500 - Crimeia", 3000.0,
                donosLoja, Comercial.TiposComerciais.LOJA, 1, 2);
        loja.addProprietario(lucas);

        List<Proprietario> donosCasa = new ArrayList<>();
        donosCasa.add(lucas);
        Residencial casa = new Residencial("Casa Casébre", "Rua 5, 77 - Predinho", 2200.0,
                donosCasa, Residencial.TiposResidenciais.CASA, 3, 2, 2);

        imob.cadastrarImovel(apartamento);
        imob.cadastrarImovel(loja);
        imob.cadastrarImovel(casa);
        mostrarImoveis("Tudo cadastrado:", imob.listarImoveis());

        System.out.printf("A loja tem %d proprietários.%n", loja.getProprietarios().size());
        try {
            casa.removerProprietario(lucas);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.printf("Opção recusada: %s%n", e.getMessage());
        }


        //contrato
        LocalDate inicio = LocalDate.of(2026, 1, 10);
        List<Inquilino> inquilinosApartamento = new ArrayList<>();
        inquilinosApartamento.add(eduardo);
        List<Inquilino> inquilinosleandro = new ArrayList<>();
        inquilinosleandro.add(leandro);

        try {
            Caucao caucaoleandro = new Caucao(4500.0);
            imob.criarContrato(apartamento, inquilinosleandro, caucaoleandro, inicio, 30);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.printf("Contrato negado: %s%n", e.getMessage());
        }

        try {
            Caucao caucaoPequena = new Caucao(1500.0);
            imob.criarContrato(apartamento, inquilinosApartamento, caucaoPequena, inicio, 30);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.printf("Contrato negado: %s%n", e.getMessage());
        }

        Caucao caucao = new Caucao(4500.0);
        Contrato contratoApartamento = imob.criarContrato(apartamento, inquilinosApartamento, caucao, inicio, 30);
        System.out.printf("Contrato %d criado pra %s.%n", contratoApartamento.getNumero(), eduardo.getNome());
        System.out.printf("Garantia: %s%n", caucao.getGarantia());
        System.out.printf("Parcelas criadas: %d | Taxa: %.1f%%%n",
                imob.listarPagamentos(contratoApartamento).size(), contratoApartamento.getPorcAdministracao());
        System.out.printf("Apartamento liberado? %b%n", apartamento.isDisponivel());


        //contrato loja/fiador
        List<Inquilino> inquilinosLoja = new ArrayList<>();
        inquilinosLoja.add(eduardo);

        List<Fiador> fiadoresFracos = new ArrayList<>();
        fiadoresFracos.add(marcos);
        try {
            Fianca fiancaFraca = new Fianca(fiadoresFracos);
            imob.criarContrato(loja, inquilinosLoja, fiancaFraca, inicio, 24, 12.0);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.printf("Contrato negado: %s%n", e.getMessage());
        }

        List<Fiador> fiadores = new ArrayList<>();
        fiadores.add(diego);
        Fianca fianca = new Fianca(fiadores);
        Contrato contratoLoja = imob.criarContrato(loja, inquilinosLoja, fianca, inicio, 24, 12.0);
        System.out.printf("Contrato %d criado para %s, com %s como fiador.%n",
                contratoLoja.getNumero(), eduardo.getNome(), luis.getNome());
        System.out.printf("Parcelas criadas: %d | Taxa: %.1f%%%n",
                imob.listarPagamentos(contratoLoja).size(), contratoLoja.getPorcAdministracao());


        //pagamento
        Pagamento aptParcela1 = imob.registrarPagamento(contratoApt, 1, LocalDate.of(2026, 2, 5));
        System.out.printf("%s%n", aptParcela1);

        Pagamento lojaParcela1 = imob.registrarPagamento(contratoLoja, 1, LocalDate.of(2026, 2, 10));
        System.out.printf("%s%n", lojaParcela1);

        // Parcela 2 do apartamento venceu dia 10/03 e o Eduardo só pagou dia 15/03
        LocalDate dataDoPagamento = LocalDate.of(2026, 3, 15);
        try {
            imob.registrarPagamento(contratoApt, 2, dataDoPagamento);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.printf("Pagamento recusado: %s%n", e.getMessage());
        }

        // multa de 2% e juros de 1% ao mês, proporcional aos 5 dias de atraso
        Pagamento aptParcela2 = imob.listarPagamentos(contratoApt).get(1);
        int diasDeAtraso = 5;
        double multa = aptParcela2.getValorAluguel() * 0.02;
        double juros = aptParcela2.getValorAluguel() * 0.01 * diasDeAtraso / 30;
        imob.registrarPagamento(contratoApt, 2, dataDoPagamento, multa, juros);
        System.out.printf("%s%n", aptParcela2);


        //repasses
        List<Repasse> repassesApt = imob.realizarRepasse(contratoApt, 2, LocalDate.of(2026, 3, 16));
        mostrarRepasses(repassesApt);

        List<Repasse> repassesLoja = imob.realizarRepasse(contratoLoja, 1, LocalDate.of(2026, 2, 11));
        mostrarRepasses(repassesLoja);

        System.out.printf("%s%n", aptParcela2);
        try {
            imob.realizarRepasse(contratoApt, 2, LocalDate.of(2026, 3, 17));
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.printf("Repasse recusado: %s%n", e.getMessage());
        }
        System.out.printf("Repasses do Eduardo: %d | Repasses do Leandro: %d%n",
                imob.listarRepasses(eduardo).size(), imob.listarRepasses(leandro).size());


        //consulta
        mostrarImoveis("Imóveis disponíveis:", imob.listarImoveis(true));
        mostrarImoveis("Imóveis alugados:", imob.listarImoveis(false));

        Contrato encontrado = imob.buscarContrato(contratoLoja.getNumero());
        System.out.printf("Contrato %d encontrado: %s%n",
                encontrado.getNumero(), encontrado.getImovel().getTituloImovel());
        try {
            imob.buscarContrato(99);
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.printf("Busca recusada: %s%n", e.getMessage());
        }

        System.out.printf("Primeiras parcelas do apartamento:%n");
        List<Pagamento> parcelas = imob.listarPagamentos(contratoApt);
        for (int i = 0; i < 3; i++) {
            System.out.printf("%s%n", parcelas.get(i));
        }

        LocalDate hoje = LocalDate.of(2026, 4, 20);
        System.out.printf("Contratos inadimplentes em %s:%n", hoje);
        for (Contrato contrato : imob.listarInadimplentes(hoje)) {
            System.out.printf("- Contrato %d (%s)%n", contrato.getNumero(), contrato.getImovel().getTituloImovel());
        }


        //reajuste
        try {
            imob.reajustarContrato(contratoApt, 4.5, LocalDate.of(2026, 7, 10));
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.printf("Reajuste recusado: %s%n", e.getMessage());
        }

        Pagamento aptParcela13 = imob.listarPagamentos(contratoApt).get(12);
        System.out.printf("Antes:  %s%n", aptParcela13);
        imob.reajustarContrato(contratoApt, 4.5, LocalDate.of(2027, 1, 10));
        System.out.printf("Depois: %s%n", aptParcela13);
        System.out.printf("Parcela 3, que vence antes da data do reajuste: %s%n",
                imob.listarPagamentos(contratoApt).get(2));

        //finalização/contrato
        System.out.printf("Parcelas da loja antes de encerrar: %d%n", imob.listarPagamentos(contratoLoja).size());
        imob.encerrarContrato(contratoLoja, LocalDate.of(2027, 1, 20));
        System.out.printf("Situação do contrato %d: %s%n", contratoLoja.getNumero(), contratoLoja.getSituacaoVigencia());
        System.out.printf("Parcelas da loja depois de encerrar: %d%n", imob.listarPagamentos(contratoLoja).size());
        mostrarImoveis("Imóveis disponíveis agora:", imob.listarImoveis(true));
    }

    private static void mostrarImoveis(String titulo, List<Imovel> imoveis) {
        System.out.printf("%s%n", titulo);
        for (Imovel imovel : imoveis) {
            System.out.printf("- %s | %s | R$ %.2f | %d proprietário(s)%n", imovel.getTituloImovel(),
                    imovel.getEndereco(), imovel.getValorAluguel(), imovel.getProprietarios().size());
        }
    }

    private static void mostrarRepasses(List<Repasse> repasses) {
        for (Repasse repasse : repasses) {
            System.out.printf("Repasse de %s para %s: bruto R$ %.2f, líquido R$ %.2f%n", repasse.getData(),
                    repasse.getProprietario().getNome(), repasse.getValorBruto(), repasse.getValorLiquido());
        }
    }
}
