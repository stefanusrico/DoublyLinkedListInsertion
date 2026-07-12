public class Main {
    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();

        System.out.println("=== 1. Insert at End: 10, 20, 30 ===");
        dll.insertAtEnd(10);
        dll.insertAtEnd(20);
        dll.insertAtEnd(30);
        dll.displayForward();
        dll.displayBackward();

        System.out.println("\n=== 2. Insert at Front: 5 ===");
        dll.insertAtFront(5);
        dll.displayForward();
        dll.displayBackward();

        System.out.println("\n=== 3. Insert After node 20: sisipkan 25 ===");
        dll.insertAfter(20, 25);
        dll.displayForward();
        dll.displayBackward();

        System.out.println("\n=== 4. Insert Before node 10: sisipkan 7 ===");
        dll.insertBefore(10, 7);
        dll.displayForward();
        dll.displayBackward();

        System.out.println("\n=== 5. Insert at Position 3: sisipkan 15 ===");
        dll.insertAtPosition(3, 15);
        dll.displayForward();
        dll.displayBackward();

        System.out.println("\n=== Uji kasus tambahan (node key tidak ditemukan) ===");
        System.out.println("Insert After node yang tidak ada (999):");
        dll.insertAfter(999, 100);

        System.out.println("Insert Before node yang tidak ada (999):");
        dll.insertBefore(999, 100);
    }
}