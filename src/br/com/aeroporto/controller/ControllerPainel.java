package br.com.aeroporto.controller;

import br.com.aeroporto.model.Voo;
import br.com.aeroporto.model.dao.VooDao;

import javax.swing.*;
import java.time.LocalDate;
import java.util.List;

public class ControllerPainel {

    private final VooDao vooDao;

    public ControllerPainel(VooDao v) {
        vooDao = v;
    }

    private String in(String m) {
        return JOptionPane.showInputDialog(null, m);
    }

    private void info(String m) {
        JOptionPane.showMessageDialog(null, m);
    }

    public void mostrar() {
        try {
            String dataStr = in("Data do painel (AAAA-MM-DD):");
            if (dataStr == null || dataStr.isEmpty()) return;

            LocalDate data = LocalDate.parse(dataStr);

            List<Voo> voos = vooDao.findByData(data); 

            if (voos.isEmpty()) {
                info("Nenhum voo para esta data.");
                return;
            }

            StringBuilder sb = new StringBuilder();
            for (Voo v : voos) {
                sb.append(v).append("\n");
            }

            info(sb.toString());

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro no painel: " + e.getMessage());
        }
    }
}
