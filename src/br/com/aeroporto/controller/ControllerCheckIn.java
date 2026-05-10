package br.com.aeroporto.controller;

import br.com.aeroporto.model.*;
import br.com.aeroporto.model.dao.CheckInDao;
import br.com.aeroporto.model.dao.TicketDao;
import br.com.aeroporto.model.dao.BoardingPassDao;

import javax.swing.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

public class ControllerCheckIn {

    private final CheckInDao checkInDao;
    private final TicketDao ticketDao;
    private final BoardingPassDao boardingPassDao;

    public ControllerCheckIn(CheckInDao c, TicketDao t, BoardingPassDao b) {
        checkInDao = c;
        ticketDao = t;
        boardingPassDao = b;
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
            op = in("Check-in:\n1-Fazer check-in\n2-Listar\n0-Voltar");
            if (op == null) {
                return;
            }

            try {
                switch (op) {
                    case "1":
                        String codigo = in("Código do ticket:");
                        Ticket t = ticketDao.findByCodigo(codigo);

                        if (t == null) {
                            err("Ticket inválido");
                            break;
                        }

                        if (checkInDao.findByTicket(t.getId()) != null) {
                            err("Já realizado");
                            break;
                        }

                        CheckIn ci = new CheckIn();
                        ci.setTicket(t);
                        ci.setDocumento(in("Documento:"));
                        checkInDao.create(ci);

                        BoardingPass bp = new BoardingPass();
                        bp.setTicket(t);
                        bp.setCodigo("BP-" + t.getCodigo());
                        boardingPassDao.create(bp);

                        info("Check-in OK e boarding pass gerado.");
                    case "2":
                        List<CheckIn> lista = checkInDao.readAll();

                        if (lista.isEmpty()) {
                            info("Sem registros");
                            break;
                        }

                        StringBuilder sb = new StringBuilder();
                        for (CheckIn x : lista) {
                            sb.append("#")
                                    .append(x.getId())
                                    .append(" - ")
                                    .append(x.getTicket() != null
                                            ? "Ticket [" + x.getTicket().getCodigo() + "]"
                                            : "Ticket [DESVINCULADO]")
                                    .append("\n");
                        }

                        info(sb.toString());
                        break;
                }
            } catch (Exception e) {
                err("Erro: " + e.getMessage());
            }

        } while (!"0".equals(op));
    }
}
