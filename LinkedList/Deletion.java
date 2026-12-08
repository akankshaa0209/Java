package LinkedList;

public class Deletion {
    private Node head;
    private Node tail;

    private int size;

    public Deletion(int i){
        this.size=0;
    }

    private class Node{
        int val;
        Node next;

        public Node(int val){
            this.val=val;
        }

        public Node(int val, Node next){
            this.val=val;
            this.next=next;
        }
    }

    public void insert(int val) {
        Node node = new Node(val);

        if (head == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }

        size++;
    }

    public int deleteFirst() {
        if (head == null) {
            throw new RuntimeException("List is empty");
        }
        int val = head.val;
        head = head.next;
        if (head == null) {
            tail = null;
            //if no tail: throw new RuntimeException("List is empty");
        }
        size--;
        return val;
    }

    /// / 6 =========== O(N)
    public int deleteLast() {
        if (size <= 1) {
            return deleteFirst();
        }

        Node secondLast = get(size - 2);
        int val = tail.val;
        tail = secondLast;
        tail.next = null;
        size--;
        return val;
    }

    public int deleteLastNoTail() {

        if (head == null) {
            throw new RuntimeException("List is empty");
        }

        // Only one node
        if (head.next == null) {
            int val = head.val;
            head = null;
            return val;
        }

        Node curr = head;

        // Stop at second-last node
        while (curr.next.next != null) {
            curr = curr.next;
        }

        int val = curr.next.val;
        curr.next = null;

        return val;
    }

    /// / 7 ================== O(n)
    public int delete(int index) {
        if (index == 0) {
            return deleteFirst();
        }
        if (index == size - 1) {
            return deleteLast();
        }

        Node prev = get(index - 1);
        int val = prev.next.val;

        prev.next  = prev.next.next;
        size--;
        return val;
    }

    public int deleteFromEnd(int n){
        int index = size - n;   // convert from end → from start

        if (index == 0) {
            return deleteFirst();
        }

        if (index == size - 1) {
            return deleteLast();
        }

        Node prev = get(index - 1);
        int val = prev.next.val;

        prev.next = prev.next.next;
        size--;

        return val;
    }


    public Node get(int index) {
        Node node = head;
        for (int i = 0; i < index; i++) {
            node = node.next;
        }
        return node;
    }

    public static void main(String[] args){
//        LinkedList<Integer> list = new LinkedList<>();
//        list.add(23);
//        list.add(22);
//        list.add(21);
//        System.out.println(list);



            Deletion list = new Deletion(0);

            list.insert(1);
            list.insert(2);
            list.insert(3);

            System.out.println(list.deleteLast());




    }
}
