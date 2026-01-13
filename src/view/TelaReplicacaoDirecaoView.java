package view;

import database.model.ReplicacaoDirecao;

import javax.swing.*;

public class TelaReplicacaoDirecaoView extends JFrame {

    private JTextField txfId;
    private JTextField txfProcesso;
    private JComboBox<ReplicacaoDirecao> replicacaoDirecao;
    private JTextField txfDirecaoOrigem;
    private JTextField txfDirecaoDestino;
    private JTextField txfUsuarioOrigem;
    private JTextField txfUsuarioDestino;
    private JPasswordField psfSenhaOrigem;
    private JCheckBox chkHabilitado;
    private JButton btnSalvar;
    private JButton btnCancelar;
    private JButton btnCadastrar;
    private JButton btnExcluir;

    public TelaReplicacaoDirecaoView() {
        setTitle("Cadastro de Direções");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);
        setLayout(null);

        btnCadastrar = new JButton("Cadastrar");
        btnSalvar = new JButton("Salvar");
        btnExcluir = new JButton("Excluir");

        btnCadastrar.setBounds(10, 10, 100, 30);
        btnSalvar.setBounds(10, 40, 100, 30);
        btnExcluir.setBounds(10, 70, 100, 30);
        getContentPane().add(btnCadastrar);
        getContentPane().add(btnSalvar);
        getContentPane().add(btnExcluir);

        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(150, 20, 100, 25);
        getContentPane().add(lblId);
        txfId = new JTextField();
        txfId.setBounds(250, 20, 300, 25);
        getContentPane().add(txfId);

        JLabel lblDirecaoOrigem = new JLabel("Direção Origem:");
        lblDirecaoOrigem.setBounds(150, 60, 100, 25);
        getContentPane().add(lblDirecaoOrigem);
        txfDirecaoOrigem = new JTextField();
        txfDirecaoOrigem.setBounds(250, 60, 300, 25);

        JLabel lblDirecaoDestino = new JLabel("Direção Destino:");
        lblDirecaoDestino.setBounds(150, 100, 100, 25);
        getContentPane().add(lblDirecaoDestino);

        txfDirecaoDestino = new JTextField();
        txfDirecaoDestino.setBounds(250, 100, 300, 25);
        getContentPane().add(txfDirecaoDestino);

        JLabel lblUsuarioOrigem = new JLabel("Usuário Origem:");
        lblUsuarioOrigem.setBounds(150, 140, 100, 25);
        getContentPane().add(lblUsuarioOrigem);

        txfUsuarioOrigem = new JTextField();
        txfUsuarioOrigem.setBounds(250, 140, 300, 25);
        getContentPane().add(txfUsuarioOrigem);

        JLabel lblUsuarioDestino = new JLabel("Usuário Destino:");
        lblUsuarioDestino.setBounds(150, 180, 100, 25);
        getContentPane().add(lblUsuarioDestino);

        txfUsuarioDestino = new JTextField();
        txfUsuarioDestino.setBounds(250, 180, 300, 25);
        getContentPane().add(txfUsuarioDestino);

        JLabel lblSenhaOrigem = new JLabel("Senha Origem:");
        lblSenhaOrigem.setBounds(150, 220, 100, 25);
        getContentPane().add(lblSenhaOrigem);
        psfSenhaOrigem = new JPasswordField();
        psfSenhaOrigem.setBounds(250, 220, 300, 25);
        getContentPane().add(psfSenhaOrigem);

        chkHabilitado = new JCheckBox("Habilitado");
        chkHabilitado.setBounds(250, 260, 150, 25);
        getContentPane().add(chkHabilitado);

        getContentPane().add(txfDirecaoOrigem);

        JLabel lblProcesso = new JLabel("Processo:");
        lblProcesso.setBounds(150, 250, 100, 25);
        getContentPane().add(lblProcesso);
        txfProcesso = new JTextField();
        txfProcesso.setBounds(250, 290, 300, 25);
        getContentPane().add(txfProcesso);
    }

    static void main(String[] args) {
        TelaReplicacaoDirecaoView tela = new TelaReplicacaoDirecaoView();
        tela.setVisible(true);
    }
}
