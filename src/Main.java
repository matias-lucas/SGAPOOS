import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        //Início
        Imobiliaria imob = new Imobiliaria();
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");
        System.out.println("SGAPOOS inicializado, bem vindo!");
        System.out.println("=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");


        System.out.println("Cadastrando clientes...");
            Proprietario matheusBarreto = new Proprietario("Matheus Barreto", "712.799.281-90", "62 99999-0001", "matheus@pix.com");
            imob.cadastrarPessoa(matheusBarreto);
            Proprietario lucasMatias = new Proprietario("Lucas Matias", "123.456.789-10", "62 99999-0002", "lucas@pix.com");
            imob.cadastrarPessoa(lucasMatias);
            Inquilino eduardoRodrigues = new Inquilino("Eduardo Rodrigues", "333.333.333-33", "62 99999-0003", 5000.0, false);
            imob.cadastrarPessoa(eduardoRodrigues);
            Inquilino leandroCorrea = new Inquilino("Leandro Correa", "444.444.444-44", "62 99999-0004", 200000.0, true);
            imob.cadastrarPessoa(leandroCorrea);
            Fiador kleberKoelho = new Fiador("Kleber Koelho", "789.456.123-12", "64 9 9584-9584", 10000.0, true, true);
            imob.cadastrarPessoa(kleberKoelho);
        System.out.println("Proprietários, inquilino e fiador para testes foram criados.");

        // TESTE 1: TENTANDO CRIAR UMA PESSOA REPETIDA
        // System.out.println("\n\nTentativa de cadastrar uma pessoa com CPF n. 123.456.789.10 (CPF do Lucas)");
        // imob.cadastrarPessoa(new Fiador("Clone barato", "123.456.789-10", "62 99999-0002", 10.0, false, false));

        System.out.println("\n=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");

        System.out.println("Cadastrando imóveis...");
            Residencial ap = new Residencial("Apartamento Goiabao", "Rua 10, n. 123 - Vale das Goiabeiras", 1500.0,
                    List.of(lucasMatias), Residencial.TiposResidenciais.APARTAMENTO, 2, 1, 1);
            imob.cadastrarImovel(ap);
            Residencial kitnet = new Residencial("Kitnet Estudante", "Rua 15, n. 40, casa 01 - Setor Universitário", 900.0,
                    List.of(matheusBarreto), Residencial.TiposResidenciais.KITNET, 1, 1, 0);
            imob.cadastrarImovel(kitnet);
            Comercial sala = new Comercial("Sala Comercial Centro", "Av. Goiás, n. 1200 - Centro", 2500.0,
                    List.of(matheusBarreto, lucasMatias), Comercial.TiposComerciais.SALA, 1, 1);
            imob.cadastrarImovel(sala);
        System.out.println("3 imóveis cadastrados com sucesso!");

        // TESTE 2: TENTANDO CADASTRAR UM IMÓVEL REPETIDO
        // System.out.println("\n\nTentativa de cadastrar um imóvel no endereço Rua 15, n. 40 - Setor Universitário (endereço da Kitnet)");
        //     imob.cadastrarImovel(new Residencial("Kitnet Clone", "Rua 15, n. 40, casa 01 - Setor Universitário", 500.0,
        //                          List.of(lucasMatias), Residencial.TiposResidenciais.KITNET, 1, 1, 0));

        System.out.println("\n=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");

        // REMOVENDO MATHEUS COMO PROPRIETÁRIO DE UM IMÓVEL DELE
        System.out.println("Removendo Matheus como proprietário do imóvel à Av. Goiás, n. 1200 - Centro...");
        sala.removerProprietario(matheusBarreto);

        // ADICIONANDO MATHEUS COMO PROPRIETÁRIO DE OUTRO IMÓVEL
        System.out.println("Adicionando Matheus como proprietário do imóvel à Rua 10, n. 123 - Vale das Goiabeiras...");
        ap.addProprietario(matheusBarreto);


        // TESTE 3: TENTANDO REMOVER O MATHEUS DE UM IMÓVEL QUE SÓ TEM ELE DE PROPRIETÁRIO
        // System.out.println("Remvoendo Matheus como proprietário que vai ficar sem nenhum proprietário");
        // kitnet.removerProprietario(matheusBarreto);

        System.out.println("\n=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");

        // CRIANDO CONTRATO COM CAUÇÃO E DESCONTO NA TAXA DE ADM
        System.out.println( "Criando novo contrato:\n" +
                            "Imóvel: Apartamento Goiabão\n" +
                            "Inquilino: Leandro Correa\n" +
                            "Garantia: Caução\n" +
                            "Início em 05/12/2026\n...\n");
        Caucao caucao1 = new Caucao(4500);
        imob.criarContrato(ap, List.of(leandroCorrea), caucao1, 1500,
                           LocalDate.of(2026, 12, 5), 12, 5);
        System.out.println("Contrato criado!");

        System.out.println("\n=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");

        // CRIANDO UM CONTRATO COM FIANÇA E TAXA PADRÃO
        System.out.println("Criando novo contrato:\n" +
                           "Imóvel: Sala Comercial Centro\n" +
                           "Inquilino: Leandro Correa\n" +
                           "Garantia: Fiança (Kleber Koelho)\n" +
                           "Início em 10/12/2026\n");
            Fianca fianca1 = new Fianca(List.of(kleberKoelho));
            imob.criarContrato(sala, List.of(leandroCorrea), fianca1, 2500,
                               LocalDate.of(2026, 12, 10), 24);
        System.out.println("Contrato criado!");

        // TESTE 4: TENTANDO ALUGAR UM IMÓVEL QUE JÁ ESTÁ ALUGADO
        // System.out.println("\n\nTentativa de criar um contrato para o Apartamento Goiabão, que já está alugado");
        // imob.criarContrato(ap, List.of(leandroCorrea), new Caucao(4500), 1500,
        //                    LocalDate.of(2027, 1, 1), 12);

        // TESTE 5: TENTANDO CRIAR UM CONTRATO COM INQUILINO DE NOME SUJO
        // System.out.println("\n\nTentativa de criar um contrato da Kitnet para o Eduardo, que está com nome sujo");
        // imob.criarContrato(kitnet, List.of(eduardoRodrigues), new Caucao(2700), 900,
        //                    LocalDate.of(2027, 1, 1), 12);

        // TESTE 6: TENTANDO CRIAR UM CONTRATO COM CAUÇÃO MENOR QUE 3 ALUGUÉIS
        // System.out.println("\n\nTentativa de criar um contrato da Kitnet com caução de R$ 1000 (mínimo seria R$ 2700)");
        // imob.criarContrato(kitnet, List.of(leandroCorrea), new Caucao(1000), 900,
        //                    LocalDate.of(2027, 1, 1), 12);

        System.out.println("\n=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=-=");

        // REGISTRANDO PAGAMENTOS EM DIA
        System.out.println("\n\nRegistrando pagamentos em dia...");
            Pagamento contrato1Parcela1 = imob.registrarPagamento(1, 1, LocalDate.of(2027, 1, 5));
            System.out.println(contrato1Parcela1);
            Pagamento contrato2Parcela1 = imob.registrarPagamento(2, 1, LocalDate.of(2027, 1, 8));
            System.out.println(contrato2Parcela1);

        // REGISTRANDO PAGAMENTO ATRASADO
        // Parcela 2 do contrato 1 venceu dia 05/02/2027 e o Leandro só pagou dia 10/02/2027 (5 dias de atraso)
        // Multa de 2% e juros de 1% ao mês, proporcional aos dias de atraso
        System.out.println("\nRegistrando pagamento atrasado...");
            double multa = 1500 * 0.02;
            double juros = 1500 * 0.01 * 5 / 30;
            Pagamento contrato1Parcela2 = imob.registrarPagamento(1, 2, LocalDate.of(2027, 2, 10), multa, juros);
            System.out.println(contrato1Parcela2);

        // TESTE 7: TENTANDO PAGAR UMA PARCELA ATRASADA SEM MULTA E JUROS
        // System.out.println("\n\nTentativa de pagar a parcela 2 do contrato 2, vencida em 10/02/2027, sem multa e juros");
        // imob.registrarPagamento(2, 2, LocalDate.of(2027, 2, 20));

        // TESTE 8: TENTANDO PAGAR UMA PARCELA QUE JÁ FOI PAGA
        // System.out.println("\n\nTentativa de pagar de novo a parcela 1 do contrato 1");
        // imob.registrarPagamento(1, 1, LocalDate.of(2027, 1, 5));


        // REALIZANDO REPASSES
        System.out.println("\n\nRepassando a parcela 1 do contrato 1 (Apartamento Goiabão, 2 proprietários)...");
            List<Repasse> repassesContrato1 = imob.realizarRepasse(1, 1, LocalDate.of(2027, 1, 6));
            for (Repasse r : repassesContrato1) {
                System.out.println(r.gerarExtrato() + "\n");
            }
        System.out.println("Repassando a parcela 1 do contrato 2 (Sala Comercial Centro, 1 proprietário)...");
            List<Repasse> repassesContrato2 = imob.realizarRepasse(2, 1, LocalDate.of(2027, 1, 9));
            for (Repasse r : repassesContrato2) {
                System.out.println(r.gerarExtrato() + "\n");
            }
        System.out.println("Repasses recebidos pelo Lucas: " + imob.listarRepasses(lucasMatias).size());
        System.out.println("Repasses recebidos pelo Matheus: " + imob.listarRepasses(matheusBarreto).size());

        // TESTE 9: TENTANDO REPASSAR UMA PARCELA QUE JÁ FOI REPASSADA
        // System.out.println("\n\nTentativa de repassar de novo a parcela 1 do contrato 1");
        // imob.realizarRepasse(1, 1, LocalDate.of(2027, 1, 7));

        // TESTE 10: TENTANDO REPASSAR UMA PARCELA QUE AINDA NÃO FOI PAGA
        // System.out.println("\n\nTentativa de repassar a parcela 3 do contrato 1, que ainda não foi paga");
        // imob.realizarRepasse(1, 3, LocalDate.of(2027, 3, 6));


        // CONSULTAS
        System.out.println("\n\nImóveis disponíveis:");
            for (Imovel i : imob.listarImoveis(true)) {
                System.out.println("- " + i.getTituloImovel() + " | " + i.getEndereco());
            }
        System.out.println("Imóveis alugados:");
            for (Imovel i : imob.listarImoveis(false)) {
                System.out.println("- " + i.getTituloImovel() + " | " + i.getEndereco());
            }

        System.out.println("\nBuscando o contrato 2...");
            Contrato contratoBuscado = imob.buscarContrato(2);
            System.out.println("Contrato " + contratoBuscado.getNumero() + " encontrado: " + contratoBuscado.getImovel().getTituloImovel());

        // TESTE 11: TENTANDO BUSCAR UM CONTRATO QUE NÃO EXISTE
        // System.out.println("\n\nTentativa de buscar o contrato 99");
        // imob.buscarContrato(99);

        System.out.println("\nContratos inadimplentes em 20/04/2027:");
            for (Contrato c : imob.listarInadimplentes(LocalDate.of(2027, 4, 20))) {
                System.out.println("- Contrato " + c.getNumero() + " (" + c.getImovel().getTituloImovel() + ")");
            }


        // REAJUSTE ANUAL
        // O contrato 2 começou em 10/12/2026, então só pode ser reajustado a partir de 10/12/2027
        System.out.println("\n\nReajustando o contrato 2 em 4,5%...");
            System.out.println("Antes:  " + imob.listarPagamentos(2).get(12));
            imob.reajustarContrato(2, 4.5, LocalDate.of(2027, 12, 10));
            System.out.println("Depois: " + imob.listarPagamentos(2).get(12));

        // TESTE 12: TENTANDO REAJUSTAR ANTES DE COMPLETAR 12 MESES
        // System.out.println("\n\nTentativa de reajustar o contrato 1 em 01/06/2027, antes de completar 12 meses");
        // imob.reajustarContrato(1, 4.5, LocalDate.of(2027, 6, 1));


        // ENCERRANDO CONTRATO
        System.out.println("\n\nEncerrando o contrato 1 em 01/03/2027...");
            System.out.println("Parcelas antes de encerrar: " + imob.listarPagamentos(1).size());
            imob.encerrarContrato(1, LocalDate.of(2027, 3, 1));
            System.out.println("Parcelas depois de encerrar: " + imob.listarPagamentos(1).size());
            System.out.println("Situação do contrato 1: " + imob.buscarContrato(1).getSituacaoVigencia());
            System.out.println("Apartamento Goiabão disponível? " + ap.isDisponivel());

        // TESTE 13: TENTANDO ENCERRAR UM CONTRATO JÁ ENCERRADO
        // System.out.println("\n\nTentativa de encerrar de novo o contrato 1");
        // imob.encerrarContrato(1, LocalDate.of(2027, 3, 2));

        System.out.println("\n\nFim dos testes do SGAPOOS!");
    }
}
