package br.com.aeroporto.model.dao;

import br.com.aeroporto.model.Voo;
import java.sql.*;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class VooDao {

    private Connection connection;
    private AeroportoDao aeroportoDao;
    private CompanhiaAereaDao companhiaAereaDao;

    public VooDao() {
        this.connection = new ConnectionFactory().getConnection();
        this.aeroportoDao = new AeroportoDao();
        this.companhiaAereaDao = new CompanhiaAereaDao();
    }

    // ========================= CREATE =========================
    public Voo create(Voo voos) {
        voos.setDataCriacao(LocalDateTime.now());
        voos.setDataModificacao(LocalDateTime.now());

        String sql = "INSERT INTO voo (origem, destino, data, duracao, companhiaaerea, capacidade, estado, datacriacao, datamodificacao) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, voos.getOrigem().getId());
            stmt.setInt(2, voos.getDestino().getId());
            stmt.setTimestamp(3, Timestamp.valueOf(voos.getData()));

            Duration d = voos.getDuracao();
            Time duracaoSql = Time.valueOf(String.format(
                    "%02d:%02d:%02d",
                    d.toHours(),
                    d.toMinutesPart(),
                    d.toSecondsPart()
            ));
            stmt.setTime(4, duracaoSql);

            stmt.setInt(5, voos.getCompanhia().getId());
            stmt.setInt(6, voos.getCapacidade());
            stmt.setString(7, voos.getEstado());
            stmt.setTimestamp(8, Timestamp.valueOf(voos.getDataCriacao()));
            stmt.setTimestamp(9, Timestamp.valueOf(voos.getDataModificacao()));

            stmt.execute();

            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    voos.setId(rs.getInt(1));
                }
            }

            return voos;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // ========================= READ =========================
    public Voo read(int id) {
        String sql = "SELECT * FROM voo WHERE id=?";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {

                    Voo voo = new Voo();
                    voo.setId(rs.getInt("id"));
                    voo.setOrigem(aeroportoDao.read(rs.getInt("origem")));
                    voo.setDestino(aeroportoDao.read(rs.getInt("destino")));
                    voo.setData(rs.getTimestamp("data").toLocalDateTime());

                    voo.setDuracao(
                            Duration.ofHours(rs.getTime("duracao").toLocalTime().getHour())
                                    .plusMinutes(rs.getTime("duracao").toLocalTime().getMinute())
                                    .plusSeconds(rs.getTime("duracao").toLocalTime().getSecond())
                    );

                    voo.setCompanhia(companhiaAereaDao.read(rs.getInt("companhiaaerea")));
                    voo.setCapacidade(rs.getInt("capacidade"));
                    voo.setEstado(rs.getString("estado"));
                    voo.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                    voo.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());

                    return voo;
                }

            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // ========================= READ ALL =========================
    public List<Voo> readAll() {

        String sql = "SELECT * FROM voo";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            List<Voo> voos = new ArrayList<>();

            while (rs.next()) {

                Voo voo = new Voo();
                voo.setId(rs.getInt("id"));
                voo.setOrigem(aeroportoDao.read(rs.getInt("origem")));
                voo.setDestino(aeroportoDao.read(rs.getInt("destino")));
                voo.setData(rs.getTimestamp("data").toLocalDateTime());

                voo.setDuracao(
                        Duration.ofHours(rs.getTime("duracao").toLocalTime().getHour())
                                .plusMinutes(rs.getTime("duracao").toLocalTime().getMinute())
                                .plusSeconds(rs.getTime("duracao").toLocalTime().getSecond())
                );

                voo.setCompanhia(companhiaAereaDao.read(rs.getInt("companhiaaerea")));
                voo.setCapacidade(rs.getInt("capacidade"));
                voo.setEstado(rs.getString("estado"));
                voo.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                voo.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());

                voos.add(voo);
            }

            return voos;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // ========================= UPDATE =========================
    public Voo update(Voo voos) {

        voos.setDataModificacao(LocalDateTime.now());

        String sql = "UPDATE voo SET data=?, duracao=?, capacidade=?, estado=?, datamodificacao=? WHERE id=?";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {

            stmt.setTimestamp(1, Timestamp.valueOf(voos.getData()));

            Duration d = voos.getDuracao();
            Time duracaoSql = Time.valueOf(String.format(
                    "%02d:%02d:%02d",
                    d.toHours(),
                    d.toMinutesPart(),
                    d.toSecondsPart()
            ));

            stmt.setTime(2, duracaoSql);
            stmt.setInt(3, voos.getCapacidade());
            stmt.setString(4, voos.getEstado());
            stmt.setTimestamp(5, Timestamp.valueOf(voos.getDataModificacao()));
            stmt.setInt(6, voos.getId());

            stmt.execute();

            return voos;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // ========================= DELETE =========================
    public boolean delete(int id) {

        String sql = "DELETE FROM voo WHERE id=?";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.execute();
            return true;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // ========================= PAINEL DE VOOS (POR DATA) ✅ =========================
    public List<Voo> findByData(LocalDate data) {

        String sql = "SELECT * FROM voo WHERE DATE(data) = ?";

        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {

            stmt.setDate(1, java.sql.Date.valueOf(data));

            try (ResultSet rs = stmt.executeQuery()) {

                List<Voo> voos = new ArrayList<>();

                while (rs.next()) {

                    Voo voo = new Voo();
                    voo.setId(rs.getInt("id"));
                    voo.setOrigem(aeroportoDao.read(rs.getInt("origem")));
                    voo.setDestino(aeroportoDao.read(rs.getInt("destino")));
                    voo.setData(rs.getTimestamp("data").toLocalDateTime());

                    voo.setDuracao(
                            Duration.ofHours(rs.getTime("duracao").toLocalTime().getHour())
                                    .plusMinutes(rs.getTime("duracao").toLocalTime().getMinute())
                                    .plusSeconds(rs.getTime("duracao").toLocalTime().getSecond())
                    );

                    voo.setCompanhia(companhiaAereaDao.read(rs.getInt("companhiaaerea")));
                    voo.setCapacidade(rs.getInt("capacidade"));
                    voo.setEstado(rs.getString("estado"));
                    voo.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                    voo.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());

                    voos.add(voo);
                }

                return voos;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // ========================= BUSCA POR ORIGEM + DESTINO + DATA ✅ =========================
    public List<Voo> buscarPorOrigemDestinoData(String origem, String destino, LocalDate data) {

        String sql = """
            SELECT v.*
            FROM voo v
            JOIN aeroporto o ON v.origem = o.id
            JOIN aeroporto d ON v.destino = d.id
            WHERE o.nome = ?
              AND d.nome = ?
              AND DATE(v.data) = ?
        """;

        try (PreparedStatement stmt = this.connection.prepareStatement(sql)) {

            stmt.setString(1, origem);
            stmt.setString(2, destino);
            stmt.setDate(3, java.sql.Date.valueOf(data));

            try (ResultSet rs = stmt.executeQuery()) {

                List<Voo> voos = new ArrayList<>();

                while (rs.next()) {

                    Voo voo = new Voo();
                    voo.setId(rs.getInt("id"));
                    voo.setOrigem(aeroportoDao.read(rs.getInt("origem")));
                    voo.setDestino(aeroportoDao.read(rs.getInt("destino")));
                    voo.setData(rs.getTimestamp("data").toLocalDateTime());

                    voo.setDuracao(
                            Duration.ofHours(rs.getTime("duracao").toLocalTime().getHour())
                                    .plusMinutes(rs.getTime("duracao").toLocalTime().getMinute())
                                    .plusSeconds(rs.getTime("duracao").toLocalTime().getSecond())
                    );

                    voo.setCompanhia(companhiaAereaDao.read(rs.getInt("companhiaaerea")));
                    voo.setCapacidade(rs.getInt("capacidade"));
                    voo.setEstado(rs.getString("estado"));
                    voo.setDataCriacao(rs.getTimestamp("datacriacao").toLocalDateTime());
                    voo.setDataModificacao(rs.getTimestamp("datamodificacao").toLocalDateTime());

                    voos.add(voo);
                }

                return voos;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
