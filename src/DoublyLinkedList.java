class DoublyLinkedList {
    Node head;
    Node tail;

    // ================= 1. Insert at Front/Beginning =================
    public void insertAtFront(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    // ================= 5. Insert at the End =================
    public void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.prev = tail;
            tail.next = newNode;
            tail = newNode;
        }
    }

    // Helper: mencari node berdasarkan nilai (key)
    private Node findNode(int key) {
        Node current = head;
        while (current != null) {
            if (current.data == key) return current;
            current = current.next;
        }
        return null;
    }

    // ================= 2. Insert After a given node =================
    public void insertAfter(int key, int data) {
        Node prevNode = findNode(key);
        if (prevNode == null) {
            System.out.println("Node dengan nilai " + key + " tidak ditemukan.");
            return;
        }
        Node newNode = new Node(data);
        newNode.next = prevNode.next;
        newNode.prev = prevNode;

        if (prevNode.next != null) {
            prevNode.next.prev = newNode;
        } else {
            tail = newNode; // key adalah node terakhir
        }
        prevNode.next = newNode;
    }

    // ================= 3. Insert Before a given node =================
    public void insertBefore(int key, int data) {
        Node nextNode = findNode(key);
        if (nextNode == null) {
            System.out.println("Node dengan nilai " + key + " tidak ditemukan.");
            return;
        }
        Node newNode = new Node(data);
        newNode.prev = nextNode.prev;
        newNode.next = nextNode;

        if (nextNode.prev != null) {
            nextNode.prev.next = newNode;
        } else {
            head = newNode; // key adalah node pertama
        }
        nextNode.prev = newNode;
    }

    // ================= 4. Insert at Specific Position =================
    // Posisi dihitung mulai dari 1 (posisi 1 = head)
    public void insertAtPosition(int position, int data) {
        if (position <= 1 || head == null) {
            insertAtFront(data);
            return;
        }

        Node current = head;
        int count = 1;
        while (current != null && count < position - 1) {
            current = current.next;
            count++;
        }

        if (current == null) {
            insertAtEnd(data);
            return;
        }

        Node newNode = new Node(data);
        newNode.next = current.next;
        newNode.prev = current;

        if (current.next != null) {
            current.next.prev = newNode;
        } else {
            tail = newNode;
        }
        current.next = newNode;
    }

    // Menampilkan list dari depan ke belakang (menggunakan pointer next)
    public void displayForward() {
        Node current = head;
        StringBuilder sb = new StringBuilder("Forward : ");
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) sb.append(" <-> ");
            current = current.next;
        }
        System.out.println(sb);
    }

    // Menampilkan list dari belakang ke depan (menggunakan pointer prev)
    public void displayBackward() {
        Node current = tail;
        StringBuilder sb = new StringBuilder("Backward: ");
        while (current != null) {
            sb.append(current.data);
            if (current.prev != null) sb.append(" <-> ");
            current = current.prev;
        }
        System.out.println(sb);
    }
}