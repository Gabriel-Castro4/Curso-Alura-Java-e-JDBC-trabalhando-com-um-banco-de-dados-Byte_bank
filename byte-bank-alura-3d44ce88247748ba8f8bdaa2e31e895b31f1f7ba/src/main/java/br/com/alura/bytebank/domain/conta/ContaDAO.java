package br.com.alura.bytebank.domain.conta;

import br.com.alura.bytebank.domain.cliente.Cliente;
import br.com.alura.bytebank.domain.cliente.DadosCadastroCliente;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.Set;

public class ContaDAO {

    private Connection conn;

    ContaDAO(Connection connection) {
        this.conn = connection;
    }

    // CREATE
    public void salvar(DadosAberturaConta dadosDaConta) {
        String sql = "INSERT INTO conta(numero, saldo, cliente_nome, cliente_cpf, cliente_email) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, dadosDaConta.numero());
            ps.setBigDecimal(2, BigDecimal.ZERO);
            ps.setString(3, dadosDaConta.dadosCliente().nome());
            ps.setString(4, dadosDaConta.dadosCliente().cpf());
            ps.setString(5, dadosDaConta.dadosCliente().email());
            ps.setBoolean(6, true);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar conta: " + e.getMessage(), e);
        }
    }

    // READ - Todas as contas
    public Set<Conta> listar() {
        Set<Conta> contas = new HashSet<>();
        String sql = "SELECT * FROM conta WHERE esta_ativa = true";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Integer numero = rs.getInt("numero");
                BigDecimal saldo = rs.getBigDecimal("saldo");
                String nome = rs.getString("cliente_nome");
                String cpf = rs.getString("cliente_cpf");
                String email = rs.getString("cliente_email");
                Boolean estaAtiva = rs.getBoolean("esta_ativa");

                DadosCadastroCliente dadosCliente = new DadosCadastroCliente(nome, cpf, email);
                Cliente cliente = new Cliente(dadosCliente);
                contas.add(new Conta(numero, saldo ,cliente, estaAtiva));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar contas: " + e.getMessage(), e);
        }
        return contas;
    }

    // READ - Uma conta específica
    public Conta listarPorNumero(Integer numero) {
        String sql = "SELECT * FROM conta WHERE numero = ? and esta_ativa = true";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, numero);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Integer numeroRecuperado = rs.getInt("numero");
                BigDecimal saldo = rs.getBigDecimal("saldo");
                String nome = rs.getString("cliente_nome");
                String cpf = rs.getString("cliente_cpf");
                String email = rs.getString("cliente_email");
                Boolean estaAtiva = rs.getBoolean("esta_ativa");

                DadosCadastroCliente dadosCliente = new DadosCadastroCliente(nome, cpf, email);
                Cliente cliente = new Cliente(dadosCliente);
                return new Conta(numeroRecuperado, saldo, cliente, estaAtiva);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar conta: " + e.getMessage(), e);
        }
    }

    // UPDATE
    public void alterar(Integer numero, BigDecimal valor) {
        String sql = "UPDATE conta SET saldo = ? WHERE numero = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBigDecimal(1, valor);
            ps.setInt(2, numero);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao alterar conta: " + e.getMessage(), e);
        }
    }

    // DELETE
    public void deletar(Integer numeroDaConta) {
        String sql = "DELETE FROM conta WHERE numero = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, numeroDaConta);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar conta: " + e.getMessage(), e);
        }
    }

    public void alterarLogico(Integer numeroDaConta){
        String sql = "UPDATE conta SET esta_ativa = false WHERE numero = ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, numeroDaConta);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao alterar conta: " + e.getMessage(), e);
        }
    }

}