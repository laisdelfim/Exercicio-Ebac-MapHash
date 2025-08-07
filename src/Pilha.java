import java.util.ArrayList;

public class Pilha {
    private ArrayList<Integer> itens;

    public Pilha() {
        this.itens = new ArrayList<>();
    }

    public void push(int valor) {
        itens.add(valor);
    }

    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("A pilha está vazia. Não é possível remover elementos.");
        }
        return itens.remove(itens.size() - 1);
    }

    public int top() {
        if (isEmpty()) {
            throw new IllegalStateException("A pilha está vazia. Não há topo.");
        }
        return itens.get(itens.size() - 1);
    }

    public boolean isEmpty() {
        return itens.isEmpty();
    }

    public int size() {
        return itens.size();
    }
}
 

//execicio 4

  // O(1)
    public void push(int val) {
        Node node = new Node(val);
        node.next = top;
        top = node;
    }

    // O(1)
    public int pop() {
        if (top == null) throw new EmptyStackException();
        int val = top.value;
        top = top.next;
        return val;
    }

    //A Pilha é uma estrutura LIFO, sento assim o ultimo elemento inserido é o primeiro a ser removido
