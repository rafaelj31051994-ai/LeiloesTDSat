/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class vendasVIEW extends javax.swing.JFrame {

    private JTable tabelaVendas;
    private DefaultTableModel modelo;

    public vendasVIEW() {

        setTitle("Produtos Vendidos");
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);

        JLabel titulo = new JLabel("LISTAGEM DE VENDAS");
        titulo.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 20));

        modelo = new DefaultTableModel(
            new Object[]{"ID", "Nome", "Valor", "Status"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelaVendas = new JTable(modelo);

        JScrollPane painelTabela = new JScrollPane(tabelaVendas);

        JButton btnVoltar = new JButton("Voltar");

        btnVoltar.addActionListener(evt -> {
            dispose();
        });

        JPanel painelInferior = new JPanel();
        painelInferior.add(btnVoltar);

        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));

        JPanel painelTitulo = new JPanel();
        painelTitulo.add(titulo);

        getContentPane().add(painelTitulo, java.awt.BorderLayout.NORTH);
        getContentPane().add(painelTabela, java.awt.BorderLayout.CENTER);
        getContentPane().add(painelInferior, java.awt.BorderLayout.SOUTH);

        listarProdutosVendidos();
    }

    private void listarProdutosVendidos() {

        ProdutosDAO produtosdao = new ProdutosDAO();

        modelo.setRowCount(0);

        ArrayList<ProdutosDTO> listagem =
            produtosdao.listarProdutosVendidos();

        for (ProdutosDTO produto : listagem) {

            modelo.addRow(new Object[]{
                produto.getId(),
                produto.getNome(),
                produto.getValor(),
                produto.getStatus()
            });
        }

        if (listagem.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Nenhum produto vendido foi encontrado."
            );
        }
    }

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {
            new vendasVIEW().setVisible(true);
        });
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
