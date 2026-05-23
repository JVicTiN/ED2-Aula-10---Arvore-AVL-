import java.util.ArrayList;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        AVL avl = new AVL();
        Random random = new Random();
        ArrayList<Integer> numeros = new ArrayList<>();
        
        System.out.println("INSERINDO 100 NUMEROS\n");
        
        // INSERIR 100 NÚMEROS
        for (int i = 0; i < 100; i++) {

            int numero = random.nextInt(1001) - 500;

            numeros.add(numero);

            System.out.println("Inserindo: " + numero);

            avl.raiz = avl.inserir(avl.raiz, numero);
        }

        System.out.println("\nARVORE APOS INSERCOES\n");

        avl.imprimir(avl.raiz);

        System.out.println("\nA árvore é AVL? " + avl.verificarAVL(avl.raiz));

        System.out.println("\nREMOVENDO 20 NUMEROS\n");

        // REMOVER 20 NÚMEROS
        for (int i = 0; i < 20; i++) {

            int valor = numeros.get(i);

            System.out.println("Removendo: " + valor);

            avl.raiz = avl.remover(avl.raiz, valor);
        }

        System.out.println("\nARVORE APOS REMOCOES\n");

        avl.imprimir(avl.raiz);

        System.out.println("\nA árvore continua AVL? " + avl.verificarAVL(avl.raiz));
    }
}