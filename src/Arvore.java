public class Arvore<T extends Comparable<T>> {

    // Célula da árvore: dado + filho esquerdo + filho direito
    private class Celula {
        private Celula esquerda;
        private Celula direita;
        private T dado;

        Celula(T dado) {
            this.dado = dado;
            this.esquerda = null;
            this.direita = null;
        }

        @Override
        public String toString() {
            return String.valueOf(dado);
        }
    }

    private Celula raiz;

    public Arvore() {
        this.raiz = null;
    }

    public boolean arvoreVazia() {
        return raiz == null;
    }

    // ---------- Inserção ----------
    public void inserir(T dado) {
        raiz = inserir(raiz, dado);
    }

    private Celula inserir(Celula atual, T dado) {
        if (atual == null) {
            return new Celula(dado);
        }
        int cmp = dado.compareTo(atual.dado);
        if (cmp < 0) {
            atual.esquerda = inserir(atual.esquerda, dado);
        } else if (cmp > 0) {
            atual.direita = inserir(atual.direita, dado);
        }
        // cmp == 0: valor repetido, ignora
        return atual;
    }

    // ---------- Busca ----------
    public boolean contem(T dado) {
        Celula atual = raiz;
        while (atual != null) {
            int cmp = dado.compareTo(atual.dado);
            if (cmp == 0) return true;
            atual = (cmp < 0) ? atual.esquerda : atual.direita;
        }
        return false;
    }

    public T minimo() {
        if (arvoreVazia()) throw new IllegalStateException("Árvore vazia");
        Celula atual = raiz;
        while (atual.esquerda != null) atual = atual.esquerda;
        return atual.dado;
    }

    public T maximo() {
        if (arvoreVazia()) throw new IllegalStateException("Árvore vazia");
        Celula atual = raiz;
        while (atual.direita != null) atual = atual.direita;
        return atual.dado;
    }

    // ---------- Altura ----------
    // Árvore vazia = -1; só a raiz = 0
    public int altura() {
        return altura(raiz);
    }

    private int altura(Celula atual) {
        if (atual == null) return -1;
        return 1 + Math.max(altura(atual.esquerda), altura(atual.direita));
    }

    // ========== Operações por posição (percurso em ordem) ==========
    // A "posição" é o índice do elemento no percurso em ordem (começando em 0).
    // Início = nó mais à esquerda; fim = nó mais à direita.
    // ATENÇÃO: inserir por posição NÃO respeita a ordenação da busca binária;
    // depois de usá-las, contem(), minimo() e maximo() podem não ser confiáveis.

    // Troca o filho "no" do pai por "novo" (pai == null significa que "no" é a raiz)
    private void substitui(Celula pai, Celula no, Celula novo) {
        if (pai == null) {
            raiz = novo;
        } else if (pai.esquerda == no) {
            pai.esquerda = novo;
        } else {
            pai.direita = novo;
        }
    }

    // Localiza o nó da posição pos (e seu pai) em res[0] e res[1]
    private void localiza(Celula atual, Celula pai, int[] cont, int pos, Celula[] res) {
        if (atual == null || res[0] != null) return;
        localiza(atual.esquerda, atual, cont, pos, res);
        if (res[0] == null) {
            if (cont[0] == pos) {
                res[0] = atual;
                res[1] = pai;
            }
            cont[0]++;
        }
        localiza(atual.direita, atual, cont, pos, res);
    }

    // ---------- Inserir ----------
    public void inserirInicio(T dado) {
        Celula nova = new Celula(dado);
        if (arvoreVazia()) {
            raiz = nova;
            return;
        }
        Celula atual = raiz;
        while (atual.esquerda != null) atual = atual.esquerda;
        atual.esquerda = nova;
    }

    public void inserirFim(T dado) {
        Celula nova = new Celula(dado);
        if (arvoreVazia()) {
            raiz = nova;
            return;
        }
        Celula atual = raiz;
        while (atual.direita != null) atual = atual.direita;
        atual.direita = nova;
    }

    // Insere o dado de modo que ele fique na posição pos do percurso em ordem
    public void inserir(T dado, int pos) {
        if (pos < 0) {
            throw new IndexOutOfBoundsException("Posição inválida: " + pos);
        }
        if (pos == 0) {
            inserirInicio(dado);
            return;
        }
        // o novo nó vai logo depois do nó da posição pos - 1
        Celula[] res = new Celula[2];
        localiza(raiz, null, new int[] {0}, pos - 1, res);
        Celula anterior = res[0];
        if (anterior == null) {
            throw new IndexOutOfBoundsException("Posição inválida: " + pos);
        }
        Celula nova = new Celula(dado);
        if (anterior.direita == null) {
            anterior.direita = nova;
        } else {
            Celula sucessor = anterior.direita;
            while (sucessor.esquerda != null) sucessor = sucessor.esquerda;
            sucessor.esquerda = nova;
        }
    }

    // ---------- Remover ----------
    public T removerInicio() {
        if (arvoreVazia()) {
            throw new IllegalStateException("Árvore vazia");
        }
        Celula pai = null;
        Celula no = raiz;
        while (no.esquerda != null) {
            pai = no;
            no = no.esquerda;
        }
        substitui(pai, no, no.direita);
        return no.dado;
    }

    public T removerFim() {
        if (arvoreVazia()) {
            throw new IllegalStateException("Árvore vazia");
        }
        Celula pai = null;
        Celula no = raiz;
        while (no.direita != null) {
            pai = no;
            no = no.direita;
        }
        substitui(pai, no, no.esquerda);
        return no.dado;
    }

    // Remove e retorna o dado da posição pos do percurso em ordem
    public T remover(int pos) {
        if (pos < 0) {
            throw new IndexOutOfBoundsException("Posição inválida: " + pos);
        }
        if (arvoreVazia()) {
            throw new IllegalStateException("Árvore vazia");
        }
        Celula[] res = new Celula[2];
        localiza(raiz, null, new int[] {0}, pos, res);
        Celula no = res[0];
        Celula pai = res[1];
        if (no == null) {
            throw new IndexOutOfBoundsException("Posição inválida: " + pos);
        }
        T dado = no.dado;
        if (no.esquerda != null && no.direita != null) {
            // dois filhos: copia o dado do sucessor e remove o sucessor
            Celula paiSucessor = no;
            Celula sucessor = no.direita;
            while (sucessor.esquerda != null) {
                paiSucessor = sucessor;
                sucessor = sucessor.esquerda;
            }
            no.dado = sucessor.dado;
            substitui(paiSucessor, sucessor, sucessor.direita);
        } else {
            Celula filho = (no.esquerda != null) ? no.esquerda : no.direita;
            substitui(pai, no, filho);
        }
        return dado;
    }

    // ---------- Percursos ----------
    public String emOrdem() {
        StringBuilder sb = new StringBuilder("[");
        emOrdem(raiz, sb);
        return fecha(sb);
    }

    private void emOrdem(Celula atual, StringBuilder sb) {
        if (atual == null) return;
        emOrdem(atual.esquerda, sb);
        adiciona(sb, atual);
        emOrdem(atual.direita, sb);
    }

    public String preOrdem() {
        StringBuilder sb = new StringBuilder("[");
        preOrdem(raiz, sb);
        return fecha(sb);
    }

    private void preOrdem(Celula atual, StringBuilder sb) {
        if (atual == null) return;
        adiciona(sb, atual);
        preOrdem(atual.esquerda, sb);
        preOrdem(atual.direita, sb);
    }

    public String posOrdem() {
        StringBuilder sb = new StringBuilder("[");
        posOrdem(raiz, sb);
        return fecha(sb);
    }

    private void posOrdem(Celula atual, StringBuilder sb) {
        if (atual == null) return;
        posOrdem(atual.esquerda, sb);
        posOrdem(atual.direita, sb);
        adiciona(sb, atual);
    }

    private void adiciona(StringBuilder sb, Celula c) {
        if (sb.length() > 1) sb.append(", ");
        sb.append(c);
    }

    private String fecha(StringBuilder sb) {
        return sb.append("]").toString();
    }

    @Override
    public String toString() {
        return emOrdem();
    }

    public static void main(String[] args) {
        Arvore<Integer> a = new Arvore<>();
        int[] valores = {50, 30, 70, 20, 40, 60, 80};
        for (int v : valores) {
            a.inserir(v);
        }
        //          50
        //        /    \
        //      30      70
        //     /  \    /  \
        //    20  40  60  80

        System.out.println(a.emOrdem());   // [20, 30, 40, 50, 60, 70, 80]
        System.out.println(a.preOrdem());  // [50, 30, 20, 40, 70, 60, 80]
        System.out.println(a.posOrdem());  // [20, 40, 30, 60, 80, 70, 50]
        System.out.println(a.contem(40));  // true
        System.out.println(a.contem(45));  // false
        System.out.println(a.minimo());    // 20
        System.out.println(a.maximo());    // 80
        System.out.println(a.altura());    // 2

        // ----- operações por posição -----
        a.inserirInicio(10);
        a.inserirFim(90);
        System.out.println(a.emOrdem());   // [10, 20, 30, 40, 50, 60, 70, 80, 90]
        a.inserir(55, 5);
        System.out.println(a.emOrdem());   // [10, 20, 30, 40, 50, 55, 60, 70, 80, 90]
        System.out.println(a.removerInicio()); // 10
        System.out.println(a.removerFim());    // 90
        System.out.println(a.remover(4));      // 55
        System.out.println(a.emOrdem());   // [20, 30, 40, 50, 60, 70, 80]
        System.out.println(a.remover(3));      // 50 (a raiz, com dois filhos)
        System.out.println(a.emOrdem());   // [20, 30, 40, 60, 70, 80]
    }
}
