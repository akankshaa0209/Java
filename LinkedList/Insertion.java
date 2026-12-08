package LinkedList;

public class Insertion {
    private Node head;
    private Node tail;

    private int size;

    public Insertion(){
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
            this.next=null;
        }
    }

    public void insertNoTail(int val, int index) {
        if (index < 0) {
            throw new IndexOutOfBoundsException();
        }
        Node node = new Node(val);
        // Insert at head
        if (index == 0) {
            node.next = head;
            head = node;
            return;
        }
        if (head == null) {
            throw new IndexOutOfBoundsException("List is empty");
        }
        Node curr = head;
        // Move to node before index
        for (int i = 0; i < index - 1 && curr != null; i++) {
            curr = curr.next;
        }
        // Index out of bounds
        if (curr == null) {
            throw new IndexOutOfBoundsException();
        }
        node.next = curr.next;
        curr.next = node;
    }

    public void insertAtFirst(int val){
        Node node = new Node(val);
        node.next=head;
        head=node;
        if(tail==null){ //empty
            tail= head;
        }
        size += 1;
    }

    public void insertAtLastNoTail(int val){ //O(N), with tail 1
        Node node= new Node(val);
        // If list is empty
        if (head == null) {
            head = node;
            return;
        }
        Node curr=head;
        while(curr.next!=null){
            curr=curr.next;
        }
        curr.next=node;
    }

    public void insertAtLast(int val) {
        //benefit of using tail is O(1), otherwise will go till head.next = null then indert there.O(n)
        if (tail == null) {
//            insertAtFirst(val);
            Node node = new Node(val);
            head = node;
            tail = node;
            size++;
            return;
        }
        Node node = new Node(val); //O(1)
        tail.next = node;
        tail = node;
        size++;
    }

    public void insert(int val, int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }

        if (index == 0) {
            insertAtFirst(val);
            return;
        }
        if (index == size) {
            insertAtLast(val);
            return;
        }

        Node temp = head;  //0th
        for (int i = 1; i < index; i++) { //go till index-1
            temp = temp.next;
        }

        Node node = new Node(val);
        node.next=temp.next;
        temp.next = node;

        size++;
    }

    // insert using recursion
    public void insertRec(int val, int index) {
        head = insertRec(val, index, head);
    }
    private Node insertRec(int val, int index, Node node) {
        if (index == 0) {
            Node temp = new Node(val, node);
            size++;
            return temp;
        }

        node.next = insertRec(val, index-1, node.next);
        return node;
    }

    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println("END");
    }

    //get length of ll
    public int sizeOfList(){
        Node temp=head;
        int len=0;
        while(temp != null){
            temp=temp.next;
            len++;
        }
        return len;
    }

    public int getLength(){
        return size;
    }

    public Node find(int value) {
        Node node = head;
        while (node != null) {
            if (node.val == value) {
                return node;
            }
            node = node.next;
        }
        return null;
    }

    /// / 9 ==============
    public Node get(int index) {
        Node node = head;
        for (int i = 0; i < index; i++) {
            node = node.next;
        }
        return node;
    }

    public static void main(String[] args){
        Insertion node = new Insertion();

        node.insertNoTail(21,0);
        node.insertNoTail(22,1);
        node.display();

        node.insertAtFirst(20);
        node.display();

        node.insertAtLastNoTail(19);
        node.display();

        int ans= node.sizeOfList();
        System.out.println(ans);

        int ans2=node.size;
        System.out.println(ans2);

        node.insertAtLast(18);
        node.display();

    }
}
