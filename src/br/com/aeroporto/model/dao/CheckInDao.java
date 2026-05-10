package br.com.aeroporto.model.dao;

import br.com.aeroporto.model.CheckIn;
import br.com.aeroporto.model.Ticket;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CheckInDao {

    private Connection connection;
    private TicketDao ticketDao;   // ✅ ISSO ESTAVA FALTANDO

    public CheckInDao() {
        this.connection = new ConnectionFactory().getConnection();
        this.ticketDao = new TicketDao();  // ✅ CRIA ELE AQUI
    }

    public void create(CheckIn c) {
        String sql = "INSERT INTO checkin (ticket, documento, datacriacao, datamodificacao) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, c.getTicket().getId());
            ps.setString(2, c.getDocumento());
            ps.setTimestamp(3, Timestamp.valueOf(LocalDateTime.now()));
            ps.setTimestamp(4, Timestamp.valueOf(LocalDateTime.now()));

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                c.setId(rs.getInt(1));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao criar CheckIn", e);
        }
    }

    public CheckIn read(int id) {
        String sql = "SELECT * FROM checkin WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                CheckIn c = new CheckIn();
                c.setId(rs.getInt("id"));
                c.setDocumento(rs.getString("documento"));
                c.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                c.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());
                return c;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar CheckIn", e);
        }

        return null;
    }

    public List<CheckIn> readAll() {
    List<CheckIn> lista = new ArrayList<>();
    String sql = "SELECT * FROM checkin";

    try (PreparedStatement stmt = connection.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            CheckIn c = new CheckIn();
            c.setId(rs.getInt("id"));
            c.setDocumento(rs.getString("documento"));
            c.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
            c.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());

            int ticketId = rs.getInt("ticket");
            Ticket t = ticketDao.read(ticketId);   // ✅ AGORA NÃO ERRA
            c.setTicket(t);

            lista.add(c);
        }

    } catch (Exception e) {
        throw new RuntimeException(e);
    }

    return lista;
}


    public void update(CheckIn c) {
        String sql = "UPDATE checkin SET documento = ?, datamodificacao = ? WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, c.getDocumento());
            ps.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));
            ps.setInt(3, c.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar CheckIn", e);
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM checkin WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover CheckIn", e);
        }
    }

    public CheckIn findByTicket(int ticketId) {
        String sql = "SELECT * FROM checkin WHERE ticket = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, ticketId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                CheckIn c = new CheckIn();
                c.setId(rs.getInt("id"));
                c.setDocumento(rs.getString("documento"));
                c.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                c.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());
                return c;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar CheckIn por ticket", e);
        }

        return null;
    }
}
