package br.com.aeroporto.controller;

import br.com.aeroporto.model.*;
import br.com.aeroporto.model.dao.VooAssentoDao;
import br.com.aeroporto.model.dao.VooDao;
import br.com.aeroporto.model.dao.PassageiroDao;

import javax.swing.*;
import java.util.List;

public class ControllerAssentos {

    private final VooAssentoDao vooAssentoDao;
    private final VooDao vooDao;
    private final PassageiroDao passageiroDao;

    public ControllerAssentos(VooAssentoDao a, VooDao v, PassageiroDao p) {
        vooAssentoDao = a;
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
            op = in("Assentos:\n1 - Reservar assento\n2 - Listar assentos ocupados\n0 - Voltar");
            if (op == null) return;

            try {
                switch (op) {

                    // ✅ RESERVAR ASSENTO
                    case "1": {
                        int idV = Integer.parseInt(in("ID do voo:"));
                        Voo v = vooDao.read(idV);

                        if (v == null) {
                            err("Voo inexistente");
                            break;
                        }

                        int ocup = vooAssentoDao.contarAssentosOcupados(v);
                        if (ocup >= v.getCapacidade()) {
                            err("Voo lotado");
                            break;
                        }

                        int idP = Integer.parseInt(in("ID do passageiro:"));
                        Passageiro p = passageiroDao.read(idP);

                        if (p == null) {
                            err("Passageiro inexistente");
                            break;
                        }

                        String cod = in("Código do assento (ex: 1A):");
                        if (cod == null || cod.isEmpty()) {
                            err("Código inválido");
                            break;
                        }

                        if (vooAssentoDao.findByVooAndAssento(v, cod) != null) {
                            err("Assento já ocupado");
                            break;
                        }

                        VooAssento va = new VooAssento();
                        va.setVoo(v);
                        va.setPassageiro(p);
                        va.setCodigoAssento(cod);

                        vooAssentoDao.create(va);
                        info(" Assento reservado com sucesso!");
                        break;
                    }

                    case "2": {
                        List<VooAssento> lista = vooAssentoDao.readAll();
                        StringBuilder sb = new StringBuilder();

                        for (VooAssento x : lista) {
                            sb.append(x).append("\n");
                        }

                        info(lista.isEmpty() ? "Sem registros" : sb.toString());
                        break;
                    }
                }

            } catch (Exception e) {
                err("Erro: " + e.getMessage());
            }

        } while (!"0".equals(op));
    }
}
