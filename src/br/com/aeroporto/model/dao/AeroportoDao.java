package br.com.aeroporto.model.dao;

import br.com.aeroporto.model.Aeroporto;
import java.sql.Connection;
import java.time.LocalDateTime;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AeroportoDao {

    private Connection connection;

    public AeroportoDao() {
        this.connection = new ConnectionFactory().getConnection();
    }

    public Aeroporto create(Aeroporto aeroporto) {
        aeroporto.setDataCriacao(LocalDateTime.now());
        aeroporto.setDataModificacao(LocalDateTime.now());
        String sql = "insert into aeroporto"
                + " (nome, abreviacao, cidade, datacriacao, datamodificacao)"
                + " values (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = this.connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            // Setando os valores
            stmt.setString(1, aeroporto.getNome());
            stmt.setString(2, aeroporto.getAbreviacao());
            stmt.setString(3, aeroporto.getCidade());
            stmt.setTimestamp(4, Timestamp.valueOf(aeroporto.getDataCriacao()));
            stmt.setTimestamp(5, Timestamp.valueOf(aeroporto.getDataModificacao()));

            stmt.execute();
            int idGerado = 0;
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    idGerado = rs.getInt(1);
                }
            }
            aeroporto.setId(idGerado);
            return aeroporto;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public Aeroporto read(int id) {
        
        String sql = "select * from aeroporto a where a.id=?";
        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
                    
            try (ResultSet rs = stmt.executeQuery()){
                
                
                while(rs.next()){
                
                    Aeroporto aeroporto = new Aeroporto();
                    aeroporto.setId(rs.getInt("id"));
                    aeroporto.setNome(rs.getString("nome"));
                    aeroporto.setAbreviacao(rs.getString("abreviacao"));
                    aeroporto.setCidade(rs.getString("cidade"));
                    aeroporto.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                    aeroporto.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());
                    
                    return aeroporto;
                
                }
                
                
            }catch(SQLException e){
                
                throw new RuntimeException(e);
                
            }

                    
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Aeroporto> readAll() {

        String sql = "select * from aeroporto";
        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {
                    
            try (ResultSet rs = stmt.executeQuery()){
                
                List<Aeroporto> laeroportos = new ArrayList<Aeroporto>();
                
                while(rs.next()){
                
                    Aeroporto aeroporto = new Aeroporto();
                    aeroporto.setId(rs.getInt("id"));
                    aeroporto.setNome(rs.getString("nome"));
                    aeroporto.setAbreviacao(rs.getString("abreviacao"));
                    aeroporto.setCidade(rs.getString("cidade"));
                    aeroporto.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                    aeroporto.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());
                    
                    laeroportos.add(aeroporto);
                
                }
                
                return laeroportos;
                
                
            }catch(SQLException e){
                
                throw new RuntimeException(e);
                
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Aeroporto update(Aeroporto aeroporto) {
        String sql = "update aeroporto set nome = ?, abreviacao = ?, cidade = ?, datamodificacao = ? where id = ?";
        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {
            
            stmt.setString(1, aeroporto.getNome());
            stmt.setString(2, aeroporto.getAbreviacao());
            stmt.setString(3, aeroporto.getCidade());
            stmt.setTimestamp(4, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setInt(5, aeroporto.getId());
                    
            stmt.execute();
            
            return read(aeroporto.getId());

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean delete(int id) {
        String sql = "delete from aeroporto where aeroporto.id= ?";
        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            
            stmt.execute();
                    
            return true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Aeroporto findByAbreviacao(String abrev) {
        String sql = "select * from aeroporto a where a.abreviacao=?";
        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {
            stmt.setString(1, abrev);
                    
            try (ResultSet rs = stmt.executeQuery()){
                
                
                while(rs.next()){
                
                    Aeroporto aeroporto = new Aeroporto();
                    aeroporto.setId(rs.getInt("id"));
                    aeroporto.setNome(rs.getString("nome"));
                    aeroporto.setAbreviacao(rs.getString("abreviacao"));
                    aeroporto.setCidade(rs.getString("cidade"));
                    aeroporto.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                    aeroporto.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());
                    
                    return aeroporto;
                
                }
                
                
            }catch(SQLException e){
                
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
