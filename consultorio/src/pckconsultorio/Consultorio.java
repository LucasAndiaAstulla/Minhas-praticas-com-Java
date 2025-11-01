package pckconsultorio;

import java.util.LinkedList;

public class Consultorio extends javax.swing.JFrame {
    private LinkedList<Paciente> fila;  
    private AVLTree arvoreAVL; 
    private javax.swing.JTextArea jTextArea3;

    public Consultorio() {
        initComponents();
        fila = new LinkedList<>();
        arvoreAVL = new AVLTree();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        filaespera = new javax.swing.JButton();
        chamar1 = new javax.swing.JButton();
        registrarfila = new javax.swing.JButton();
        filaespera1 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Consultório");

        jLabel1.setText("Nome do paciente: ");

        jLabel2.setText("RG do paciente: ");

        filaespera.setFont(new java.awt.Font("Calibri", 1, 16)); // NOI18N
        filaespera.setText("Ver a fila de espera");
        filaespera.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                filaesperaActionPerformed(evt);
            }
        });

        chamar1.setFont(new java.awt.Font("Calibri", 1, 16)); // NOI18N
        chamar1.setText("<html>&nbsp;&nbsp;&nbsp;Chamar <br>consultório</html>");
        chamar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chamar1ActionPerformed(evt);
            }
        });

        registrarfila.setFont(new java.awt.Font("Calibri", 1, 18)); // NOI18N
        registrarfila.setText("Registrar");
        registrarfila.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                registrarfilaActionPerformed(evt);
            }
        });

        filaespera1.setFont(new java.awt.Font("Calibri", 1, 16)); // NOI18N
        filaespera1.setText("<html>Pacientes em espera<br/>em ordem alfabética</html>");
        filaespera1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                filaespera1ActionPerformed(evt);
            }
        });

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(filaespera, javax.swing.GroupLayout.DEFAULT_SIZE, 198, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(filaespera1, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(250, 250, 250))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jTextField1, javax.swing.GroupLayout.DEFAULT_SIZE, 117, Short.MAX_VALUE)
                            .addComponent(jTextField2))
                        .addGap(33, 33, 33)
                        .addComponent(registrarfila)
                        .addGap(238, 284, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(chamar1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1)
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(44, 44, 44)
                        .addComponent(registrarfila, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(48, 48, 48)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(filaespera, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(filaespera1, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 106, Short.MAX_VALUE)
                        .addComponent(chamar1, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(66, 66, 66))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1)
                        .addContainerGap())))
        );

        setSize(new java.awt.Dimension(691, 459));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void registrarfilaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_registrarfilaActionPerformed
        String nome = jTextField1.getText().trim();
        String rg = jTextField2.getText().trim();
        
        if (nome.isEmpty() || rg.isEmpty()) {
            jTextArea1.setText("Por favor, preencha todos os campos.");
        } else {
            // Cria um novo paciente
            Paciente paciente = new Paciente(nome, rg);
            
            // Adiciona o paciente à fila
            fila.add(paciente);
            
            // Adiciona o paciente à árvore AVL
            arvoreAVL.insert(paciente);
            
            // Limpa os campos
            jTextField1.setText("");
            jTextField2.setText("");
            
            // Atualiza a visualização
            jTextArea1.setText("Paciente " + nome + " registrado com sucesso.");
        }
    }//GEN-LAST:event_registrarfilaActionPerformed

    private void filaesperaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_filaesperaActionPerformed
        if (fila.isEmpty()) {
            jTextArea1.setText("A fila de espera está vazia.");
        } else {
            StringBuilder filaTexto = new StringBuilder();
            for (Paciente paciente : fila) {
                filaTexto.append(paciente).append("\n");
            }
            jTextArea1.setText("Fila de espera:\n" + filaTexto.toString());
        }
    }//GEN-LAST:event_filaesperaActionPerformed

    private void chamar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chamar1ActionPerformed
        if (fila.isEmpty() || arvoreAVL.getRoot() == null) {
            jTextArea1.setText("Não há pacientes na fila ou na árvore.");
        } else {
            // Chama e remove o primeiro paciente da fila
            Paciente pacienteFila = fila.removeFirst();
            
            // Remove o paciente da árvore AVL
            arvoreAVL.remove(pacienteFila);

            // Exibe o paciente chamado
            jTextArea1.setText("Paciente " + pacienteFila.getNome() + " chamado para o consultório.");
        }
    }//GEN-LAST:event_chamar1ActionPerformed

    private void filaespera1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_filaespera1ActionPerformed
        if (arvoreAVL.getRoot() == null) {
            jTextArea1.setText("A árvore de pacientes está vazia.");
        } else {
            StringBuilder arvoreTexto = new StringBuilder();
            arvoreAVL.inOrderTraversal(arvoreAVL.getRoot(), arvoreTexto);
            jTextArea1.setText("Pacientes em ordem alfabética:\n" + arvoreTexto.toString());
        }
    }//GEN-LAST:event_filaespera1ActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Consultorio().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton chamar1;
    private javax.swing.JButton filaespera;
    private javax.swing.JButton filaespera1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JButton registrarfila;
    // End of variables declaration//GEN-END:variables
}
