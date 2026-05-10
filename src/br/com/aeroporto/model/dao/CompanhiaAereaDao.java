package br.com.aeroporto.model.dao;
import br.com.aeroporto.model.CompanhiaAerea;
import java.sql.Connection;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CompanhiaAereaDao {

    private Connection connection;

    public CompanhiaAereaDao() {
        this.connection = new ConnectionFactory().getConnection();
    }

    public CompanhiaAerea create(CompanhiaAerea companhiaarea) {
        companhiaarea.setDataCriacao(LocalDateTime.now());
        companhiaarea.setDataModificacao(LocalDateTime.now());
        String sql = "insert into companhiaaerea"
                + " (nome, abreviacao, datacriacao, datamodificacao)"
                + " values (?, ?, ?, ?)";
        try (PreparedStatement stmt = this.connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, companhiaarea.getNome());
            stmt.setString(2, companhiaarea.getAbreviacao());
            stmt.setTimestamp(3, Timestamp.valueOf(companhiaarea.getDataCriacao()));
            stmt.setTimestamp(4, Timestamp.valueOf(companhiaarea.getDataModificacao()));

            stmt.execute();
            int idGerado = 0;
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    idGerado = rs.getInt(1);
                }
            }
            companhiaarea.setId(idGerado);
            return companhiaarea;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        

    }

    public CompanhiaAerea read(int id) {
         String sql = "select * from companhiaaerea c where c.id=?";
        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
                    
            try (ResultSet rs = stmt.executeQuery()){
                
                
                while(rs.next()){
                
                    CompanhiaAerea companhiaAerea = new CompanhiaAerea();
                    companhiaAerea.setId(rs.getInt("id"));
                    companhiaAerea.setNome(rs.getString("nome"));
                    companhiaAerea.setAbreviacao(rs.getString("abreviacao"));
                    companhiaAerea.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                    companhiaAerea.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());
                    
                    return companhiaAerea;
                
                }
                
                
            }catch(SQLException e){
                
                throw new RuntimeException(e);
                
            }

                    
            return null;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<CompanhiaAerea> readAll() {

        String sql = "select * from companhiaaerea";
        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {
                    
            try (ResultSet rs = stmt.executeQuery()){
                
                List<CompanhiaAerea> companhiaaereas = new ArrayList<>();
                
                
                while(rs.next()){
                
                    CompanhiaAerea companhiaAerea = new CompanhiaAerea();
                    companhiaAerea.setId(rs.getInt("id"));
                    companhiaAerea.setNome(rs.getString("nome"));
                    companhiaAerea.setAbreviacao(rs.getString("abreviacao"));
                    companhiaAerea.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                    companhiaAerea.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());
                    
                    companhiaaereas.add(companhiaAerea);
                
                }
                
                return companhiaaereas;
                
                
            }catch(SQLException e){
                
                throw new RuntimeException(e);
                
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public CompanhiaAerea update(CompanhiaAerea companhiaaerea) {
        String sql = "update companhiaarea set nome = ?, abreviacao = ?, datamodificacao = ? where id = ?";
        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {
            
            stmt.setString(1, companhiaaerea.getNome());
            stmt.setString(2, companhiaaerea.getAbreviacao());
            stmt.setTimestamp(3, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setInt(4, companhiaaerea.getId());
                    
            stmt.execute();
            
            return read(companhiaaerea.getId());

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean delete(int id) {
        String sql = "delete from companhiaaerea where companhiaaerea.id= ?";
        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {
            stmt.setInt(1, id);
            
            stmt.execute();
                    
            return true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public CompanhiaAerea findByAbreviacao(String abrev) {
        String sql = "select * from companhiaaerea c where c.abreviacao=?";
        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {
            stmt.setString(1, abrev);
                    
            try (ResultSet rs = stmt.executeQuery()){
                
                
                while(rs.next()){
                
                    CompanhiaAerea companhiaAerea = new CompanhiaAerea();
                    companhiaAerea.setId(rs.getInt("id"));
                    companhiaAerea.setNome(rs.getString("nome"));
                    companhiaAerea.setAbreviacao(rs.getString("abreviacao"));
                    companhiaAerea.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                    companhiaAerea.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());
                    
                    return companhiaAerea;
                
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
