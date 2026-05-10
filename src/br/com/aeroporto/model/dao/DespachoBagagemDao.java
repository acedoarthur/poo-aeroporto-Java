package br.com.aeroporto.model.dao;

import br.com.aeroporto.model.DespachoBagagem;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DespachoBagagemDao {

    private Connection connection;
    private TicketDao ticketDao;

    public DespachoBagagemDao() {
        this.connection = new ConnectionFactory().getConnection();
        this.ticketDao = new TicketDao();
    }

    public DespachoBagagem create(DespachoBagagem despacho) {

        despacho.setDataCriacao(LocalDateTime.now());
        despacho.setDataModificacao(LocalDateTime.now());

        String sql = "insert into despachobagagem (ticket, documento, datacriacao, datamodificacao) "
                   + "values (?, ?, ?, ?)";

        try (PreparedStatement stmt = this.connection.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, despacho.getTicket().getId());
            stmt.setString(2, despacho.getDocumento());
            stmt.setTimestamp(3, Timestamp.valueOf(despacho.getDataCriacao()));
            stmt.setTimestamp(4, Timestamp.valueOf(despacho.getDataModificacao()));

            stmt.execute();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    despacho.setId(rs.getInt(1));
                }
            }

            return despacho;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public DespachoBagagem read(int id) {

        String sql = "select * from despachobagagem where id = ?";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    DespachoBagagem despacho = new DespachoBagagem();
                    despacho.setId(rs.getInt("id"));
                    despacho.setDocumento(rs.getString("documento"));
                    despacho.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                    despacho.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());

                    int ticketId = rs.getInt("ticket");
                    despacho.setTicket(ticketDao.read(ticketId));

                    return despacho;
                }
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<DespachoBagagem> readAll() {

        String sql = "select * from despachobagagem";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            List<DespachoBagagem> lista = new ArrayList<>();

            while (rs.next()) {

                DespachoBagagem despacho = new DespachoBagagem();
                despacho.setId(rs.getInt("id"));
                despacho.setDocumento(rs.getString("documento"));
                despacho.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                despacho.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());

                int ticketId = rs.getInt("ticket");
                despacho.setTicket(ticketDao.read(ticketId));

                lista.add(despacho);
            }

            return lista;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public DespachoBagagem update(DespachoBagagem despacho) {

        String sql = "update despachobagagem set documento = ?, datamodificacao = ? where id = ?";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {

            stmt.setString(1, despacho.getDocumento());
            stmt.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setInt(3, despacho.getId());

            stmt.execute();

            return read(despacho.getId());

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean delete(int id) {

        String sql = "delete from despachobagagem where id = ?";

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
