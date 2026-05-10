package br.com.aeroporto.model.dao;

import br.com.aeroporto.model.BoardingPass;
import br.com.aeroporto.model.Ticket;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BoardingPassDao {

    private Connection connection;

    public BoardingPassDao() {
        this.connection = new ConnectionFactory().getConnection();
    }

    public BoardingPass create(BoardingPass boardingpass) {

        boardingpass.setDataCriacao(LocalDateTime.now());
        boardingpass.setDataModificacao(LocalDateTime.now());

        String sql = "insert into boardingpass (ticket, codigo, datacriacao, datamodificacao) "
                   + "values (?, ?, ?, ?)";

        try (PreparedStatement stmt = this.connection.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, boardingpass.getTicket().getId());
            stmt.setString(2, boardingpass.getCodigo());
            stmt.setTimestamp(3, Timestamp.valueOf(boardingpass.getDataCriacao()));
            stmt.setTimestamp(4, Timestamp.valueOf(boardingpass.getDataModificacao()));

            stmt.execute();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    boardingpass.setId(rs.getInt(1));
                }
            }

            return boardingpass;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public BoardingPass read(int id) {

        String sql = "select * from boardingpass where id = ?";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    BoardingPass bp = new BoardingPass();
                    bp.setId(rs.getInt("id"));
                    bp.setCodigo(rs.getString("codigo"));
                    bp.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                    bp.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());

                    int ticketId = rs.getInt("ticket");
                    TicketDao ticketDao = new TicketDao();
                    Ticket ticket = ticketDao.read(ticketId);
                    bp.setTicket(ticket);

                    return bp;
                }
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<BoardingPass> readAll() {

        String sql = "select * from boardingpass";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            List<BoardingPass> lista = new ArrayList<>();
            TicketDao ticketDao = new TicketDao();

            while (rs.next()) {

                BoardingPass bp = new BoardingPass();
                bp.setId(rs.getInt("id"));
                bp.setCodigo(rs.getString("codigo"));
                bp.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                bp.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());

                int ticketId = rs.getInt("ticket");
                bp.setTicket(ticketDao.read(ticketId));

                lista.add(bp);
            }

            return lista;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public BoardingPass update(BoardingPass boardingpass) {

        String sql = "update boardingpass set codigo = ?, datamodificacao = ? where id = ?";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {

            stmt.setString(1, boardingpass.getCodigo());
            stmt.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setInt(3, boardingpass.getId());

            stmt.execute();

            return read(boardingpass.getId());

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean delete(int id) {

        String sql = "delete from boardingpass where id = ?";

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
