package testaavl1;

public class TestaAVL1 {

    public static void main(String[] args) {
                AVL avl = new AVL();
                //Vamos usar a mesma sequência do exemplo no material:
		avl.insereAVL("26");
		avl.insereAVL("18");
		avl.insereAVL("29");
		avl.insereAVL("15");
		avl.insereAVL("20");
		avl.insereAVL("27");               
                avl.insereAVL("19");
                
                System.out.println("Visualizamos na tela a árvore AVL em nível:");
		avl.emNivel();        
                System.out.println("\n");                

                //Visualizamos na tela todos os nodos que têm fator de balanceamento negativo, 
                //mostrando os valores dos mesmos em ordem crescente:
                System.out.println("Visualizamos na tela todos os nodos que têm fator de balanceamento negativo, \nmostrando os valores dos mesmos em ordem crescente:");
		System.out.println(avl.listarNodosFbNegativos());
                
                //Visualizamos na tela todos os nodos que têm fator de balanceamento igual a 1, 
                //mostrando os valores dos mesmos em ordem crescente:
                System.out.println("Visualizamos na tela todos os nodos que têm fator de balanceamento igual a 1, \nmostrando os valores dos mesmos em ordem crescente:");
		System.out.println(avl.listarNodosFbUm());
               
                //Visualizamos na tela todos os nodos que têm fator de balanceamento igual a 0, 
                //incluindo as folhas, mostrando os valores dos mesmos em ordem crescente:
                System.out.println("Visualizamos na tela todos os nodos que têm fator de balanceamento igual a zero (0), \nmostrando os valores dos mesmos em ordem crescente:");
		System.out.println(avl.listarNodosFbZero());
               
    }
    
}
