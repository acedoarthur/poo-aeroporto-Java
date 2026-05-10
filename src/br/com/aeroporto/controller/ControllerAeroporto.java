package br.com.aeroporto.controller;

import br.com.aeroporto.model.Aeroporto;
import br.com.aeroporto.model.dao.AeroportoDao;
import java.util.List;

import javax.swing.*;

public class ControllerAeroporto {
    private final AeroportoDao dao;

    public ControllerAeroporto(AeroportoDao d) {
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
            op = in("CRUD Aeroporto:\n1-Criar\n2-Listar\n3-Atualizar\n4-Excluir\n0-Voltar");
            if (op == null)
                return;
            try {
                switch (op) {
                    case "1":
                        Aeroporto a = new Aeroporto();
                        a.setNome(in("Nome:"));
                        a.setAbreviacao(in("Abreviação:"));
                        a.setCidade(in("Cidade:"));
                        dao.create(a);
                        info("Criado #" + a.getId());
                        break;
                    case "2":
                        List<Aeroporto> arr = dao.readAll();
                        if (arr == null) {
                            info("Sem registros");
                            break;
                        }
                        StringBuilder sb = new StringBuilder();
                        for (Aeroporto x : arr){
                            if (x != null)    
                                sb.append("#").append(x.getId()).append(" - ").append(x).append("\n");
                        }
                        info(sb.toString());
                        break;
                    case "3":
                        int id = Integer.parseInt(in("ID:"));
                        Aeroporto au = dao.read(id);
                        if (au == null) {
                            err("Não encontrado");
                            break;
                        }
                        String nome = in("Nome (" + au.getNome() + "): ");
                        if (nome != null && !nome.isEmpty())
                            au.setNome(nome);
                        String ab = in("Abreviação (" + au.getAbreviacao() + "): ");
                        if (ab != null && !ab.isEmpty())
                            au.setAbreviacao(ab);
                        String cid = in("Cidade (" + au.getCidade() + "): ");
                        if (cid != null && !cid.isEmpty())
                            au.setCidade(cid);
                        dao.update(au);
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
