public class ListaDupla<T> {

    private class Celula {
        private Celula anterior;
        private Celula proximo;
        private T dado;

        Celula(T dado) {
            this.dado = dado;
            this.anterior = null;
            this.proximo = null;
        }

        @Override
        public String toString() {
            return String.valueOf(dado);
        }
    }

    private Celula inicio;
    private Celula fim;

    public ListaDupla() {
        this.inicio = null;
        this.fim = null;
    }

    public boolean listaVazia() {
        return inicio == null;
    }

    public void inserirInicio(T dado) {
        Celula nova = new Celula(dado);
        if (listaVazia()) {
            fim = nova;
        } else {
            nova.proximo = inicio;
            inicio.anterior = nova;
        }
        inicio = nova;
    }

    public void inserirFim(T dado) {
        Celula nova = new Celula(dado);
        if (listaVazia()) {
            inicio = nova;
        } else {
            nova.anterior = fim;
            fim.proximo = nova;
        }
        fim = nova;
    }

    // Insere o dado na posição pos (começando em 0)
    public void inserir(T dado, int pos) {
        if (pos < 0) {
            throw new IndexOutOfBoundsException("Posição inválida: " + pos);
        }
        if (pos == 0) {
            inserirInicio(dado);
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
        if (anterior == fim) {
            inserirFim(dado);
            return;
        }
        Celula nova = new Celula(dado);
        nova.anterior = anterior;
        nova.proximo = anterior.proximo;
        anterior.proximo.anterior = nova;
        anterior.proximo = nova;
    }

    public T removerInicio() {
        if (listaVazia()) {
            throw new IllegalStateException("Lista vazia");
        }
        T dado = inicio.dado;
        inicio = inicio.proximo;
        if (inicio == null) {
            fim = null;
        } else {
            inicio.anterior = null;
        }
        return dado;
    }

    public T removerFim() {
        if (listaVazia()) {
            throw new IllegalStateException("Lista vazia");
        }
        T dado = fim.dado;
        fim = fim.anterior;
        if (fim == null) {
            inicio = null;
        } else {
            fim.proximo = null;
        }
        return dado;
    }

    // Remove e retorna o dado da posição pos (começando em 0)
    public T remover(int pos) {
        if (pos < 0) {
            throw new IndexOutOfBoundsException("Posição inválida: " + pos);
        }
        if (listaVazia()) {
            throw new IllegalStateException("Lista vazia");
        }
        if (pos == 0) {
            return removerInicio();
        }
        Celula atual = inicio;
        for (int i = 0; i < pos && atual != null; i++) {
            atual = atual.proximo;
        }
        if (atual == null) {
            throw new IndexOutOfBoundsException("Posição inválida: " + pos);
        }
        if (atual == fim) {
            return removerFim();
        }
        atual.anterior.proximo = atual.proximo;
        atual.proximo.anterior = atual.anterior;
        return atual.dado;
    }

    // Mescla intercalando: A1, B1, A2, B2, ...
    // Se uma lista for maior, as células que sobram ficam no final.
    // As células de "outra" passam a fazer parte desta lista; "outra" fica vazia.
    public void mesclar(ListaDupla<T> outra) {
        if (outra == null || outra == this || outra.listaVazia()) {
            return;
        }
        if (listaVazia()) {
            inicio = outra.inicio;
            fim = outra.fim;
        } else {
            Celula pa = inicio;
            Celula pb = outra.inicio;
            while (pa != null && pb != null) {
                Celula proxA = pa.proximo;
                Celula proxB = pb.proximo;

                pa.proximo = pb;
                pb.anterior = pa;

                if (proxA != null) {
                    pb.proximo = proxA;
                    proxA.anterior = pb;
                } else {
                    // acabou A: o resto de B continua encadeado após pb
                    pb.proximo = proxB;
                    if (proxB != null) {
                        proxB.anterior = pb;
                    }
                }
                pa = proxA;
                pb = proxB;
            }
            // se A acabou primeiro (ou empatou), o fim é o fim de "outra"
            if (pa == null) {
                fim = outra.fim;
            }
        }
        outra.inicio = null;
        outra.fim = null;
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

    // Percorre do fim para o início (útil para conferir os ponteiros "anterior")
    public String toStringInverso() {
        StringBuilder sb = new StringBuilder("[");
        Celula atual = fim;
        while (atual != null) {
            sb.append(atual);
            if (atual.anterior != null) sb.append(", ");
            atual = atual.anterior;
        }
        return sb.append("]").toString();
    }

    public static void main(String[] args) {
        ListaDupla<Integer> l = new ListaDupla<>();
        l.inserirFim(2);
        l.inserirFim(3);
        l.inserirInicio(1);
        System.out.println(l);                  // [1, 2, 3]
        l.inserir(9, 2);
        System.out.println(l);                  // [1, 2, 9, 3]
        System.out.println(l.toStringInverso()); // [3, 9, 2, 1]
        System.out.println(l.remover(1));       // 2
        System.out.println(l);                  // [1, 9, 3]
        System.out.println(l.removerFim());     // 3
        System.out.println(l.removerInicio());  // 1
        System.out.println(l);                  // [9]
        System.out.println(l.listaVazia());     // false

        ListaDupla<Integer> a = new ListaDupla<>();
        a.inserirFim(1);
        a.inserirFim(3);
        a.inserirFim(5);
        ListaDupla<Integer> b = new ListaDupla<>();
        b.inserirFim(2);
        b.inserirFim(4);
        b.inserirFim(6);
        b.inserirFim(8);
        a.mesclar(b);
        System.out.println(a);                  // [1, 2, 3, 4, 5, 6, 8]
        System.out.println(a.toStringInverso()); // [8, 6, 5, 4, 3, 2, 1]
        System.out.println(b.listaVazia());     // true
    }
}