package br.com.aeroporto.controller;

import br.com.aeroporto.model.*;
import br.com.aeroporto.model.dao.TicketDao;
import br.com.aeroporto.model.dao.VooDao;
import br.com.aeroporto.model.dao.PassageiroDao;
import java.util.List;

import javax.swing.*;

public class ControllerTicket {
    private final TicketDao ticketDao;
    private final VooDao vooDao;
    private final PassageiroDao passageiroDao;

    public ControllerTicket(TicketDao t, VooDao v, PassageiroDao p) {
        ticketDao = t;
        vooDao = v;
        passageiroDao = p;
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
            op = in("Ticket/Compra:\n1-Comprar\n2-Listar\n3-Excluir\n0-Voltar");
            if (op == null)
                return;
            try {
                switch (op) {
                    case "1":
                        int idV = Integer.parseInt(in("ID do voo:"));
                        Voo v = vooDao.read(idV);
                        if (v == null) {
                            err("Voo inexistente");
                            break;
                        }
                        int idP = Integer.parseInt(in("ID do passageiro:"));
                        Passageiro p = passageiroDao.read(idP);
                        if (p == null) {
                            err("Passageiro inexistente");
                            break;
                        }
                        double valor = Double.parseDouble(in("Valor (R$):"));
                        Ticket t = new Ticket();
                        t.setVoo(v);
                        t.setPassageiro(p);
                        t.setValor(valor);
                        t.setCodigo(gerarCodigo());
                        ticketDao.create(t);
                        info("Ticket criado: " + t.getCodigo());
                        break;
                    case "2":
                        List<Ticket> arr = ticketDao.readAll();
                        if (arr == null) {
                            info("Sem registros");
                            break;
                        }
                        StringBuilder sb = new StringBuilder();
                        for (Ticket x : arr)
                            if (x != null)
                            sb.append("#").append(x.getId()).append(" - ").append(x).append("\n");
                        info(sb.toString());
                        break;
                    case "3":
                        int id = Integer.parseInt(in("ID:"));
                        info(ticketDao.delete(id) ? "Excluído" : "Não encontrado");
                        break;
                }
            } catch (Exception e) {
                err("Erro: " + e.getMessage());
            }
        } while (!"0".equals(op));
    }

    private String gerarCodigo() {
        String al = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5; i++)
            sb.append(al.charAt((int) (Math.random() * al.length())));
        return sb.toString();
    }
}
