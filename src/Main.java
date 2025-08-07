public class Main {
    public static void main(String[] args) {
        Pilha pilha = new Pilha();

        pilha.push(10);
        pilha.push(20);
        pilha.push(30);

        System.out.println("Topo: " + pilha.top());   // Saída: 30
        System.out.println("Tamanho: " + pilha.size()); // Saída: 3

        pilha.pop();
        System.out.println("Topo após pop: " + pilha.top()); // Saída: 20

        while (!pilha.isEmpty()) {
            pilha.pop();
        }

        System.out.println("Está vazia? " + pilha.isEmpty()); // Saída: true
    }
}
