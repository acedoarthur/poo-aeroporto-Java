package br.com.aeroporto.controller;

import br.com.aeroporto.model.*;
import br.com.aeroporto.model.dao.DespachoBagagemDao;
import br.com.aeroporto.model.dao.TicketDao;

import javax.swing.*;
import java.util.List;

public class ControllerDespacho {

    private final DespachoBagagemDao despDao;
    private final TicketDao ticketDao;

    public ControllerDespacho(DespachoBagagemDao d, TicketDao t) {
        despDao = d;
        ticketDao = t;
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
            op = in("Despacho de Bagagem:\n1 - Despachar\n2 - Listar despachos\n0 - Voltar");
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

                    DespachoBagagem d = new DespachoBagagem();
                    d.setTicket(t);
                    d.setDocumento(in("Documento:"));

                    despDao.create(d);
                    info("Despacho registrado com sucesso!");
                    break;
                }

                case "2": {
                    List<DespachoBagagem> lista = despDao.readAll();
                    StringBuilder sb = new StringBuilder();

                    for (DespachoBagagem x : lista) {
                        sb.append("#")
                          .append(x.getId())
                          .append(" - Ticket ")
                          .append(x.getTicket().getCodigo())
                          .append(" - Doc: ")
                          .append(x.getDocumento())
                          .append("\n");
                    }

                    info(lista.isEmpty() ? "Sem registros" : sb.toString());
                    break;
                }
            }

        } while (!"0".equals(op));
    }
}

