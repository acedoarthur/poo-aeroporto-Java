package br.com.aeroporto.controller;

import br.com.aeroporto.model.Ticket;
import br.com.aeroporto.model.dao.TicketDao;

import javax.swing.*;

public class ControllerReserva {
    private final TicketDao ticketDao;

    public ControllerReserva(TicketDao t) {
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

    public void consultar() {
        String codigo = in("Código do ticket:");
        String ultNome = in("Último nome do passageiro:");
        Ticket t = ticketDao.findByCodigo(codigo);
        if (t == null || t.getPassageiro() == null) {
            err("Reserva não encontrada");
            return;
        }
        String nome = t.getPassageiro().getNome();
        String[] partes = nome.split(" ");
        String sobrenome = partes.length > 1 ? partes[partes.length - 1] : nome;
        if (!sobrenome.equalsIgnoreCase(ultNome)) {
            err("Dados não conferem");
            return;
        }
        info("Reserva:\n" + t + "\nPassageiro: " + nome);
    }
}
