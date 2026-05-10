package br.com.aeroporto.controller;

import br.com.aeroporto.model.*;
import br.com.aeroporto.model.dao.*;

import javax.swing.*;
import java.util.List;

public class ControllerEntradas {

    private final EntradaAeroportoDao entAeroDao;
    private final EntradaAviaoDao entAviaoDao;
    private final TicketDao ticketDao;
    private final CheckInDao checkInDao;
    private final VooAssentoDao vooAssentoDao;

    public ControllerEntradas(
            EntradaAeroportoDao ea,
            EntradaAviaoDao ev,
            TicketDao t,
            CheckInDao c,
            VooAssentoDao v
    ) {
        entAeroDao = ea;
        entAviaoDao = ev;
        ticketDao = t;
        checkInDao = c;
        vooAssentoDao = v;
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
            op = in(
                "Entradas:\n" +
                "1 - Entrada no aeroporto\n" +
                "2 - Entrada no avião\n" +
                "3 - Listar entradas no aeroporto\n" +
                "4 - Listar entradas no avião\n" +
                "0 - Voltar"
            );

            if (op == null) return;

            switch (op) {

                case "1": {
                    String cod = in("Código do ticket:");
                    if (cod == null) break;

                    Ticket t = ticketDao.findByCodigo(cod);
                    if (t == null) {
                        err("Ticket inválido");
                        break;
                    }

                    if (checkInDao.findByTicket(t.getId()) == null) {
                        err("Passageiro ainda NÃO realizou check-in!");
                        break;
                    }

                    EntradaAeroporto ea = new EntradaAeroporto();
                    ea.setTicket(t);
                    entAeroDao.create(ea);

                    info(" Entrada no aeroporto registrada!");
                    break;
                }

                case "2": {
                    String cod = in("Código do ticket:");
                    if (cod == null) break;

                    Ticket t2 = ticketDao.findByCodigo(cod);
                    if (t2 == null) {
                        err("Ticket inválido");
                        break;
                    }

                    if (checkInDao.findByTicket(t2.getId()) == null) {
                        err("Passageiro ainda NÃO fez check-in!");
                        break;
                    }

                    boolean passouAeroporto = false;
                    List<EntradaAeroporto> aeroEntradas = entAeroDao.readAll();

                    for (EntradaAeroporto x : aeroEntradas) {
                        if (x.getTicket().getId() == t2.getId()) {
                            passouAeroporto = true;
                            break;
                        }
                    }

                    if (!passouAeroporto) {
                        err("Passageiro ainda NÃO entrou no aeroporto!");
                        break;
                    }

                    String codigoAssento = in("Código do assento:");

                    VooAssento assento = vooAssentoDao.findByVooAndAssento(
                    t2.getVoo(),
                     codigoAssento
                    );

                    if (assento == null) {
                        err("Passageiro ainda NÃO escolheu assento!");
                        break;
                    }

                    EntradaAviao ev = new EntradaAviao();
                    ev.setTicket(t2);
                    entAviaoDao.create(ev);

                    info(" Entrada no avião registrada!");
                    break;
                }

                case "3": {
                    List<EntradaAeroporto> aa = entAeroDao.readAll();
                    StringBuilder sba = new StringBuilder();

                    for (EntradaAeroporto x : aa) {
                        sba.append("#")
                           .append(x.getId())
                           .append(" - Ticket: ")
                           .append(x.getTicket().getCodigo())
                           .append("\n");
                    }

                    info(aa.isEmpty() ? "Sem registros" : sba.toString());
                    break;
                }

                case "4": {
                    List<EntradaAviao> avs = entAviaoDao.readAll();
                    StringBuilder sbv = new StringBuilder();

                    for (EntradaAviao x : avs) {
                        sbv.append("#")
                           .append(x.getId())
                           .append(" - Ticket: ")
                           .append(x.getTicket().getCodigo())
                           .append("\n");
                    }

                    info(avs.isEmpty() ? "Sem registros" : sbv.toString());
                    break;
                }
            }

        } while (!"0".equals(op));
    }
}
