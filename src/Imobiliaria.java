import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Imobiliaria {

    private List<Pessoa> pessoas;
    private List<Imovel> imoveis;
    private Map<Integer, Contrato> contratos;
    private List<Repasse> repasses;

    public Imobiliaria() {
        this.pessoas = new ArrayList<>();
        this.imoveis = new ArrayList<>();
        this.contratos = new HashMap<>();
        this.repasses = new ArrayList<>();
    }

    public void cadastrarPessoa(Pessoa pessoa) {
        if (pessoas == null) {
            throw new IllegalArgumentException("Informe uma pessoa");
        }
        for(Pessoa p : pessoas){
            if(p.getCpf().equals(pessoa.getCpf())){
                throw new IllegalArgumentException("CPF já consta na base de dados, essa pessoa já foi cadastrada!");
            }
        }
        this.pessoas.add(pessoa);
    }

    public void cadastrarImovel(Imovel imovel) {
        if (imovel == null) {
            throw new IllegalArgumentException("É necessário o cadastro de um imóvel.");
        }
        for (Imovel i : imoveis){
            if(i.getEndereco().equals(imovel.getEndereco())){
                throw new IllegalArgumentException("Imóvel já cadastrado!");
            }
        }
        this.imoveis.add(imovel);
    }

    public void criarContrato(Imovel imovel, List<Inquilino> inquilinos, Garantia garantia, double valorAluguel,
                                  LocalDate dataInicio, int prazoMeses, double porcAdministracao) {
        if (!this.imoveis.contains(imovel)) {
            throw new IllegalArgumentException("Imóvel não cadastrado");
        }
        if (!pessoas.containsAll(inquilinos)) {
            throw new IllegalArgumentException("Inquilino não cadastrado");
        }
        if (!imovel.isDisponivel()){
            throw new IllegalStateException("Imóvel indisponível");
        }
        Contrato contratoCriado = new Contrato(imovel, inquilinos, garantia, valorAluguel,
                                                dataInicio, prazoMeses, porcAdministracao);
        contratos.put(contratoCriado.getNumero(), contratoCriado);
        imovel.setAlugado();
    }

    // taxa padrão de 10%
    public void criarContrato(Imovel imovel, List<Inquilino> inquilinos, Garantia garantia, double valorAluguel,
                              LocalDate dataInicio, int prazoMeses){

        criarContrato(imovel, inquilinos, garantia, valorAluguel,
                      dataInicio, prazoMeses, Contrato.PORC_ADM_PADRAO);
    }

    public Pagamento registrarPagamento(int numeroContrato, int numeroParcela, LocalDate data){
        Contrato c = buscarContrato(numeroContrato);
        return c.registrarPagamento(numeroParcela, data);
    }

    public Pagamento registrarPagamento(int numeroContrato, int numeroParcela, LocalDate data,
                                        double multa, double juros){
        Contrato c = buscarContrato(numeroContrato);
        return c.registrarPagamento(numeroParcela, data, multa, juros);
    }

    public List<Repasse> realizarRepasse(int numeroContrato, int numeroParcela, LocalDate data) {
        Contrato c = buscarContrato(numeroContrato);
        List<Repasse> novos = c.gerarRepasse(numeroParcela, data);
        this.repasses.addAll(novos);
        return novos;
    }

    //reajuste anual
    public void reajustarContrato(int numeroContrato, double percentual, LocalDate data) {
        Contrato c = buscarContrato(numeroContrato);
        c.reajustar(percentual, data);
    }

    public void encerrarContrato(int numeroContrato, LocalDate data) {
        Contrato c = buscarContrato(numeroContrato);
        c.encerrarContrato(data);
    }

    //CONSULTAS E RELATÓRIOS

    public Contrato buscarContrato(int numero) {
        Contrato c = contratos.get(numero);
        if (c == null){
            throw new IllegalArgumentException("Contrato não existente.");
        }
        return c;
    }

    public List<Imovel> listarImoveis() {
        return this.imoveis;
    }

    //filtro de disponíveis ou alugados
    public List<Imovel> listarImoveis(boolean disponivel) {
        List<Imovel> filtrados = new ArrayList<>();
        for (Imovel imovel : this.imoveis) {
            if (imovel.isDisponivel() == disponivel) {
                filtrados.add(imovel);
            }
        }
        return filtrados;
    }

    public List<Contrato> listarContratos() {
        return new ArrayList<>(this.contratos.values());
    }//transforma map em list



    public List<Pagamento> listarPagamentos(Contrato contrato) {
        Contrato c = validarContratoExistente(contrato);
        return c.getPagamentos();
    }

    public List<Contrato> listarInadimplentes(LocalDate hoje) {
        if (hoje == null) {
            throw new IllegalArgumentException("É necessário informar uma data de referência.");
        }
        List<Contrato> inadimplentes = new ArrayList<>();
        for (Contrato c : this.contratos.values()) {
            if (c.estaInadimplente(hoje)) {
                inadimplentes.add(c);
            }
        }
        return inadimplentes;
    }

    public List<Repasse> listarRepasses(Proprietario proprietario) {
        if (proprietario == null) {
            throw new IllegalArgumentException("É necessário informar um Proprietario.");
        }
        List<Repasse> resultado = new ArrayList<>();
        for (Repasse r : this.repasses) {
            if (proprietario.equals(r.getProprietario())) {
                resultado.add(r);
            }
        }
        return resultado;
    }
}