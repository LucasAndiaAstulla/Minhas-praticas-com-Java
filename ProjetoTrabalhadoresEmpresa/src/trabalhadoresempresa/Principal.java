package trabalhadoresempresa;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.*;
import java.awt.*;

public class Principal extends javax.swing.JFrame {

    private ArrayList trab = new ArrayList();
    private AVLTree arvoreAVL = new AVLTree();
    private MinHeap minHeap = new MinHeap();

    private void exibirAutores() {
        JFrame autoresFrame = new JFrame("Autores do Projeto");
        autoresFrame.setSize(850, 350);
        autoresFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        autoresFrame.setLayout(new BorderLayout());

// Painel principal com FlowLayout para organizar em linha
        JPanel painel = new JPanel();
        painel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20)); // Adiciona espaço entre os autores

        String[][] autores = {
            {"Lucas Andia Astulla", "34009884", "imagens/imagemTeste.png"},
            {"Danilo Araujo", "RGM67890", "imagens/imagemTeste.png"},
            {"Carlos Eduardo", "RGM11223", "imagens/imagemTeste.png"},
            {"Pedro Brito do Nascimento", "RGM44556", "imagens/imagemTeste.png"},
            {"Igor Salmont", "RGM78901", "imagens/imagemTeste.png"}
        };

        for (String[] autor : autores) {
            JPanel autorPanel = new JPanel();
            autorPanel.setLayout(new BoxLayout(autorPanel, BoxLayout.Y_AXIS));
            autorPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

            // Adiciona imagem do autor
            JLabel imagemLabel = new JLabel();
            ImageIcon icon = new ImageIcon(autor[2]);
            Image img = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
            imagemLabel.setIcon(new ImageIcon(img));
            imagemLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            autorPanel.add(imagemLabel);

            // Adiciona nome e RGM
            JLabel nomeLabel = new JLabel(autor[0]);
            nomeLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
            nomeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            autorPanel.add(nomeLabel);

            JLabel rgmLabel = new JLabel("RGM: " + autor[1]);
            rgmLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            autorPanel.add(rgmLabel);

            painel.add(autorPanel);
        }

// Botão para encerrar o programa
        JButton botaoEncerrar = new JButton("Encerrar Programa");
        botaoEncerrar.setAlignmentX(Component.CENTER_ALIGNMENT);
        botaoEncerrar.addActionListener(e -> System.exit(0));

// Adiciona o painel de autores e o botão ao frame
        autoresFrame.add(painel, BorderLayout.CENTER);
        autoresFrame.add(botaoEncerrar, BorderLayout.PAGE_END);

        autoresFrame.setVisible(true);
    }

    public Principal() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jToolBar1 = new javax.swing.JToolBar();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea2 = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Projeto - ED-II");
        setBackground(new java.awt.Color(233, 224, 209));

        jButton1.setBackground(new java.awt.Color(233, 224, 209));
        jButton1.setFont(new java.awt.Font("SansSerif", 1, 10)); // NOI18N
        jButton1.setText("<html>Mostrar os trabalhadores</html>");
        jButton1.setActionCommand("");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jScrollPane2.setBackground(new java.awt.Color(204, 204, 204));
        jScrollPane2.setBorder(null);

        jTextArea1.setEditable(false);
        jTextArea1.setBackground(new java.awt.Color(204, 204, 204));
        jTextArea1.setColumns(20);
        jTextArea1.setFont(new java.awt.Font("Segoe UI", 0, 10)); // NOI18N
        jTextArea1.setLineWrap(true);
        jTextArea1.setRows(3);
        jTextArea1.setText("Ao clicar no botão ao lado serão carregados no ArrayList 'trab' os dados de vários objetos da classe Trabalhador, que se encontram no arquivo trabs.dat (deve estar em C:\\temp) e mostrados na área de texto.");
        jTextArea1.setWrapStyleWord(true);
        jTextArea1.setAutoscrolls(false);
        jTextArea1.setBorder(null);
        jTextArea1.setEnabled(false);
        jTextArea1.setFocusable(false);
        jScrollPane2.setViewportView(jTextArea1);

        jToolBar1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jToolBar1.setRollover(true);

        jButton4.setFont(new java.awt.Font("SansSerif", 1, 10)); // NOI18N
        jButton4.setText("Processar");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton5.setFont(new java.awt.Font("SansSerif", 1, 10)); // NOI18N
        jButton5.setText("Crescente");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton6.setFont(new java.awt.Font("SansSerif", 1, 10)); // NOI18N
        jButton6.setText("Decrescente");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jButton7.setFont(new java.awt.Font("SansSerif", 1, 10)); // NOI18N
        jButton7.setText("Autores");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        jButton8.setFont(new java.awt.Font("SansSerif", 1, 10)); // NOI18N
        jButton8.setText("Capacitação");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        jScrollPane1.setAutoscrolls(true);

        jTextArea2.setColumns(20);
        jTextArea2.setRows(5);
        jScrollPane1.setViewportView(jTextArea2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jToolBar1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(44, 44, 44)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 602, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 785, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(48, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(73, 73, 73)
                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(73, 73, 73)
                .addComponent(jButton6)
                .addGap(65, 65, 65)
                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(60, 60, 60)
                .addComponent(jButton8)
                .addGap(67, 67, 67))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jToolBar1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 343, Short.MAX_VALUE)
                .addGap(45, 45, 45)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton8)
                    .addComponent(jButton7)
                    .addComponent(jButton5)
                    .addComponent(jButton6)
                    .addComponent(jButton4))
                .addGap(47, 47, 47))
        );

        setSize(new java.awt.Dimension(898, 576));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        carregar("C:/temp/trabs.dat", trab);
        for (Object obj : trab) {
            if (obj instanceof Trabalhador) {
                arvoreAVL.insert((Trabalhador) obj);
            }
        }
        mostraTrabalhadoresCadastrados();
    }//GEN-LAST:event_jButton1ActionPerformed


    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        ArrayList<Trabalhador> trabalhadoresDecrescentes = arvoreAVL.reverseOrder();
        jTextArea2.setText("");
        for (Trabalhador trabalhador : trabalhadoresDecrescentes) {
            jTextArea2.append(trabalhador.toString() + "\n");
        }
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        ArrayList<Trabalhador> trabalhadoresCrescentes = arvoreAVL.inOrder();
        jTextArea2.setText("");
        for (Trabalhador trabalhador : trabalhadoresCrescentes) {
            jTextArea2.append(trabalhador.toString() + "\n");
        }
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed

        // Tenta extrair o trabalhador com a menor idade do heap
        Trabalhador trabalhador = minHeap.extractMin();

        // Verifica se o trabalhador extraído é nulo
        if (trabalhador == null) {
            // Se o heap estiver vazio, procura o trabalhador com 18 anos na lista
            for (Object obj : trab) {
                if (obj instanceof Trabalhador) {
                    Trabalhador t = (Trabalhador) obj;
                    if (t.getIdade() == 18) {
                        trabalhador = t; // Encontra o trabalhador de 18 anos
                        break; // Para a busca
                    }
                }
            }
        }

        // Exibir o trabalhador proposto para capacitação no JTextArea
        if (trabalhador != null) {
            jTextArea2.setText("Trabalhador proposto para capacitação: "
                    + trabalhador.getNome() + ", Idade: " + trabalhador.getIdade());
        } else {
            jTextArea2.setText("Não há trabalhadores disponíveis.");
        }
    }//GEN-LAST:event_jButton8ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        Empresa empresa = new Empresa(trab);
        empresa.processarTrabalhadores();

        StringBuilder resultadoAVL = new StringBuilder("Trabalhadoras (ordem alfabética):\n");
        for (Trabalhador trabalhadora : empresa.getTrabalhadorasEmOrdem()) {
            resultadoAVL.append(trabalhadora.toString()).append("\n");
        }

        StringBuilder resultadoHeap = new StringBuilder("\nTodos os trabalhadores por idade:\n");
        for (Trabalhador trabalhador : empresa.getTodosTrabalhadoresPorPrioridade()) {
            resultadoHeap.append(trabalhador.toString()).append("\n");
        }

        jTextArea2.setText(resultadoAVL.toString() + resultadoHeap.toString());
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        exibirAutores();
    }//GEN-LAST:event_jButton7ActionPerformed

    public boolean carregar(String filename, ArrayList arr) {
        //Este método carrega no vetor 'arr' ('trab') os objetos serializados,
        //que estão gravados em filename (C:/temp/trabs.dat). Copie 
        //este arquivo na pasta C:/temp/ de seu computador.
        FileInputStream fis;
        ObjectInputStream in;
        try {
            fis = new FileInputStream(filename);
            in = new ObjectInputStream(fis);
            arr.clear(); //esvaziamos o ArrayList
            boolean sair = false;
            do {
                try {
                    Object info = in.readObject(); // lê um objeto do arquivo
                    arr.add(info); // adiciona na lista o objeto lido; supondo memória suficiente
                } catch (EOFException normalEof) {
                    sair = true;  // EOF (end of file), é uma situação normal => acabaram os objetos
                }
            } while (!sair);
            in.close();
            fis.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro carregando objetos... " + e.getMessage());
            return false;
        }
        return true;
    }

    public void mostraTrabalhadoresCadastrados() {
        //Mostra na tela os trabalhadores cadastrados no ArrayList 'trab'.
        String cad = "";
        for (int i = 0; i < trab.size(); i++) {
            cad += trab.get(i).toString() + "\n";
        }
        jTextArea2.setText(cad);
        jTextArea2.setCaretPosition(0);
    }

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Principal().setVisible(true);
            }
        });
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextArea jTextArea2;
    private javax.swing.JToolBar jToolBar1;
    // End of variables declaration//GEN-END:variables
}
