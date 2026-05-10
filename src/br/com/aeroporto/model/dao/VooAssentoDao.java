package br.com.aeroporto.model.dao;

import br.com.aeroporto.model.Voo;
import br.com.aeroporto.model.VooAssento;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class VooAssentoDao {

    private Connection connection;
    private VooDao vooDao;
    private PassageiroDao passageiroDao;

    public VooAssentoDao() {
        this.connection = new ConnectionFactory().getConnection();
        this.vooDao = new VooDao();
        this.passageiroDao = new PassageiroDao();
    }

    public VooAssento create(VooAssento vooAssento) {

        vooAssento.setDataCriacao(LocalDateTime.now());
        vooAssento.setDataModificacao(LocalDateTime.now());

        String sql = "insert into vooassento (voo, codigoassento, passageiro, datacriacao, datamodificacao) "
                   + "values (?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = this.connection.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, vooAssento.getVoo().getId());
            stmt.setString(2, vooAssento.getCodigoAssento());
            stmt.setInt(3, vooAssento.getPassageiro().getId());
            stmt.setTimestamp(4, Timestamp.valueOf(vooAssento.getDataCriacao()));
            stmt.setTimestamp(5, Timestamp.valueOf(vooAssento.getDataModificacao()));

            stmt.execute();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    vooAssento.setId(rs.getInt(1));
                }
            }

            return vooAssento;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public VooAssento read(int id) {

        String sql = "select * from vooassento where id = ?";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    VooAssento va = new VooAssento();
                    va.setId(rs.getInt("id"));
                    va.setCodigoAssento(rs.getString("codigoassento"));
                    va.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                    va.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());

                    va.setVoo(vooDao.read(rs.getInt("voo")));

                    va.setPassageiro(passageiroDao.read(rs.getInt("passageiro")));

                    return va;
                }
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<VooAssento> readAll() {

        String sql = "select * from vooassento";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            List<VooAssento> lista = new ArrayList<>();

            while (rs.next()) {

                VooAssento va = new VooAssento();
                va.setId(rs.getInt("id"));
                va.setCodigoAssento(rs.getString("codigoassento"));
                va.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                va.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());

                va.setVoo(vooDao.read(rs.getInt("voo")));
                va.setPassageiro(passageiroDao.read(rs.getInt("passageiro")));

                lista.add(va);
            }

            return lista;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public VooAssento update(VooAssento vooAssento) {

        String sql = "update vooassento set codigoassento = ?, passageiro = ?, datamodificacao = ? where id = ?";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {

            stmt.setString(1, vooAssento.getCodigoAssento());
            stmt.setInt(2, vooAssento.getPassageiro().getId());
            stmt.setTimestamp(3, Timestamp.valueOf(LocalDateTime.now()));
            stmt.setInt(4, vooAssento.getId());

            stmt.execute();

            return read(vooAssento.getId());

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean delete(int id) {

        String sql = "delete from vooassento where id = ?";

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

    public int contarAssentosOcupados(Voo voo) {

        String sql = "select count(*) from vooassento where voo = ?";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {

            stmt.setInt(1, voo.getId());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }

            return 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public VooAssento findByVooAndAssento(Voo voo, String codigo) {

        String sql = "select * from vooassento where voo = ? and codigoassento = ?";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {

            stmt.setInt(1, voo.getId());
            stmt.setString(2, codigo);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    VooAssento va = new VooAssento();
                    va.setId(rs.getInt("id"));
                    va.setCodigoAssento(rs.getString("codigoassento"));
                    va.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                    va.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());

                    va.setVoo(vooDao.read(rs.getInt("voo")));
                    va.setPassageiro(passageiroDao.read(rs.getInt("passageiro")));

                    return va;
                }
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
