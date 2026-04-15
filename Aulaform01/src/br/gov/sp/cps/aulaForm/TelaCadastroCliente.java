package br.gov.sp.cps.aulaForm;

//Importa a biblioteca Swing que contém os componentes gráficos
import javax.swing.*;

import br.gov.sp.cps.controllers.ClienteController;

//Declaração da classe que herda de JFrame
//JFrame representa uma janela gráfica no Java
public class TelaCadastroCliente extends JFrame {

 /**
	 * 
	 */
	private static final long serialVersionUID = 3380577686218387252L;
 

 JLabel lblNome, lblCpf, lblTelefone, lblEmail, lblTitulo;
 
 JTextField txtNome, txtCpf, txtTelefone, txtEmail;


 JTextArea areaMensagem;
 JButton btnCadastrar, btnLimpar, btnSair;
 


 public TelaCadastroCliente() {

    
     setTitle("Cadastro de Clientes");

   
     setSize(500, 400);

     setLocationRelativeTo(null);

    
     setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     setLayout(null);

     lblTitulo = new JLabel("Formulário");
     lblTitulo.setBounds(215, 10, 200, 30);

     add(lblTitulo);

     lblNome = new JLabel("Nome:");

 
     lblNome.setBounds(30, 50, 100, 25);

     
     add(lblNome);


     txtNome = new JTextField();

    
     txtNome.setBounds(130, 50, 250, 25);


     add(txtNome);

     lblCpf = new JLabel("CPF:");

  
     lblCpf.setBounds(30, 90, 100, 25);

     add(lblCpf);

     txtCpf = new JTextField();
    
     txtCpf.setBounds(130, 90, 250, 25);

     add(txtCpf);

     lblTelefone = new JLabel("Telefone:");

     
     lblTelefone.setBounds(30, 130, 100, 25);
     add(lblTelefone);

     txtTelefone = new JTextField();

    
     txtTelefone.setBounds(130, 130, 250, 25);

   
     add(txtTelefone);

     lblEmail = new JLabel("E-mail:");

     lblEmail.setBounds(30, 170, 100, 25);

     add(lblEmail);

     txtEmail = new JTextField();

     txtEmail.setBounds(130, 170, 250, 25);

     add(txtEmail);

     areaMensagem = new JTextArea("Informações");
     
     areaMensagem.setBounds(50,200,400,105);
     
     add(areaMensagem);
     
   
     btnCadastrar = new JButton("Cadastrar");

     btnCadastrar.setBounds(80, 320, 100, 30);

     add(btnCadastrar);
   
     btnLimpar = new JButton("Limpar");

     btnLimpar.setBounds(200, 320, 100, 30);

    
     add(btnLimpar);


     btnSair = new JButton("Sair");

     btnSair.setBounds(320, 320, 100, 30);

     add(btnSair);
     
     
     
     
 ClienteController controller = new ClienteController(
         txtNome,
         txtCpf,
         txtTelefone,
         txtEmail,
         areaMensagem
 );

 btnCadastrar.addActionListener(controller.acaoCadastrar());
 btnLimpar.addActionListener(controller.acaoLimpar());
 btnSair.addActionListener(controller.acaoSair());
}
 
 public static void main(String[] args) {

     TelaCadastroCliente tela = new TelaCadastroCliente();

     tela.setVisible(true);
 }
}