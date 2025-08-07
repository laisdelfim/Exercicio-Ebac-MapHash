public class MapaHash {
    
    public static void main(String[] args) {
        HashMapInt map = new HashMapInt();

        map.put(10, 100); // hash = 0
        map.put(20, 200); // hash = 0 (colisão)
        map.put(15, 150); // hash = 5
        map.put(5, 50);   // hash = 5 (colisão)

        System.out.println("Mapa após inserções:");
        map.print();

        System.out.println("\nRemovendo chave 20...");
        map.delete(20);

        System.out.println("Mapa após remoção:");
        map.print();
    }
}

class HashMapInt {
    private static final int SIZE = 10;
    private Node[] buckets;

    private static class Node {
        int key, value;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    public HashMapInt() {
        buckets = new Node[SIZE];
    }

    private int hash(int key) {
        return key % SIZE;
    }

    public void put(int key, int value) {
        int index = hash(key);
        Node head = buckets[index];

        Node current = head;
        while (current != null) {
            if (current.key == key) {
                current.value = value; // Atualiza valor existente
                return;
            }
            current = current.next;
        }

        // Insere novo nó no início da lista
        Node newNode = new Node(key, value);
        newNode.next = head;
        buckets[index] = newNode;
    }

    public void delete(int key) {
        int index = hash(key);
        Node current = buckets[index];
        Node prev = null;

        while (current != null) {
            if (current.key == key) {
                if (prev == null) {
                    buckets[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                return;
            }
            prev = current;
            current = current.next;
        }
    }


      public int get(int key) {
        int index = hash(key);
        Node current = buckets[index];

        while (current != null) {
            if (current.key == key) {
                return current.value;
            }
            current = current.next;
        }

        return -1; // Valor padrão se não encontrar
    }
    

    public void clear() {
        buckets = new Node[SIZE];
    }

    public void print() {
        for (int i = 0; i < SIZE; i++) {
            System.out.print("Bucket " + i + ": ");
            Node current = buckets[i];
            while (current != null) {
                System.out.print("[" + current.key + " → " + current.value + "] ");
                current = current.next;
            }
            System.out.println();
        }
    }

}

// A função escolhida Kei % size é simples, rápida e efcaz para chaves inteiras,  
//ela desempenha com clareza a proposta didatica
//permite a compreenão das tabela de Hash


