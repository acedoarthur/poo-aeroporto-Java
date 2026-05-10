package br.com.aeroporto.service;

import br.com.aeroporto.model.*;
import br.com.aeroporto.model.dao.*;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;

import java.io.FileOutputStream;
import java.time.LocalDate;
import java.util.List;

public class RelatorioPdfService {

    private final VooDao vooDao;
    private final TicketDao ticketDao;
    private final BoardingPassDao boardingPassDao;
    private final VooAssentoDao vooAssentoDao;

    public RelatorioPdfService(VooDao v, TicketDao t, BoardingPassDao b, VooAssentoDao a) {
        vooDao = v;
        ticketDao = t;
        boardingPassDao = b;
        vooAssentoDao = a;
    }

    public void gerarRelatorio(LocalDate data, Aeroporto aeroportoOrigem, String caminhoArquivo) {
        try {
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(caminhoArquivo));
            document.open();

            Font titulo = new Font(Font.HELVETICA, 16, Font.BOLD);
            Font normal = new Font(Font.HELVETICA, 12);

            document.add(new Paragraph("RELATÓRIO DE VOOS", titulo));
            document.add(new Paragraph("Data: " + data));
            document.add(new Paragraph("Aeroporto: " + aeroportoOrigem.getNome()));
            document.add(new Paragraph(" "));

            List<Voo> voos = vooDao.readAll();

            for (Voo v : voos) {

                if (v.getOrigem().getId() != aeroportoOrigem.getId())
                    continue;

                if (!v.getData().toLocalDate().equals(data))
                    continue;

                document.add(new Paragraph("===================================="));
                document.add(new Paragraph("Voo #" + v.getId()));
                document.add(new Paragraph("Destino: " + v.getDestino().getNome()));
                document.add(new Paragraph("Horário: " + v.getData()));
                document.add(new Paragraph("Estado: " + v.getEstado()));
                document.add(new Paragraph(" "));

                document.add(new Paragraph("PASSAGEIROS:", titulo));

                List<Ticket> tickets = ticketDao.readAll();
                for (Ticket t : tickets) {
                    if (t.getVoo().getId() == v.getId()) {
                        document.add(new Paragraph(
                                "- " + t.getPassageiro().getNome() +
                                " | Ticket: " + t.getCodigo(),
                                normal
                        ));
                    }
                }

                document.add(new Paragraph(" "));
                document.add(new Paragraph("ASSENTOS OCUPADOS:", titulo));

                List<VooAssento> assentos = vooAssentoDao.readAll();
                for (VooAssento a : assentos) {
                    if (a != null && a.getVoo().getId() == v.getId()) {
                        document.add(new Paragraph(
                                "- Assento " + a.getCodigoAssento() +
                                " | Passageiro: " + a.getPassageiro().getNome(),
                                normal
                        ));
                    }
                }

                document.add(new Paragraph(" "));
                document.add(new Paragraph("BOARDING PASSES:", titulo));

                List<BoardingPass> bps = boardingPassDao.readAll();
                for (BoardingPass bp : bps) {
                    if (bp.getTicket().getVoo().getId() == v.getId()) {
                        document.add(new Paragraph(
                                "- Boarding Pass: " + bp.getCodigo() +
                                " | Passageiro: " + bp.getTicket().getPassageiro().getNome(),
                                normal
                        ));
                    }
                }

                document.add(new Paragraph(" "));
            }

            document.close();
            System.out.println("PDF gerado com sucesso em: " + caminhoArquivo);

        } catch (Exception e) {
            throw new RuntimeException("Erro ao gerar PDF: " + e.getMessage());
        }
    }
}
