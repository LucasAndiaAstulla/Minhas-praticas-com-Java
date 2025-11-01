package com.mycompany.projetoatleta;


import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

class Pessoa {
    String nome;
    String sexo;

    public Pessoa(String nome, String sexo) {
        this.nome = nome;
        this.sexo = sexo;
    }
}

class Atleta extends Pessoa {
    String pais;
    double tempo;

    public Atleta(String nome, String sexo, String pais, double tempo) {
        super(nome, sexo);
        this.pais = pais;
        this.tempo = tempo;
    }
}

public class ProjetoAtleta extends JFrame implements ActionListener {
    ArrayList<Atleta> atletas = new ArrayList<>();
    Queue<Atleta> homens = new LinkedList<>();
    Stack<Atleta> mulheres = new Stack<>();

    JTextArea areaTexto;
    JTextField nomeTextField, paisTextField, tempoTextField;
    JRadioButton masculinoRadioButton, femininoRadioButton;

    public ProjetoAtleta() {
        // Configurações da janela
        setTitle("Projeto Atleta");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());

        // Adição de campos para informações
        JLabel nameLabel = new JLabel("Nome do Atleta:");
        panel.add(nameLabel, new GridBagConstraints(0, 0, 1, 1, 0.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE,
                new Insets(5, 5, 5, 5), 0, 0));

        nomeTextField = new JTextField(20);
        panel.add(nomeTextField, new GridBagConstraints(1, 0, 3, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL,
                new Insets(5, 5, 5, 5), 0, 0));

        JLabel sexoLabel = new JLabel("Sexo:");
        panel.add(sexoLabel, new GridBagConstraints(0, 1, 1, 1, 0.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE,
                new Insets(5, 5, 5, 5), 0, 0));

        masculinoRadioButton = new JRadioButton("Masculino");
        femininoRadioButton = new JRadioButton("Feminino");
        ButtonGroup sexoButtonGroup = new ButtonGroup();
        sexoButtonGroup.add(masculinoRadioButton);
        sexoButtonGroup.add(femininoRadioButton);
        JPanel sexoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        sexoPanel.add(masculinoRadioButton);
        sexoPanel.add(femininoRadioButton);
        panel.add(sexoPanel, new GridBagConstraints(1, 1, 1, 1, 0.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE,
                new Insets(5, 5, 5, 5), 0, 0));

        JLabel paisLabel = new JLabel("País:");
        panel.add(paisLabel, new GridBagConstraints(2, 1, 1, 1, 0.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE,
                new Insets(5, 5, 5, 5), 0, 0));

        paisTextField = new JTextField(10);
        panel.add(paisTextField, new GridBagConstraints(3, 1, 1, 1, 1.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL,
                new Insets(5, 5, 5, 5), 0, 0));

        JLabel timeLabel = new JLabel("Tempo:");
        panel.add(timeLabel, new GridBagConstraints(0, 2, 1, 1, 0.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE,
                new Insets(5, 5, 5, 5), 0, 0));

        tempoTextField = new JTextField(10);
        panel.add(tempoTextField, new GridBagConstraints(1, 2, 1, 1, 0.0, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.HORIZONTAL,
                new Insets(5, 5, 5, 5), 0, 0));

        // Adição de varios botões
        JButton cadastrarButton = new JButton("Cadastrar");
        cadastrarButton.addActionListener(this);
        panel.add(cadastrarButton, new GridBagConstraints(0, 3, 1, 1, 0.5, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE,
                new Insets(5, 5, 5, 5), 0, 0));

        JButton listarButton = new JButton("Listar Cadastro");
        listarButton.addActionListener(this);
        panel.add(listarButton, new GridBagConstraints(1, 3, 1, 1, 0.5, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE,
                new Insets(5, 5, 5, 5), 0, 0));

        JButton melhorTempoMulherButton = new JButton("Melhor Tempo Mulher");
        melhorTempoMulherButton.addActionListener(this);
        panel.add(melhorTempoMulherButton, new GridBagConstraints(2, 3, 1, 1, 0.5, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE,
                new Insets(5, 5, 5, 5), 0, 0));

        JButton mediaGeralButton = new JButton("Mostrar Média");
        mediaGeralButton.addActionListener(this);
        panel.add(mediaGeralButton, new GridBagConstraints(3, 3, 1, 1, 0.5, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE,
                new Insets(5, 5, 5, 5), 0, 0));

        JButton mostrarPilhaButton = new JButton("Mostrar Pilha");
        mostrarPilhaButton.addActionListener(this);
        panel.add(mostrarPilhaButton, new GridBagConstraints(0, 4, 1, 1, 0.5, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE,
                new Insets(5, 5, 5, 5), 0, 0));

        JButton mostrarFilaButton = new JButton("Mostrar Fila");
        mostrarFilaButton.addActionListener(this);
        panel.add(mostrarFilaButton, new GridBagConstraints(1, 4, 1, 1, 0.5, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE,
                new Insets(5, 5, 5, 5), 0, 0));

        JButton retirarDaPilhaButton = new JButton("Retirar da Pilha");
        retirarDaPilhaButton.addActionListener(this);
        panel.add(retirarDaPilhaButton, new GridBagConstraints(2, 4, 1, 1, 0.5, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE,
                new Insets(5, 5, 5, 5), 0, 0));

        JButton retirarDaFilaButton = new JButton("Retirar da Fila");
        retirarDaFilaButton.addActionListener(this);
        panel.add(retirarDaFilaButton, new GridBagConstraints(3, 4, 1, 1, 0.5, 0.0,
                GridBagConstraints.WEST, GridBagConstraints.NONE,
                new Insets(5, 5, 5, 5), 0, 0));

        areaTexto = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(areaTexto);

        add(panel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    public void actionPerformed(ActionEvent e) {
        String actionCommand = e.getActionCommand();
        switch (actionCommand) {
            case "Cadastrar":
                cadastrarAtleta();
                break;
            case "Listar Cadastro":
                listarCadastro();
                break;
            case "Melhor Tempo Mulher":
                melhorTempoMulher();
                break;
            case "Mostrar Média":
                mediaGeral();
                break;
            case "Mostrar Pilha":
                mostrarPilha();
                break;
            case "Mostrar Fila":
                mostrarFila();
                break;
            case "Retirar da Pilha":
                retirarDaPilha();
                break;
            case "Retirar da Fila":
                retirarDaFila();
                break;
            default:
                break;
        }
    }

    public void cadastrarAtleta() {
        String nome = nomeTextField.getText();
        String sexo = masculinoRadioButton.isSelected() ? "Masculino" : "Feminino";
        String pais = paisTextField.getText();
        double tempo = Double.parseDouble(tempoTextField.getText());

        Atleta novoAtleta = new Atleta(nome, sexo, pais, tempo);
        atletas.add(novoAtleta);

        if (sexo.equals("Masculino")) {
            homens.add(novoAtleta);
        } else {
            mulheres.push(novoAtleta);
        }
        JOptionPane.showMessageDialog(this, "Atleta cadastrado com sucesso!");
        limparCampos();
    }

    public void listarCadastro() {
        if (!atletas.isEmpty()) {
            StringBuilder lista = new StringBuilder();
            for (Atleta atleta : atletas) {
                lista.append("Nome: ").append(atleta.nome).append(", Sexo: ").append(atleta.sexo)
                        .append(", País: ").append(atleta.pais).append(", Tempo: ").append(atleta.tempo).append("\n");
            }
            areaTexto.setText(lista.toString());
        } else {
            JOptionPane.showMessageDialog(this, "Nenhum atleta cadastrado.");
        }
    }

    public void melhorTempoMulher() {
        if (!mulheres.isEmpty()) {
            double menorTempo = mulheres.peek().tempo;
            Atleta melhorAtleta = mulheres.peek();
            for (Atleta mulher : mulheres) {
                if (mulher.tempo < menorTempo) {
                    menorTempo = mulher.tempo;
                    melhorAtleta = mulher;
                }
            }
            JOptionPane.showMessageDialog(this, "Melhor tempo entre as mulheres:\n" +
                    "Nome: " + melhorAtleta.nome + "\n" +
                    "País: " + melhorAtleta.pais + "\n" +
                    "Tempo: " + melhorAtleta.tempo);
        } else {
            JOptionPane.showMessageDialog(this, "Nenhuma mulher cadastrada.");
        }
    }

    public void mediaGeral() {
        if (!atletas.isEmpty()) {
            double somaTempos = 0;
            for (Atleta atleta : atletas) {
                somaTempos += atleta.tempo;
            }
            double media = somaTempos / atletas.size();
            JOptionPane.showMessageDialog(this, "Média geral de tempos: " + media);
        } else {
            JOptionPane.showMessageDialog(this, "Nenhum atleta cadastrado.");
        }
    }

    public void mostrarPilha() {
        if (!mulheres.isEmpty()) {
            StringBuilder lista = new StringBuilder();
            for (Atleta mulher : mulheres) {
                lista.append("Nome: ").append(mulher.nome).append(", Sexo: ").append(mulher.sexo)
                        .append(", País: ").append(mulher.pais).append(", Tempo: ").append(mulher.tempo).append("\n");
            }
            JOptionPane.showMessageDialog(this, "Atletas na pilha (Mulheres):\n" + lista.toString());
        } else {
            JOptionPane.showMessageDialog(this, "Nenhuma mulher cadastrada na pilha.");
        }
    }

    public void mostrarFila() {
        if (!homens.isEmpty()) {
            StringBuilder lista = new StringBuilder();
            for (Atleta homem : homens) {
                lista.append("Nome: ").append(homem.nome).append(", Sexo: ").append(homem.sexo)
                        .append(", País: ").append(homem.pais).append(", Tempo: ").append(homem.tempo).append("\n");
            }
            JOptionPane.showMessageDialog(this, "Atletas na fila (Homens):\n" + lista.toString());
        } else {
            JOptionPane.showMessageDialog(this, "Nenhum homem cadastrado na fila.");
        }
    }

    public void retirarDaPilha() {
        if (!mulheres.isEmpty()) {
            Atleta removido = mulheres.pop();
            JOptionPane.showMessageDialog(this, "Atleta removido da pilha (Mulheres):\n" +
                    "Nome: " + removido.nome + "\n" +
                    "Sexo: " + removido.sexo + "\n" +
                    "País: " + removido.pais + "\n" +
                    "Tempo: " + removido.tempo);
        } else {
            JOptionPane.showMessageDialog(this, "Nenhuma mulher cadastrada na pilha.");
        }
    }

    public void retirarDaFila() {
        if (!homens.isEmpty()) {
            Atleta removido = homens.poll();
            JOptionPane.showMessageDialog(this, "Atleta removido da fila (Homens):\n" +
                    "Nome: " + removido.nome + "\n" +
                    "Sexo: " + removido.sexo + "\n" +
                    "País: " + removido.pais + "\n" +
                    "Tempo: " + removido.tempo);
        } else {
            JOptionPane.showMessageDialog(this, "Nenhum homem cadastrado na fila.");
        }
    }

    public void limparCampos() {
        nomeTextField.setText("");
        masculinoRadioButton.setSelected(false);
        femininoRadioButton.setSelected(false);
        paisTextField.setText("");
        tempoTextField.setText("");
    }

    public static void main(String[] args) {
        ProjetoAtleta projetoAtleta = new ProjetoAtleta();
        projetoAtleta.setVisible(true);
    }
}


