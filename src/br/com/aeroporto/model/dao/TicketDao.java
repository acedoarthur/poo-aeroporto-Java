package br.com.aeroporto.model.dao;

import br.com.aeroporto.model.Ticket;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TicketDao {
    
    private Connection connection;
    private VooDao vooDao;
    private PassageiroDao passageiroDao;

    public TicketDao() {
        this.connection = new ConnectionFactory().getConnection();
        this.vooDao = new VooDao();;
        this.passageiroDao = new PassageiroDao();
    }

    public Ticket create(Ticket ticket) {
        ticket.setDataCriacao(LocalDateTime.now());
        ticket.setDataModificacao(LocalDateTime.now());
        String sql = "insert into ticket"
                + " (valor, voo, passageiro, codigo, datacriacao, datamodificacao)"
                + " values (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = this.connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setDouble(1, ticket.getValor());
            stmt.setInt(2, ticket.getVoo().getId());
            stmt.setInt(3, ticket.getPassageiro().getId());
            stmt.setString(4, ticket.getCodigo());
            stmt.setTimestamp(5, Timestamp.valueOf(ticket.getDataCriacao()));
            stmt.setTimestamp(6, Timestamp.valueOf(ticket.getDataModificacao()));

            stmt.execute();
            int idGerado = 0;
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    idGerado = rs.getInt(1);
                }
            }
            ticket.setId(idGerado);
            return ticket;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Ticket read(int id) {
        String sql = "select * from ticket t where t.id=?";
        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
                    
            try (ResultSet rs = stmt.executeQuery()){
                
                
                while(rs.next()){
                
                    Ticket ticket = new Ticket();
                    ticket.setId(rs.getInt("id"));
                    ticket.setValor(rs.getDouble("valor"));
                    ticket.setVoo(vooDao.read(rs.getInt("voo")));
                    ticket.setPassageiro(passageiroDao.read(rs.getInt("passageiro")));
                    ticket.setCodigo(rs.getString("codigo"));
                    ticket.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                    ticket.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());
                    
                    return ticket;
                
                }
                
                
            }catch(SQLException e){
                
                throw new RuntimeException(e);
                
            }

                    
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Ticket> readAll() {
        String sql = "select * from ticket";
        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {
                    
            try (ResultSet rs = stmt.executeQuery()){
                
                List<Ticket> tickets = new ArrayList<Ticket>();
                
                while(rs.next()){
                
                    Ticket ticket = new Ticket();
                    ticket.setId(rs.getInt("id"));
                    ticket.setValor(rs.getDouble("valor"));
                    ticket.setVoo(vooDao.read(rs.getInt("voo")));
                    ticket.setPassageiro(passageiroDao.read(rs.getInt("passageiro")));
                    ticket.setCodigo(rs.getString("codigo"));
                    ticket.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                    ticket.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());
                    
                    tickets.add(ticket);
                
                }
                
                return tickets;
                
                
            }catch(SQLException e){
                
                throw new RuntimeException(e);
                
            }
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Ticket update(Ticket ticket) {
        String sql = "update ticket set valor = ?, codigo = ? where id = ?";
        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {
            
            stmt.setDouble(1, ticket.getValor());
            stmt.setString(2, ticket.getCodigo());
            stmt.setInt(3, ticket.getId());
                    
            stmt.execute();
            
            return read(ticket.getId());

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

   public boolean delete(int id) {
    try {

        connection.prepareStatement(
            "DELETE FROM boardingpass WHERE ticket = " + id
        ).execute();

        connection.prepareStatement(
            "DELETE FROM checkin WHERE ticket = " + id
        ).execute();

        connection.prepareStatement(
            "DELETE FROM despachobagagem WHERE ticket = " + id
        ).execute();

        connection.prepareStatement(
            "DELETE FROM entradaaeroporto WHERE ticket = " + id
        ).execute();

        connection.prepareStatement(
            "DELETE FROM entradaaviao WHERE ticket = " + id
        ).execute();

        PreparedStatement stmt = connection.prepareStatement(
            "DELETE FROM ticket WHERE id = ?"
        );
        stmt.setInt(1, id);
        stmt.execute();

        return true;

    } catch (SQLException e) {
        throw new RuntimeException("Erro ao deletar ticket: " + e.getMessage());
    }
}


    public boolean isEmpty() {
        return this.readAll() == null;
    }

    public Ticket findByCodigo(String codigo) {
        String sql = "select * from ticket t where t.codigo=?";
        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {
            stmt.setString(1, codigo);
                    
            try (ResultSet rs = stmt.executeQuery()){
                
                
                while(rs.next()){
                
                    Ticket ticket = new Ticket();
                    ticket.setId(rs.getInt("id"));
                    ticket.setValor(rs.getDouble("valor"));
                    ticket.setVoo(vooDao.read(rs.getInt("voo")));
                    ticket.setPassageiro(passageiroDao.read(rs.getInt("passageiro")));
                    ticket.setCodigo(rs.getString("codigo"));
                    ticket.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                    ticket.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());
                    
                    return ticket;
                
                }
                
                
            }catch(SQLException e){
                
                throw new RuntimeException(e);
                
            }

                    
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}