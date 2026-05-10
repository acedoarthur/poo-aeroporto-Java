package br.com.aeroporto.controller;

import br.com.aeroporto.model.Aeroporto;
import br.com.aeroporto.model.Ticket;
import br.com.aeroporto.model.Voo;
import br.com.aeroporto.model.dao.AeroportoDao;
import br.com.aeroporto.model.dao.BoardingPassDao;
import br.com.aeroporto.model.dao.TicketDao;
import br.com.aeroporto.model.dao.VooAssentoDao;
import br.com.aeroporto.model.dao.VooDao;
import br.com.aeroporto.service.RelatorioPdfService;

import java.time.LocalDate;
import java.util.List;

public class ControllerRelatorios {
    private final TicketDao ticketDao;
    private final AeroportoDao aeroportoDao;
    private final VooDao vooDao;
    private final BoardingPassDao boardingPassDao;
    private final VooAssentoDao vooAssentoDao;

    // Construtor recebe todos os DAOs necessários
    public ControllerRelatorios(
            TicketDao t,
            AeroportoDao aDao,
            VooDao vDao,
            BoardingPassDao bDao,
            VooAssentoDao vaDao
    ) {
        ticketDao = t;
        aeroportoDao = aDao;
        vooDao = vDao;
        boardingPassDao = bDao;
        vooAssentoDao = vaDao;
    }

    private String in(String m) {
        return javax.swing.JOptionPane.showInputDialog(null, m);
    }

    private void info(String m) {
        javax.swing.JOptionPane.showMessageDialog(null, m);
    }

    public void menu() {
        String op;
        do {
            op = in("Relatórios:\n" +
                    "1 - Passageiros por saída\n" +
                    "2 - Passageiros por chegada\n" +
                    "3 - Arrecadação por cia/período\n" +
                    "4 - Gerar Relatório PDF\n" +
                    "0 - Voltar");
            if (op == null)
                return;
            switch (op) {
                case "1":
                    passageirosPorPartida();
                    break;
                case "2":
                    passageirosPorChegada();
                    break;
                case "3":
                    arrecadacaoCompanhiaPeriodo();
                    break;
                case "4":
                    gerarRelatorioVoos();
                    break;
            }
        } while (!"0".equals(op));
    }

    private void passageirosPorPartida() {
        String ab = in("Aeroporto de origem (abrev):");
        String data = in("Data (prefixo AAAA-MM-DD ou vazio):");
        if (data != null && data.isEmpty())
            data = null;
        List<Ticket> ts = ticketDao.readAll();
        StringBuilder sb = new StringBuilder();
        for (Ticket t : ts) {
            if (t == null) continue; // evita NullPointerException
            Voo v = t.getVoo();
            if (v == null) continue;

            if (v.getOrigem().getAbreviacao().equalsIgnoreCase(ab)
                    && (data == null || v.getData().toString().startsWith(data)))
                sb.append(t.getPassageiro().getNome()).append(" - Ticket ").append(t.getCodigo()).append("\n");
        }
        info(sb.length() == 0 ? "Sem registros" : sb.toString());
    }

    private void passageirosPorChegada() {
        String ab = in("Aeroporto de destino (abrev):");
        String data = in("Data (prefixo AAAA-MM-DD ou vazio):");
        if (data != null && data.isEmpty())
            data = null;
        List<Ticket> ts = ticketDao.readAll();
        StringBuilder sb = new StringBuilder();
        for (Ticket t : ts) {
            if (t == null) continue;
            Voo v = t.getVoo();
            if (v == null) continue;

            if (v.getDestino().getAbreviacao().equalsIgnoreCase(ab)
                    && (data == null || v.getData().toString().startsWith(data)))
                sb.append(t.getPassageiro().getNome()).append(" - Ticket ").append(t.getCodigo()).append("\n");
        }
        info(sb.length() == 0 ? "Sem registros" : sb.toString());
    }

    private void arrecadacaoCompanhiaPeriodo() {
        String ab = in("Companhia (abrev):");
        String ini = in("Início (AAAA-MM-DD, inclusive):");
        String fim = in("Fim (AAAA-MM-DD, inclusive):");
        if (ab == null || ini == null || fim == null)
            return;
        double total = 0.0;
        List<Ticket> ts = ticketDao.readAll();
        for (Ticket t : ts) {
            if (t == null) continue;
            Voo v = t.getVoo();
            if (v == null) continue;

            String d = v.getData().toLocalDate().toString();
            if (v.getCompanhia().getAbreviacao().equalsIgnoreCase(ab)
                    && d.compareTo(ini) >= 0 && d.compareTo(fim) <= 0)
                total += t.getValor();
        }
        info("Total arrecadado por " + ab + " no período: R$ " + String.format("%.2f", total));
    }

    private void gerarRelatorioVoos() {
        try {
            String dataStr = in("Data (AAAA-MM-DD):");
            if (dataStr == null || dataStr.isEmpty()) {
                info("Data inválida.");
                return;
            }
            LocalDate data = LocalDate.parse(dataStr);

            String abreviacao = in("Aeroporto origem:");
            if (abreviacao == null || abreviacao.isEmpty()) {
                info("Aeroporto inválido.");
                return;
            }

            Aeroporto aero = aeroportoDao.findByAbreviacao(abreviacao);
            if (aero == null) {
                info("Aeroporto não encontrado.");
                return;
            }

            RelatorioPdfService pdf = new RelatorioPdfService(vooDao, ticketDao, boardingPassDao, vooAssentoDao);
            pdf.gerarRelatorio(data, aero, "relatorio_voos.pdf");

            info("PDF gerado com sucesso!");
        } catch (Exception e) {
            info("Erro ao gerar PDF: " + e.getMessage());
        }
    }
}
