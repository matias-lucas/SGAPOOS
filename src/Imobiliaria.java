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

    public Contrato criarContrato(Imovel imovel, List<Inquilino> inquilinos, Garantia garantia,
                                  LocalDate inicio, int prazoMeses, double taxaAdministracao) {
        validarPreRequisitosContrato(imovel, inquilinos, garantia);

        Contrato novoContrato = new Contrato(
                imovel, inquilinos, garantia, imovel.getValorAluguel(), inicio, prazoMeses, taxaAdministracao
        );
        this.contratos.put(novoContrato.getNumero(), novoContrato);
        return novoContrato;
    }

    //Taxa padrão 10%
    public Contrato criarContrato(Imovel imovel, List<Inquilino> inquilinos, Garantia garantia,
                                  LocalDate inicio, int prazoMeses) {
        validarPreRequisitosContrato(imovel, inquilinos, garantia);

        Contrato novoContrato = new Contrato(
                imovel, inquilinos, garantia, imovel.getValorAluguel(), inicio, prazoMeses

        );
        this.contratos.put(novoContrato.getNumero(), novoContrato);
        return novoContrato;
    }

    private void validarPreRequisitosContrato(Imovel imovel, List<Inquilino> inquilinos, Garantia garantia) {
        if (imovel == null || inquilinos == null || inquilinos.size() == 0 || garantia == null) {
            throw new IllegalArgumentException("Imóvel, inquilinos e garantia são obrigatórios.");
        }
        if (!this.imoveis.contains(imovel)) {
            throw new IllegalStateException("O imóvel precisa estar cadastrado na imobiliária antes de alugar.");
        }
        for (Inquilino i : inquilinos) {
            if (!this.pessoas.contains(i)) {
                throw new IllegalStateException("O inquilino " + i.getNome() + " não está cadastrado na imobiliária.");
            }
        }
    }

    //Pagamento em dia
    public Pagamento registrarPagamento(Contrato contrato, int numeroParcela, LocalDate data) {
        Contrato c = validarContratoExistente(contrato);
        return c.registrarPagamento(numeroParcela, data);
    }

    //pagamento em atraso(com multa e juros)
    public Pagamento registrarPagamento(Contrato contrato, int numeroParcela, LocalDate data,
                                        double multa, double juros) {
        Contrato c = validarContratoExistente(contrato);
        return c.registrarPagamento(numeroParcela, data, multa, juros);
    }

    public List<Repasse> realizarRepasse(Contrato contrato, int numeroParcela, LocalDate data) {
        Contrato c = validarContratoExistente(contrato);
        List<Repasse> novosRepasses = c.gerarRepasse(numeroParcela, data);
        this.repasses.addAll(novosRepasses);
        return novosRepasses;
    }
    //reajuste anual
    public void reajustarContrato(Contrato contrato, double percentual, LocalDate data) {
        Contrato c = validarContratoExistente(contrato);
        c.reajustar(percentual, data);
    }

    public void encerrarContrato(Contrato contrato, LocalDate data) {
        Contrato c = validarContratoExistente(contrato);
        c.encerrarContrato(data);
    }

    private Contrato validarContratoExistente(Contrato contrato) {
        if (contrato == null || !this.contratos.containsKey(contrato.getNumero())) {
            throw new IllegalArgumentException("Contrato inválido ou não registrado nesta imobiliária.");
        }
        return this.contratos.get(contrato.getNumero());
    }

    //CONSULTAS E RELATÓRIOS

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

    public Contrato buscarContrato(int numero) {
        Contrato encontrado = this.contratos.get(numero);
        if (encontrado == null) {//confere por causa do hashmap e o erro de java
            throw new IllegalArgumentException("Contrato n. " + numero + " não encontrado.");
        }
        return encontrado;
    }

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