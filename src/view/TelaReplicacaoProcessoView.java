package view;

import javax.swing.*;

public class TelaReplicacaoProcessoView extends JFrame {

    private JTextField txtId;
    private JTextField txtProcesso;
    private JTextField txtDescricao;
    private JCheckBox chkHabilitado;
    private JButton btnSalvar;
    private JButton btnCancelar;
    private JButton btnAdicionar;
    private JButton btnBuscar;
    private JButton btnExcluir;

    public TelaReplicacaoProcessoView() {
        setTitle("Cadastro de Processos");
        setSize(620, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);
        setLayout(null);

        btnBuscar = new JButton("Buscar");
        btnAdicionar = new JButton("Adicionar");
        btnSalvar = new JButton("Salvar");
        btnExcluir = new JButton("Excluir");

        btnBuscar.setBounds(10, 10, 100, 30);
        btnAdicionar.setBounds(10, 40, 100, 30);
        btnSalvar.setBounds(10, 70, 100, 30);
        btnExcluir.setBounds(10, 100, 100, 30);
        getContentPane().add(btnBuscar);
        getContentPane().add(btnAdicionar);
        getContentPane().add(btnSalvar);
        getContentPane().add(btnExcluir);

        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(150, 20, 100, 25);
        getContentPane().add(lblId);
        txtId = new JTextField();
        txtId.setBounds(250, 20, 300, 25);
        getContentPane().add(txtId);
        JLabel lblProcesso = new JLabel("Processo:");
        lblProcesso.setBounds(150, 60, 100, 25);
        getContentPane().add(lblProcesso);
        txtProcesso = new JTextField();
        txtProcesso.setBounds(250, 60, 300, 25);
        getContentPane().add(txtProcesso);
        JLabel lblDescricao = new JLabel("Descrição:");
        lblDescricao.setBounds(150, 100, 100, 25);
        getContentPane().add(lblDescricao);
        txtDescricao = new JTextField();
        txtDescricao.setBounds(250, 100, 300, 25);
        getContentPane().add(txtDescricao);
        chkHabilitado = new JCheckBox("Habilitado");
        chkHabilitado.setBounds(250, 140, 150, 25);
        getContentPane().add(chkHabilitado);



    }

    static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TelaReplicacaoProcessoView tela = new TelaReplicacaoProcessoView();
            tela.setVisible(true);
        });
    }
}
