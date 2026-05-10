package br.com.aeroporto.controller;

import br.com.aeroporto.model.Passageiro;
import br.com.aeroporto.model.dao.PassageiroDao;

import javax.swing.*;
import java.time.LocalDate;

public class ControllerPassageiro {

    private final PassageiroDao dao;

    public ControllerPassageiro(PassageiroDao dao) {
        this.dao = dao;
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
            op = in("CRUD Passageiro:\n1-Criar\n2-Listar\n3-Atualizar\n4-Excluir\n0-Voltar");
            if (op == null) {
                return;
            }
            try {
                switch (op) {
                    case "1":
                        Passageiro p = new Passageiro();
                        p.setNome(in("Nome:"));
                        p.setDocumento(in("Documento:"));
                        p.setNascimento(LocalDate.parse(in("Nascimento (AAAA-MM-DD):")));
                        p.setLogin(in("Login:"));
                        p.setSenha(in("Senha:"));
                        dao.create(p);
                        info("Criado #" + p.getId());
                        break;
                    case "2":
                        java.util.List<Passageiro> arr = dao.readAll();
                        if (arr.isEmpty()) {
                            info("Sem registros");
                            break;
                        }
                        StringBuilder sb = new StringBuilder();
                        for (Passageiro x : arr) {
                            sb.append(x).append("\n");
                        }
                        info(sb.toString());
                        break;

                    case "3":
                        int id = Integer.parseInt(in("ID:"));
                        Passageiro pu = dao.read(id);
                        if (pu == null) {
                            err("Não encontrado");
                            break;
                        }
                        String nome = in("Nome (" + pu.getNome() + "): ");
                        if (nome != null && !nome.isEmpty()) {
                            pu.setNome(nome);
                        }
                        String doc = in("Documento (" + pu.getDocumento() + "): ");
                        if (doc != null && !doc.isEmpty()) {
                            pu.setDocumento(doc);
                        }
                        String nasc = in("Nascimento (" + pu.getNascimento() + "): ");
                        if (nasc != null && !nasc.isEmpty()) {
                            pu.setNascimento(LocalDate.parse(nasc));
                        }
                        String login = in("Login (" + pu.getLogin() + "): ");
                        if (login != null && !login.isEmpty()) {
                            pu.setLogin(login);
                        }
                        String senha = in("Senha: ");
                        if (senha != null && !senha.isEmpty()) {
                            pu.setSenha(senha);
                        }
                        dao.update(pu);
                        info("Atualizado");
                        break;
                    case "4":
                        int ide = Integer.parseInt(in("ID:"));
                        info(dao.delete(ide) ? "Excluído" : "Não encontrado");
                        break;
                }
            } catch (Exception e) {
                err("Erro: " + e.getMessage());
            }
        } while (!"0".equals(op));
    }
}
