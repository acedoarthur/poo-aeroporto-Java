package br.com.aeroporto.controller;

import br.com.aeroporto.model.CompanhiaAerea;
import br.com.aeroporto.model.dao.CompanhiaAereaDao;
import java.util.List;

import javax.swing.*;

public class ControllerCompanhia {
    private final CompanhiaAereaDao dao;

    public ControllerCompanhia(CompanhiaAereaDao d) {
        this.dao = d;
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
            op = in("CRUD Companhia:\n1-Criar\n2-Listar\n3-Atualizar\n4-Excluir\n0-Voltar");
            if (op == null)
                return;
            try {
                switch (op) {
                    case "1":
                        CompanhiaAerea c = new CompanhiaAerea();
                        c.setNome(in("Nome:"));
                        c.setAbreviacao(in("Abreviação:"));
                        dao.create(c);
                        info("Criado #" + c.getId());
                        break;
                    case "2":
                        List<CompanhiaAerea> arr = dao.readAll();
                        if (arr == null) {
                            info("Sem registros");
                            break;
                        }
                        StringBuilder sb = new StringBuilder();
                        for (CompanhiaAerea x : arr)
                            if (x != null)
                            sb.append("#").append(x.getId()).append(" - ").append(x).append("\n");
                        info(sb.toString());
                        break;
                    case "3":
                        int id = Integer.parseInt(in("ID:"));
                        CompanhiaAerea cu = dao.read(id);
                        if (cu == null) {
                            err("Não encontrado");
                            break;
                        }
                        String nome = in("Nome (" + cu.getNome() + "): ");
                        if (nome != null && !nome.isEmpty())
                            cu.setNome(nome);
                        String ab = in("Abreviação (" + cu.getAbreviacao() + "): ");
                        if (ab != null && !ab.isEmpty())
                            cu.setAbreviacao(ab);
                        dao.update(cu);
                        info("Atualizado");
                        break;
                    case "4":
                        int ide = Integer.parseInt(in("ID:"));
                        info(dao.delete(ide) ? "Excluído" : "Não encontrado");
                        break;
                }
            } catch (Exception e) {
                err("Erro: " + e.getMessage());
            }
        } while (!"0".equals(op));
    }
}
