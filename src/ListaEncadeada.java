public class ListaEncadeada {
    private Node head;
    private int tamanho;

    public ListaEncadeada() {
        this.head = null;
        this.tamanho = 0;
    }

    // Insere no início da lista
    public void push(int valor) {
        Node novo = new Node(valor);
        novo.proximo = head;
        head = novo;
        tamanho++;
    }

    // Remove e retorna o primeiro nó da lista
    public Node pop() {
        if (head == null) {
            throw new IllegalStateException("A lista está vazia.");
        }
        Node removido = head;
        head = head.proximo;
        tamanho--;
        return removido;
    }

    // Insere no final da lista
    public void insert(int valor) {
        Node novo = new Node(valor);
        if (head == null) {
            head = novo;
        } else {
            Node atual = head;
            while (atual.proximo != null) {
                atual = atual.proximo;
            }
            atual.proximo = novo;
        }
        tamanho++;
    }

    // Remove o primeiro nó que contém o valor informado
    public void remove(int valor) {
        if (head == null) return;

        if (head.valor == valor) {
            head = head.proximo;
            tamanho--;
            return;
        }

        Node atual = head;
        while (atual.proximo != null && atual.proximo.valor != valor) {
            atual = atual.proximo;
        }

        if (atual.proximo != null) {
            atual.proximo = atual.proximo.proximo;
            tamanho--;
        }
    }

    // Retorna o valor na posição do índice
    public int elementAt(int index) {
        if (index < 0 || index >= tamanho) {
            throw new IndexOutOfBoundsException("Índice fora dos limites da lista.");
        }

        Node atual = head;
        for (int i = 0; i < index; i++) {
            atual = atual.proximo;
        }
        return atual.valor;
    }

    // Retorna o tamanho da lista
    public int size() {
        return tamanho;
    }

    // Imprime todos os elementos da lista
    public void printList() {
        Node atual = head;
        while (atual != null) {
            System.out.print(atual.valor + " -> ");
            atual = atual.proximo;
        }
        System.out.println("null");
    }
}

//Exercicio 4


    // O(1)
    public void push(int val) {
        Node node = new Node(val);
        node.next = head;
        head = node;
    }

    // O(1)
    public int pop() {
        if (head == null) throw new RuntimeException("Lista vazia");
        int val = head.value;
        head = head.next;
        return val;
    }

    // O(n)
    public void insert(int index, int val) {
        if (index == 0) {
            push(val);
            return;
        }
        Node current = head;
        for (int i = 0; i < index - 1 && current != null; i++)
            current = current.next;
        if (current == null) throw new IndexOutOfBoundsException();
        Node node = new Node(val);
        node.next = current.next;
        current.next = node;
    }

    // O(n)
    public void remove(int val) {
        if (head == null) return;
        if (head.value == val) {
            head = head.next;
            return;
        }
        Node current = head;
        while (current.next != null && current.next.value != val)
            current = current.next;
        if (current.next != null)
            current.next = current.next.next;
    }

    // O(n)
    public int elementAt(int index) {
        Node current = head;
        for (int i = 0; i < index && current != null; i++)
            current = current.next;
        if (current == null) throw new IndexOutOfBoundsException();
        return current.value;
    }

    //Cada nó contém um valor e uma referência para o próximo nó. 
    //A lista pode ser simplesmente encadeada ou duplamente encadeada.


