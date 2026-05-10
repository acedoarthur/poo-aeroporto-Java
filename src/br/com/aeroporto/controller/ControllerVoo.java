package br.com.aeroporto.controller;

import br.com.aeroporto.model.*;
import br.com.aeroporto.model.dao.VooDao;
import br.com.aeroporto.model.dao.AeroportoDao;
import br.com.aeroporto.model.dao.CompanhiaAereaDao;

import javax.swing.*;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class ControllerVoo {
    private final VooDao vooDao;
    private final AeroportoDao aeroDao;
    private final CompanhiaAereaDao ciaDao;

    public ControllerVoo(VooDao v, AeroportoDao a, CompanhiaAereaDao c) {
        vooDao = v;
        aeroDao = a;
        ciaDao = c;
    }

    private String in(String m) {
        return JOptionPane.showInputDialog(null, m);
    }

    private void info(String m) {
        JOptionPane.showMessageDialog(null, m);
    }

    private void err(String m) {
        JOptionPane.showMessageDialog(null, m, "Erro", JOptionPane.ERROR_MESSAGE);
    }

    public void menu() {
        String op;
        do {
            op = in("CRUD Voo:\n1-Criar\n2-Listar\n3-Atualizar Estado\n4-Excluir\n5-Buscar\n0-Voltar");
            if (op == null)
                return;

            try {
                switch (op) {

                    // ✅ CRIAR
                    case "1":
                        Aeroporto origem = aeroDao.findByAbreviacao(in("Origem (abrev):"));
                        Aeroporto destino = aeroDao.findByAbreviacao(in("Destino (abrev):"));

                        if (origem == null || destino == null) {
                            err("Aeroporto inválido");
                            break;
                        }

                        CompanhiaAerea cia = ciaDao.findByAbreviacao(in("Companhia (abrev):"));
                        if (cia == null) {
                            err("Companhia inválida");
                            break;
                        }

                        LocalDateTime data = LocalDateTime.parse(
                                in("Data e hora (AAAA-MM-DDTHH:MM):"));

                        int durMin = Integer.parseInt(in("Duração (min):"));
                        int cap = Integer.parseInt(in("Capacidade:"));

                        Voo v = new Voo();
                        v.setOrigem(origem);
                        v.setDestino(destino);
                        v.setCompanhia(cia);
                        v.setData(data);
                        v.setDuracao(Duration.ofMinutes(durMin));
                        v.setCapacidade(cap);
                        v.setEstado("programado");

                        vooDao.create(v);
                        info("Criado #" + v.getId());
                        break;

                    // ✅ LISTAR
                    case "2":
                        List<Voo> vs = vooDao.readAll();
                        if (vs == null || vs.isEmpty()) {
                            info("Sem registros");
                            break;
                        }

                        StringBuilder sb = new StringBuilder();
                        for (Voo x : vs)
                            sb.append(x.getId())
                              .append(" - ")
                              .append(x)
                              .append(" - Estado: ")
                              .append(x.getEstado())
                              .append("\n");

                        info(sb.toString());
                        break;

                    // ✅ ATUALIZAR ESTADO
                    case "3":
                        int id = Integer.parseInt(in("ID:"));
                        Voo vu = vooDao.read(id);

                        if (vu == null) {
                            err("Não encontrado");
                            break;
                        }

                        String est = in("Estado (programado, embarque, decolado, atrasado, cancelado):");
                        if (est != null && !est.isEmpty())
                            vu.setEstado(est);

                        vooDao.update(vu);
                        info("Atualizado");
                        break;

                    // ✅ EXCLUIR
                    case "4":
                        int ide = Integer.parseInt(in("ID:"));
                        info(vooDao.delete(ide) ? "Excluído" : "Não encontrado");
                        break;

                    // ✅ BUSCAR CORRIGIDO (COM LOCALDATE)
                    case "5":
                        String orig = in("Origem (abrev ou vazio):");
                        if (orig != null && orig.isEmpty()) orig = null;

                        String dest = in("Destino (abrev ou vazio):");
                        if (dest != null && dest.isEmpty()) dest = null;

                        String dataP = in("Data (AAAA-MM-DD ou vazio):");
                        LocalDate dataBusca = null;

                        if (dataP != null && !dataP.isEmpty()) {
                            dataBusca = LocalDate.parse(dataP);
                        }

                        List<Voo> res = vooDao.buscarPorOrigemDestinoData(orig, dest, dataBusca);

                        if (res == null || res.isEmpty()) {
                            info("Nenhum voo encontrado");
                            break;
                        }

                        StringBuilder sb2 = new StringBuilder();
                        for (Voo x : res)
                            sb2.append(x.getId()).append(" - ").append(x).append("\n");

                        info(sb2.toString());
                        break;
                }

            } catch (Exception e) {
                err("Erro: " + e.getMessage());
            }

        } while (!"0".equals(op));
    }
}
