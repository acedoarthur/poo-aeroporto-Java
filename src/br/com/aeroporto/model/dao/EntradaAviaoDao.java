package br.com.aeroporto.model.dao;

import br.com.aeroporto.model.EntradaAviao;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class EntradaAviaoDao {

    private Connection connection;
    private TicketDao ticketDao;

    public EntradaAviaoDao() {
        this.connection = new ConnectionFactory().getConnection();
        this.ticketDao = new TicketDao();
    }

    public EntradaAviao create(EntradaAviao entrada) {

        entrada.setDataCriacao(LocalDateTime.now());
        entrada.setDataModificacao(LocalDateTime.now());

        String sql = "insert into entradaaviao (ticket, datacriacao, datamodificacao) "
                   + "values (?, ?, ?)";

        try (PreparedStatement stmt = this.connection.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, entrada.getTicket().getId());
            stmt.setTimestamp(2, Timestamp.valueOf(entrada.getDataCriacao()));
            stmt.setTimestamp(3, Timestamp.valueOf(entrada.getDataModificacao()));

            stmt.execute();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    entrada.setId(rs.getInt(1));
                }
            }

            return entrada;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public EntradaAviao read(int id) {

        String sql = "select * from entradaaviao where id = ?";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    EntradaAviao entrada = new EntradaAviao();
                    entrada.setId(rs.getInt("id"));
                    entrada.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                    entrada.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());

                    int ticketId = rs.getInt("ticket");
                    entrada.setTicket(ticketDao.read(ticketId));

                    return entrada;
                }
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<EntradaAviao> readAll() {

        String sql = "select * from entradaaviao";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            List<EntradaAviao> lista = new ArrayList<>();

            while (rs.next()) {

                EntradaAviao entrada = new EntradaAviao();
                entrada.setId(rs.getInt("id"));
                entrada.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                entrada.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());

                int ticketId = rs.getInt("ticket");
                entrada.setTicket(ticketDao.read(ticketId));

                lista.add(entrada);
            }

            return lista;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public EntradaAviao update(EntradaAviao entrada) {

        String sql = "update entradaaviao set datamodificacao = ? where id = ?";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {

            stmt.setTimestamp(1, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setInt(2, entrada.getId());

            stmt.execute();

            return read(entrada.getId());

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean delete(int id) {

        String sql = "delete from entradaaviao where id = ?";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.execute();

            return true;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean isEmpty() {
        return this.readAll().isEmpty();
    }
}
