public class Lista<T> {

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

    public Lista() {
        this.inicio = null;
        this.fim = null;
    }

    public boolean listaVazia() {
        return inicio == null;
    }

    public void insereInicio(T dado) {
        Celula nova = new Celula(dado);
        nova.proximo = inicio;
        inicio = nova;
        if (fim == null) {
            fim = nova;
        }
    }

    public void insereFim(T dado) {
        Celula nova = new Celula(dado);
        if (listaVazia()) {
            inicio = nova;
        } else {
            fim.proximo = nova;
        }
        fim = nova;
    }

    // Insere o dado na posição pos (começando em 0)
    public void insere(T dado, int pos) {
        if (pos < 0) {
            throw new IndexOutOfBoundsException("Posição inválida: " + pos);
        }
        if (pos == 0) {
            insereInicio(dado);
            return;
        }
        // chega até a célula anterior à posição desejada
        Celula anterior = inicio;
        for (int i = 0; i < pos - 1 && anterior != null; i++) {
            anterior = anterior.proximo;
        }
        if (anterior == null) {
            throw new IndexOutOfBoundsException("Posição inválida: " + pos);
        }
        Celula nova = new Celula(dado);
        nova.proximo = anterior.proximo;
        anterior.proximo = nova;
        if (anterior == fim) {
            fim = nova;
        }
    }

    public T removeInicio() {
        if (listaVazia()) {
            throw new IllegalStateException("Lista vazia");
        }
        T dado = inicio.dado;
        inicio = inicio.proximo;
        if (inicio == null) {
            fim = null;
        }
        return dado;
    }

    public T removeFim() {
        if (listaVazia()) {
            throw new IllegalStateException("Lista vazia");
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
        return dado;
    }

    // Remove e retorna o dado da posição pos (começando em 0)
    public T remove(int pos) {
        if (pos < 0) {
            throw new IndexOutOfBoundsException("Posição inválida: " + pos);
        }
        if (listaVazia()) {
            throw new IllegalStateException("Lista vazia");
        }
        if (pos == 0) {
            return removeInicio();
        }
        Celula anterior = inicio;
        for (int i = 0; i < pos - 1 && anterior != null; i++) {
            anterior = anterior.proximo;
        }
        if (anterior == null || anterior.proximo == null) {
            throw new IndexOutOfBoundsException("Posição inválida: " + pos);
        }
        Celula removida = anterior.proximo;
        anterior.proximo = removida.proximo;
        if (removida == fim) {
            fim = anterior;
        }
        return removida.dado;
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
        Lista<Integer> l = new Lista<>();
        l.insereFim(2);
        l.insereFim(3);
        l.insereInicio(1);
        System.out.println(l);                // [1, 2, 3]
        l.insere(9, 2);
        System.out.println(l);                // [1, 2, 9, 3]
        System.out.println(l.remove(1));      // 2
        System.out.println(l);                // [1, 9, 3]
        System.out.println(l.removeFim());    // 3
        System.out.println(l.removeInicio()); // 1
        System.out.println(l);                // [9]
        System.out.println(l.listaVazia());   // false
    }
}