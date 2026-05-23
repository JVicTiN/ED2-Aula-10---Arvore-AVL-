public class AVL {

    No raiz;

    // ALTURA
    int altura(No no) {

        if (no == null)
            return 0;

        return no.altura;
    }

    // MAIOR VALOR
    int maximo(int a, int b) {

        if (a > b)
            return a;

        return b;
    }

    // FATOR DE BALANCEAMENTO
    int fatorBalanceamento(No no) {

        if (no == null)
            return 0;

        return altura(no.esquerda) - altura(no.direita);
    }

    // ROTAÇÃO DIREITA
    No rotacaoDireita(No y) {

        System.out.println("Rotação à Direita");

        No x = y.esquerda;

        No T2 = x.direita;

        x.direita = y;

        y.esquerda = T2;

        y.altura = maximo(altura(y.esquerda), altura(y.direita)) + 1;

        x.altura = maximo(altura(x.esquerda), altura(x.direita)) + 1;

        return x;
    }

    // ROTAÇÃO ESQUERDA
    No rotacaoEsquerda(No x) {

        System.out.println("Rotação à Esquerda");

        No y = x.direita;

        No T2 = y.esquerda;

        y.esquerda = x;

        x.direita = T2;

        x.altura = maximo(altura(x.esquerda), altura(x.direita)) + 1;

        y.altura = maximo(altura(y.esquerda), altura(y.direita)) + 1;

        return y;
    }

    // INSERÇÃO
    No inserir(No no, int valor) {

        // INSERÇÃO NORMAL BST
        if (no == null)
            return new No(valor);

        if (valor < no.valor)
            no.esquerda = inserir(no.esquerda, valor);

        else if (valor > no.valor)
            no.direita = inserir(no.direita, valor);

        else
            return no;

        // ATUALIZA ALTURA
        no.altura = 1 + maximo(altura(no.esquerda), altura(no.direita));

        // CALCULA BALANCEAMENTO
        int fb = fatorBalanceamento(no);

        // CASO LL
        if (fb > 1 && valor < no.esquerda.valor) {

            System.out.println("Caso LL");

            return rotacaoDireita(no);
        }

        // CASO RR
        if (fb < -1 && valor > no.direita.valor) {

            System.out.println("Caso RR");

            return rotacaoEsquerda(no);
        }

        // CASO LR
        if (fb > 1 && valor > no.esquerda.valor) {

            System.out.println("Caso LR");

            no.esquerda = rotacaoEsquerda(no.esquerda);

            return rotacaoDireita(no);
        }

        // CASO RL
        if (fb < -1 && valor < no.direita.valor) {

            System.out.println("Caso RL");

            no.direita = rotacaoDireita(no.direita);

            return rotacaoEsquerda(no);
        }

        return no;
    }
    //FIM INSERÇÃO

    // MENOR VALOR
    No menorValor(No no) {

        No atual = no;

        while (atual.esquerda != null)
            atual = atual.esquerda;

        return atual;
    }

    // REMOÇÃO
    No remover(No raiz, int valor) {

        if (raiz == null)
            return raiz;

        if (valor < raiz.valor)
            raiz.esquerda = remover(raiz.esquerda, valor);

        else if (valor > raiz.valor)
            raiz.direita = remover(raiz.direita, valor);

        else {

            // UM FILHO OU NENHUM
            if ((raiz.esquerda == null) || (raiz.direita == null)) {

                No temp;

                if (raiz.esquerda != null)
                    temp = raiz.esquerda;
                else
                    temp = raiz.direita;

                // SEM FILHOS
                if (temp == null) {

                    temp = raiz;
                    raiz = null;
                }

                // UM FILHO
                else
                    raiz = temp;
            }

            // DOIS FILHOS
            else {

                No temp = menorValor(raiz.direita);

                raiz.valor = temp.valor;

                raiz.direita = remover(raiz.direita, temp.valor);
            }
        }

        if (raiz == null)
            return raiz;

        // ATUALIZA ALTURA
        raiz.altura = maximo(altura(raiz.esquerda), altura(raiz.direita)) + 1;

        int fb = fatorBalanceamento(raiz);

        // LL
        if (fb > 1 && fatorBalanceamento(raiz.esquerda) >= 0)
            return rotacaoDireita(raiz);

        // LR
        if (fb > 1 && fatorBalanceamento(raiz.esquerda) < 0) {

            raiz.esquerda = rotacaoEsquerda(raiz.esquerda);

            return rotacaoDireita(raiz);
        }

        // RR
        if (fb < -1 && fatorBalanceamento(raiz.direita) <= 0)
            return rotacaoEsquerda(raiz);

        // RL
        if (fb < -1 && fatorBalanceamento(raiz.direita) > 0) {

            raiz.direita = rotacaoDireita(raiz.direita);

            return rotacaoEsquerda(raiz);
        }

        return raiz;
    }
    //FIM REMOÇÃO

    // IMPRIMIR
    void imprimir(No no) {

        if (no != null) {

            imprimir(no.esquerda);

            System.out.println("Valor: " + no.valor + " | FB: " + fatorBalanceamento(no));

            imprimir(no.direita);
        }
    }

    // VERIFICAR AVL
    boolean verificarAVL(No no) {

        if (no == null)
            return true;

        int fb = fatorBalanceamento(no);

        if (fb > 1 || fb < -1)
            return false;

        return verificarAVL(no.esquerda) && verificarAVL(no.direita);
    }
}