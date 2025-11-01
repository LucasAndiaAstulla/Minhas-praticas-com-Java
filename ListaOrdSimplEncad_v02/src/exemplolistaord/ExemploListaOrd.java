package exemplolistaord;

public class ExemploListaOrd {

    public static void main(String[] args) {
        ListaOrd<Aluno> listaAlunos = new ListaOrd<Aluno>();
        listaAlunos.insert(new Aluno("8888", "Caio Silva", 54, 'M'));
        listaAlunos.insert(new Aluno("7777", "Roberto Ledon", 92, 'M'));
        listaAlunos.insert(new Aluno("6666", "Zoe Valdes", 107, 'F'));
        listaAlunos.insert(new Aluno("2222", "Amilton Alves", 29, 'M'));
        listaAlunos.insert(new Aluno("4444", "Ana Lopes", 26, 'F'));
        listaAlunos.insert(new Aluno("9999", "Juan Felipe", 87, 'M'));
        listaAlunos.insert(new Aluno("1111", "Renata Souza", 24, 'F'));
        listaAlunos.insert(new Aluno("3333", "Pedro Lima", 25, 'M'));

        System.out.println("\n\nLista de objetos da classe Aluno, em ordem crescente pelos nomes: \n"
                + listaAlunos.toString2());

        //Sem precisar criar um vetor com toArray().
        //Implemente antes getHead() na lista ordenada.
        
        // 1) Elabore uma lógica de processamento geral: 
        //    contar alunos homens e mulheres.
        
        int qtdeMulh = 0, qtdeHom = 0;
        Node aux = listaAlunos.getHead();
        while (aux != null) {
            Aluno alu = (Aluno)aux.getValue();
            if (alu.getSexo() == 'F') {
                qtdeMulh++;
            } else {
                qtdeHom++;
            }
            aux = aux.getNext();
        }
        System.out.println("A qtde. de mulheres é: " + qtdeMulh);
        System.out.println("A qtde. de homems é: " + qtdeHom);

        // 2) Calcular a média das idades dos atletas 
        //    cadastrados com sexo 'M'.  
        
        float somaIdHom = 0;
        int qHomens = 0;
        aux = listaAlunos.getHead(); //colocamos aux novamente no início
        while (aux != null) {
            Aluno alu = (Aluno)aux.getValue();
            if ( alu.getSexo() == 'M' ) {
                somaIdHom += alu.getIdade();
                qHomens++;  // ou: qHomens = qHomens + 1;   ou ++qHomens;
            }
            aux = aux.getNext();
        }
        System.out.println("A média das idades dos homens é:  " 
                           + somaIdHom/qHomens  );
        
        // 3) Determinar (e visualizar na tela) o aluno/a 
        //    mais velho
        
        float maior = 0;
        Aluno alunoMaisVelho = null;
        aux = listaAlunos.getHead(); //colocamos aux novamente no início
        while (aux != null) {
            Aluno alu = (Aluno)aux.getValue();
            if ( alu.getIdade() > maior  ) {
                maior = alu.getIdade();  //substituir
                alunoMaisVelho = alu; //guardo este aluno
            }
            aux = aux.getNext();
        }
        System.out.println("O aluno/a mais velho/a é:  \n" 
                           + alunoMaisVelho.toString() );
        
        // 4) Determinar (e visualizar na tela) a aluna
        //    mais jovem
        
        float menor = 9999;  //suponhamos um valor inicial grande
        Aluno alunaMaisJovem = null;
        aux = listaAlunos.getHead(); //colocamos aux novamente no início
        while (aux != null) {
            Aluno alu = (Aluno)aux.getValue();
            if ( alu.getSexo() == 'F' && alu.getIdade() < menor  ) {
                menor = alu.getIdade();  //substituir
                alunaMaisJovem = alu; //guardo esta aluna
            }
            aux = aux.getNext();
        }
        System.out.println("A aluna mais jovem é:  \n" 
                           + alunaMaisJovem.toString() );        
        
        System.out.println("\n\n");
    }

}
