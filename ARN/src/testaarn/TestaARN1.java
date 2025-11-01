//
// Testes da implementação da árvore árvore rubro-negra (ARN).
// © Manuel Fdez. Paradela Ledón, 2021. 
// 
package testaarn;

public class TestaARN1 {

    public static void main(String[] args) {
                ARN arn1 = new ARN();
                //Vamos inserir nodos na ARN:  2, 5, 8, 1, 15, 21, 9, 3, 11 e 16
                //que é o mesmo exemplo no pdf:
                arn1.inserir(2);
                arn1.inserir(5);
                arn1.inserir(8);
                arn1.inserir(1);
                arn1.inserir(15);
                arn1.inserir(21);
                arn1.inserir(9);
                arn1.inserir(3);
                arn1.inserir(11);
                arn1.inserir(16);
                System.out.println("Percurso em-ordem (nodos ordenados):   " + arn1.emOrdemString());
                System.out.print("ARN em nível:   ");
                arn1.emNivelComCores();
                System.out.println();
                String resp2 = arn1.listarNodosVermelhos_v01();
                System.out.println("Percurso em-ordem (só nós vermelhos, em ordem inversa):   " + resp2);
                System.out.println();
                /*
                Mostrará:
                Percurso em-ordem (nodos ordenados):   1, 2, 3, 5, 8, 9, 11, 15, 16, 21, 
                ARN em nível:   
                5 preto, 
                2 preto, 15 vermelho, 
                1 vermelho, 3 vermelho, 9 preto, 21 preto, 
                8 vermelho, 11 vermelho, 16 vermelho,         
                */

              
                //outro teste: Betty, Diana, Hélio, Ana, Olívia, Vitor
                ARN arn2 = new ARN();
                arn2.inserir("Betty");
                arn2.inserir("Diana");
                arn2.inserir("Hélio");
                arn2.inserir("Ana");
                arn2.inserir("Olívia");
                arn2.inserir("Vitor");
                System.out.println("Percurso em-ordem (nodos ordenados):   " + arn2.emOrdemString());
                System.out.print("ARN em nível:   ");
                arn2.emNivelComCores();
                
                System.out.println();
                String resp3 = arn2.listarNodosVermelhos_v01();
                System.out.println("Percurso em-ordem (só nós vermelhos, em ordem inversa, v01):   " + resp3);
                
                String resp4 = arn2.listarNodosVermelhos_v02();
                System.out.println("Percurso em-ordem (só nós vermelhos, em ordem inversa, v02):   " + resp4);
                System.out.println();               
    }

}
