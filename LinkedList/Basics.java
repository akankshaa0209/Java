package LinkedList;

public class Basics {

    private Node head;
    private Node tail;

    private int size;

    public Basics(){
        this.size=0;
    }

    class Node{
        private int value;
        private Node next;

        //constructor
        public Node(int value) {
            this.value= value;
        }

        //constructor
        public Node(int value, Node next){
            this.value=value;
            this.next=next;
        }
    }


    /// // 2 =======
    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.value + " -> ");
            temp = temp.next;
        }
        System.out.println("END");
    }






    /// / 5 ===============


    /// / 10============















    // https://leetcode.com/problems/remove-duplicates-from-sorted-list
    public void duplicates() {
        Node node = head;

        while (node.next != null) {
            if (node.value == node.next.value) {
                node.next = node.next.next;
                size--;
            } else {
                node = node.next;
            }
        }
        tail = node;
        tail.next = null;
    }

    // https://leetcode.com/problems/merge-two-sorted-lists/submissions/
    public static Basics merge(Basics first, Basics second) {
        Node f = first.head;
        Node s = second.head;

        Basics ans = new Basics();

        while (f != null && s != null) {
            if (f.value < s.value) {
//                ans.insertLast(f.value);
                f = f.next;
            } else {
//                ans.insertLast(s.value);
                s = s.next;
            }
        }

        while (f != null) {
//            ans.insertLast(f.value);
            f = f.next;
        }

        while (s != null) {
//            ans.insertLast(s.value);
            s = s.next;
        }

        return ans;
    }

    public void bubbleSort() {
        bubbleSort(size - 1, 0);
    }

    private void bubbleSort(int row, int col) {
        if (row == 0) {
            return;
        }

        if (col < row) {
//            Node first = get(col);
//            Node second = get(col + 1);

//            if (first.value > second.value) {
//                // swap
//                if (first == head) {
//                    head = second;
//                    first.next = second.next;
//                    second.next = first;
//                } else if (second == tail) {
//                    Node prev = get(col - 1);
//                    prev.next = second;
//                    tail = first;
//                    first.next = null;
//                    second.next = tail;
//                } else {
//                    Node prev = get(col - 1);
//                    prev.next = second;
//                    first.next = second.next;
//                    second.next = first;
                }
            }
//            bubbleSort(row, col + 1);
//        } else {
//            bubbleSort(row - 1, 0);
//        }
//    }

    // recursion reverse
    private void reverse(Node node) {
        if (node == tail) {
            head = tail;
            return;
        }
        reverse(node.next);
        tail.next = node;
        tail = node;
        tail.next = null;
    }

    // in place reversal of linked list
    // google, microsoft, apple, amazon: https://leetcode.com/problems/reverse-linked-list/
    public void reverse() {
        if (size < 2) {
            return;
        }

        Node prev = null;
        Node present = head;
        Node next = present.next;

        while (present != null) {
            present.next = prev;
            prev = present;
            present = next;
            if (next != null) {
                next = next.next;
            }
        }
        head = prev;
    }


    public static void main(String[] args) {
        Basics first = new Basics();
        Basics second = new Basics();

        Basics ans = Basics.merge(first, second);
        ans.display();

    }



}
