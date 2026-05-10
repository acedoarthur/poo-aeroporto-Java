package br.com.aeroporto.model.dao;

import br.com.aeroporto.model.Passageiro;
import java.sql.Connection;
import java.time.LocalDateTime;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PassageiroDao {

    private Connection connection;

    public PassageiroDao() {
        this.connection = new ConnectionFactory().getConnection();
    }

    public Passageiro create(Passageiro passageiro) {
        passageiro.setDataCriacao(LocalDateTime.now());
        passageiro.setDataModificacao(LocalDateTime.now());

        String sql = "insert into passageiro "
                + "(nome, nascimento, documento, login, senha, datacriacao, datamodificacao)"
                + " values (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, passageiro.getNome());
            stmt.setDate(2, java.sql.Date.valueOf(passageiro.getNascimento()));
            stmt.setString(3, passageiro.getDocumento());
            stmt.setString(4, passageiro.getLogin());
            stmt.setString(5, passageiro.getSenha());
            stmt.setTimestamp(6, Timestamp.valueOf(passageiro.getDataCriacao()));
            stmt.setTimestamp(7, Timestamp.valueOf(passageiro.getDataModificacao()));

            stmt.execute();

            int idGerado = 0;

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    idGerado = rs.getInt(1);
                }
            }

            passageiro.setId(idGerado);
            return passageiro;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Passageiro read(int id) {

        String sql = "select * from passageiro p where p.id=?";
        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    Passageiro passageiro = new Passageiro();
                    passageiro.setId(rs.getInt("id"));
                    passageiro.setNome(rs.getString("nome"));
                    passageiro.setNascimento(rs.getDate("nascimento").toLocalDate());   
                    passageiro.setDocumento(rs.getString("documento"));
                    passageiro.setLogin(rs.getString("login"));
                    passageiro.setSenha(rs.getString("senha"));
                    passageiro.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                    passageiro.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());

                    return passageiro;
                }

            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Passageiro> readAll() {

        String sql = "select * from passageiro";
        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {

            try (ResultSet rs = stmt.executeQuery()) {

                List<Passageiro> passageiros = new ArrayList<>();

                while (rs.next()) {

                    Passageiro passageiro = new Passageiro();
                    passageiro.setId(rs.getInt("id"));
                    passageiro.setNome(rs.getString("nome"));
                    passageiro.setNascimento(rs.getDate("nascimento").toLocalDate());  
                    passageiro.setDocumento(rs.getString("documento"));
                    passageiro.setLogin(rs.getString("login"));
                    passageiro.setSenha(rs.getString("senha"));
                    passageiro.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                    passageiro.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());

                    passageiros.add(passageiro);
                }

                return passageiros;

            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Passageiro update(Passageiro passageiro) {

        String sql = "update passageiro set nome = ?, nascimento = ?, documento = ?, login = ?, senha = ?, datamodificacao = ? where id = ?";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {

            stmt.setString(1, passageiro.getNome());
            stmt.setDate(2, java.sql.Date.valueOf(passageiro.getNascimento()));
            stmt.setString(3, passageiro.getDocumento());
            stmt.setString(4, passageiro.getLogin());
            stmt.setString(5, passageiro.getSenha());
            stmt.setTimestamp(6, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setInt(7, passageiro.getId());

            stmt.execute();

            return read(passageiro.getId());

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean delete(int id) {
        String sql = "delete from passageiro where passageiro.id= ?";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            stmt.execute();

            return true;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Passageiro findByDocumento(String doc) {

        String sql = "select * from passageiro p where p.documento=?";
        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {

            stmt.setString(1, doc);

            try (ResultSet rs = stmt.executeQuery()) {

                while (rs.next()) {

                    Passageiro passageiro = new Passageiro();
                    passageiro.setId(rs.getInt("id"));
                    passageiro.setNome(rs.getString("nome"));
                    passageiro.setNascimento(rs.getDate("nascimento").toLocalDate());
                    passageiro.setDocumento(rs.getString("documento"));
                    passageiro.setLogin(rs.getString("login"));
                    passageiro.setSenha(rs.getString("senha"));
                    passageiro.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                    passageiro.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());

                    return passageiro;
                }

            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean isEmpty() {
        return this.readAll() == null;
    }
}
