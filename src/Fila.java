import java.util.ArrayList;


public class Fila {
    private ArrayList<Integer> itens;

    public Fila() {
        this.itens = new ArrayList<>();
    }

    // Adiciona um elemento ao final da fila
    public void enqueue(int valor) {
        itens.add(valor);
    }

    // Remove o elemento do início da fila
    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("A fila está vazia. Não é possível remover elementos.");
        }
        return itens.remove(0);
    }

    // Retorna o elemento do início da fila (sem remover)
    public int front() {
        if (isEmpty()) {
            throw new IllegalStateException("A fila está vazia. Não há elemento no início.");
        }
        return itens.get(0);
    }

    // Retorna o elemento do final da fila (sem remover)
    public int rear() {
        if (isEmpty()) {
            throw new IllegalStateException("A fila está vazia. Não há elemento no final.");
        }
        return itens.get(itens.size() - 1);
    }

    // Retorna o tamanho da fila
    public int size() {
        return itens.size();
    }

    // Verifica se a fila está vazia
    public boolean isEmpty() {
        return itens.isEmpty();
    }
}

//Exercicio 4

 // O(1)
    public void enqueue(int val) {
        Node node = new Node(val);
        if (rear != null) {
            rear.next = node;
        }
        rear = node;
        if (front == null) {
            front = rear;
        }
    }

    // O(1)
    public int dequeue() {
        if (front == null) throw new NoSuchElementException();
        int val = front.value;
        front = front.next;
        if (front == null) rear = null;
        return val;
    }

    // O(1)
    public int front() {
        if (front == null) throw new NoSuchElementException();
        return front.value;
    }

    // O(1)
    public int rear() {
        if (rear == null) throw new NoSuchElementException();
        return rear.value;
    }


//A Fila é uma estrutura FIFO, sendo assim o primeiro elemento a ser inserido será o primeiro a ser removido. 