public class Fila<T> {

    // Célula interna: mesma estrutura da Pilha (dado + proximo)
    private class Celula {
        private Celula proximo;
        private T dado;

        Celula(T dado) {
            this.dado = dado;
            this.proximo = null;
        }

        @Override
        public String toString() {
            return String.valueOf(dado);
        }
    }

    private Celula inicio;
    private Celula fim;
    private int tamanho;

    public Fila() {
        this.inicio = null;
        this.fim = null;
        this.tamanho = 0;
    }

    public void enfileira(T dado) {
        Celula nova = new Celula(dado);
        if (filaVazia()) {
            inicio = nova;
        } else {
            fim.proximo = nova;
        }
        fim = nova;
        tamanho++;
    }

    public T desenfileira() {
        if (filaVazia()) {
            throw new IllegalStateException("Fila vazia");
        }
        T dado = inicio.dado;
        inicio = inicio.proximo;
        if (inicio == null) {
            fim = null;
        }
        tamanho--;
        return dado;
    }

    public T primeiro() {
        if (filaVazia()) {
            throw new IllegalStateException("Fila vazia");
        }
        return inicio.dado;
    }

    public boolean filaVazia() {
        return inicio == null;
    }

    public int getTamanho() {
        return tamanho;
    }

    // Inverte a ordem dos elementos da fila
    public void inverteFila() {
        Celula anterior = null;
        Celula atual = inicio;
        fim = inicio; // o antigo início vira o novo fim
        while (atual != null) {
            Celula prox = atual.proximo;
            atual.proximo = anterior;
            anterior = atual;
            atual = prox;
        }
        inicio = anterior;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Celula atual = inicio;
        while (atual != null) {
            sb.append(atual);
            if (atual.proximo != null) sb.append(", ");
            atual = atual.proximo;
        }
        return sb.append("]").toString();
    }

    public static void main(String[] args) {
        Fila<Integer> f = new Fila<>();
        f.enfileira(1);
        f.enfileira(2);
        f.enfileira(3);
        System.out.println(f);                // [1, 2, 3]
        System.out.println(f.desenfileira()); // 1
        System.out.println(f.primeiro());     // 2
        System.out.println(f);                // [2, 3]
        System.out.println(f.getTamanho());   // 2
        f.inverteFila();
        System.out.println(f);                // [3, 2]
        f.enfileira(9);
        System.out.println(f);                // [3, 2, 9]
    }
}