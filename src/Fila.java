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

    // ---------- Inserir ----------
    public void inserirInicio(T dado) {
        Celula nova = new Celula(dado);
        nova.proximo = inicio;
        inicio = nova;
        if (fim == null) {
            fim = nova;
        }
        tamanho++;
    }

    public void inserirFim(T dado) {
        enfileira(dado);
    }

    // Insere o dado na posição pos (começando em 0)
    public void inserir(T dado, int pos) {
        if (pos < 0 || pos > tamanho) {
            throw new IndexOutOfBoundsException("Posição inválida: " + pos);
        }
        if (pos == 0) {
            inserirInicio(dado);
            return;
        }
        if (pos == tamanho) {
            inserirFim(dado);
            return;
        }
        Celula anterior = inicio;
        for (int i = 0; i < pos - 1; i++) {
            anterior = anterior.proximo;
        }
        Celula nova = new Celula(dado);
        nova.proximo = anterior.proximo;
        anterior.proximo = nova;
        tamanho++;
    }

    // ---------- Remover ----------
    public T removerInicio() {
        return desenfileira();
    }

    public T removerFim() {
        if (filaVazia()) {
            throw new IllegalStateException("Fila vazia");
        }
        T dado = fim.dado;
        if (inicio == fim) {
            inicio = null;
            fim = null;
        } else {
            Celula penultima = inicio;
            while (penultima.proximo != fim) {
                penultima = penultima.proximo;
            }
            penultima.proximo = null;
            fim = penultima;
        }
        tamanho--;
        return dado;
    }

    // Remove e retorna o dado da posição pos (começando em 0)
    public T remover(int pos) {
        if (filaVazia()) {
            throw new IllegalStateException("Fila vazia");
        }
        if (pos < 0 || pos >= tamanho) {
            throw new IndexOutOfBoundsException("Posição inválida: " + pos);
        }
        if (pos == 0) {
            return removerInicio();
        }
        Celula anterior = inicio;
        for (int i = 0; i < pos - 1; i++) {
            anterior = anterior.proximo;
        }
        Celula removida = anterior.proximo;
        anterior.proximo = removida.proximo;
        if (removida == fim) {
            fim = anterior;
        }
        tamanho--;
        return removida.dado;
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

        // ----- inserir / remover por início, fim e posição -----
        f.inserirInicio(0);
        f.inserirFim(10);
        f.inserir(5, 2);
        System.out.println(f);                // [0, 3, 5, 2, 9, 10]
        System.out.println(f.removerInicio()); // 0
        System.out.println(f.removerFim());    // 10
        System.out.println(f.remover(1));      // 5
        System.out.println(f);                // [3, 2, 9]
        System.out.println(f.getTamanho());   // 3
    }
}
