package br.com.alura.bytebank.domain.conta;

import br.com.alura.bytebank.ConnectionFactory;
import br.com.alura.bytebank.domain.RegraDeNegocioException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Set;

public class ContaService {

    private ConnectionFactory connectionFactory = new ConnectionFactory();

    public Set<Conta> listarContasAbertas() {
        try (Connection conn = connectionFactory.recuperConexao()) {
            return new ContaDAO(conn).listar();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar contas: " + e.getMessage(), e);
        }
    }

    public BigDecimal consultarSaldo(Integer numeroDaConta) {
        var conta = buscarContaPorNumero(numeroDaConta);
        return conta.getSaldo();
    }

    public void abrir(DadosAberturaConta dadosDaConta) {
        try (Connection conn = connectionFactory.recuperConexao()) {
            new ContaDAO(conn).salvar(dadosDaConta);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao abrir conta: " + e.getMessage(), e);
        }
    }

    public void realizarSaque(Integer numeroDaConta, BigDecimal valor) {
        var conta = buscarContaPorNumero(numeroDaConta);

        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RegraDeNegocioException("Valor do saque deve ser superior a zero!");
        }

        if (valor.compareTo(conta.getSaldo()) > 0) {
            throw new RegraDeNegocioException("Saldo insuficiente!");
        }

        if (!conta.isEstaAtiva()) {
            throw new RuntimeException("Conta não está ativa");
        }

        BigDecimal novoSaldo = conta.getSaldo().subtract(valor);

        try (Connection conn = connectionFactory.recuperConexao()) {
            new ContaDAO(conn).alterar(numeroDaConta, novoSaldo);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao realizar saque: " + e.getMessage(), e);
        }
    }

    public void realizarDeposito(Integer numeroDaConta, BigDecimal valor) {
        var conta = buscarContaPorNumero(numeroDaConta);

        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RegraDeNegocioException("Valor do depósito deve ser superior a zero!");
        }

        if (!conta.isEstaAtiva()) {
            throw new RuntimeException("Conta não está ativa");
        }

        BigDecimal novoSaldo = conta.getSaldo().add(valor);


        try (Connection conn = connectionFactory.recuperConexao()) {
            new ContaDAO(conn).alterar(numeroDaConta, novoSaldo);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao realizar depósito: " + e.getMessage(), e);
        }
    }

    public void realizarTransferencia(Integer numeroDaContaOrigem, Integer numeroDaContaDestino, BigDecimal valor) {
        var conta = buscarContaPorNumero(numeroDaContaOrigem);

        this.realizarSaque(numeroDaContaOrigem, valor);
        this.realizarDeposito(numeroDaContaDestino, valor);

        if (!conta.isEstaAtiva()) {
            throw new RuntimeException("Conta não está ativa");
        }
    }

    public void encerrar(Integer numeroDaConta) {
        var conta = buscarContaPorNumero(numeroDaConta);

        if (conta.possuiSaldo()) {
            throw new RegraDeNegocioException("Conta não pode ser encerrada pois ainda possui saldo!");
        }

        try (Connection conn = connectionFactory.recuperConexao()) {
            new ContaDAO(conn).deletar(numeroDaConta);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao encerrar conta: " + e.getMessage(), e);
        }
    }

    public void encerrarLogico(Integer numeroDaConta) {
        var conta = buscarContaPorNumero(numeroDaConta);

        if (conta.possuiSaldo()) {
            throw new RegraDeNegocioException("Conta não pode ser encerrada pois ainda possui saldo!");
        }

        Connection conn = connectionFactory.recuperConexao();

        new ContaDAO(conn).alterarLogico(numeroDaConta);
        }


    public Conta buscarContaPorNumero(Integer numero) {
        try (Connection conn = connectionFactory.recuperConexao()) {
            Conta conta = new ContaDAO(conn).listarPorNumero(numero);
            if (conta != null) {
                return conta;
            } else {
                throw new RegraDeNegocioException("Não existe conta cadastrada com esse número!");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar conta: " + e.getMessage(), e);
        }
    }
}
