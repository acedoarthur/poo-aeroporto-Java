package br.com.aeroporto.view;

import br.com.aeroporto.controller.*;
import br.com.aeroporto.model.*;
import br.com.aeroporto.model.dao.*;

import javax.swing.*;
import java.util.List;

public class GUI {

    // DAOs
    private final PassageiroDao passageiroDao = new PassageiroDao();
    private final AeroportoDao aeroportoDao = new AeroportoDao();
    private final CompanhiaAereaDao companhiaAereaDao = new CompanhiaAereaDao();
    private final VooDao vooDao = new VooDao();
    private final TicketDao ticketDao = new TicketDao();
    private final CheckInDao checkInDao = new CheckInDao();
    private final VooAssentoDao vooAssentoDao = new VooAssentoDao();
    private final BoardingPassDao boardingPassDao = new BoardingPassDao();
    private final DespachoBagagemDao despDao = new DespachoBagagemDao();
    private final EntradaAeroportoDao entAeroDao = new EntradaAeroportoDao();
    private final EntradaAviaoDao entAviaoDao = new EntradaAviaoDao();

    // Controllers
    private final ControllerPassageiro cPass = new ControllerPassageiro(passageiroDao);
    private final ControllerAeroporto cAero = new ControllerAeroporto(aeroportoDao);
    private final ControllerCompanhia cCia = new ControllerCompanhia(companhiaAereaDao);
    private final ControllerVoo cVoo = new ControllerVoo(vooDao, aeroportoDao, companhiaAereaDao);
    private final ControllerTicket cTicket = new ControllerTicket(ticketDao, vooDao, passageiroDao);
    private final ControllerCheckIn cCheck = new ControllerCheckIn(checkInDao, ticketDao, boardingPassDao);
    private final ControllerAssentos cAssentos = new ControllerAssentos(vooAssentoDao, vooDao, passageiroDao);
    private final ControllerDespacho cDesp = new ControllerDespacho(despDao, ticketDao);
    private final ControllerEntradas cEnt =  new ControllerEntradas(entAeroDao, entAviaoDao, ticketDao, checkInDao, vooAssentoDao);
    private final ControllerReserva cRes = new ControllerReserva(ticketDao);
    private final ControllerRelatorios cRel = new ControllerRelatorios(ticketDao,aeroportoDao,vooDao,boardingPassDao,vooAssentoDao);
    private final ControllerPainel cPainel = new ControllerPainel(vooDao);

    public static void main(String[] args) {
        System.out.println("Working Directory = " + System.getProperty("user.dir"));
        new GUI().mainMenu();
    }

    private String in(String msg) {
        return JOptionPane.showInputDialog(null, msg);
    }

    public void mainMenu() {
        String op;

        do {
            op = in(
                    "Sistema Aeroporto (Parte 2)\n" +
                    "1) CRUD Passageiro\n" +
                    "2) CRUD Aeroporto\n" +
                    "3) CRUD Companhia Aérea\n" +
                    "4) CRUD Voo\n" +
                    "5) Compra/Ticket\n" +
                    "6) Check-in\n" +
                    "7) Assentos do Voo\n" +
                    "8) Painel de Voos (por dia)\n" +
                    "9) Boarding Pass (listar)\n" +
                    "10) Despacho de Bagagem\n" +
                    "11) Entradas (aeroporto/avião)\n" +
                    "12) Consultar Reserva\n" +
                    "13) Relatórios\n" +
                    "0) Sair"
            );

            if (op == null) break;

            switch (op) {

                case "1":
                    cPass.menu();
                    break;

                case "2":
                    cAero.menu();
                    break;

                case "3":
                    cCia.menu();
                    break;

                case "4":
                    cVoo.menu();
                    break;

                case "5":
                    cTicket.menu();
                    break;

                case "6":
                    cCheck.menu();
                    break;

                case "7":
                    cAssentos.menu();
                    break;

                case "8":
                    cPainel.mostrar();
                    break;

                case "9":
                    List<BoardingPass> lista = boardingPassDao.readAll();

                    if (lista.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Sem registros");
                        break;
                    }

                    StringBuilder sb = new StringBuilder();
                    for (BoardingPass b : lista) {
                        sb.append(b).append("\n");
                    }

                    JOptionPane.showMessageDialog(null, sb.toString());
                    break;

                case "10":
                    cDesp.menu();
                    break;

                case "11":
                    cEnt.menu();
                    break;

                case "12":
                    cRes.consultar();
                    break;

                case "13":
                    cRel.menu();
                    break;
            }

        } while (!"0".equals(op));
    }
}
