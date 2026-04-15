package br.gov.sp.cps.controllers;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ClienteController {

    private JTextField txtNome;
    private JTextField txtCpf;
    private JTextField txtTelefone;
    private JTextField txtEmail;
    public JTextArea areaMensagem;

    public ClienteController(
            JTextField txtNome,
            JTextField txtCpf,
            JTextField txtTelefone,
            JTextField txtEmail,
            JTextArea areaMensagem
            ) {

        this.txtNome = txtNome;
        this.txtCpf = txtCpf;
        this.txtTelefone = txtTelefone;
        this.txtEmail = txtEmail;
        this.areaMensagem = areaMensagem;
    }

    public ActionListener acaoCadastrar() {
        return new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nome = txtNome.getText();
                String cpf = txtCpf.getText();
                String telefone = txtTelefone.getText();
                String email = txtEmail.getText();
                areaMensagem.setText("Nome: " + nome + "\n"+ "CPF: " +  cpf + "\n" + "Telefone: " + telefone + "\n" + "Email: " + email + "\n");
                               
                
                
            }
        };
    }

    public ActionListener acaoLimpar() {
        return new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtNome.setText("");
                txtCpf.setText("");
                txtTelefone.setText("");
                txtEmail.setText("");
                areaMensagem.setText("Informações");
                txtNome.requestFocus();
                JOptionPane.showMessageDialog(null, "Campos limpos com sucesso!");
            }
        };
    }

    
    public ActionListener acaoSair() {
        return new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        };
    }
}