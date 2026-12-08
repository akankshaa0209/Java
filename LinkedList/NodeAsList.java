package LinkedList;

public class NodeAsList {
        static class Node {
            int val;
            Node next;

            Node(int val) {
                this.val = val;
            }
        }

        // Display function
        public static void display(Node head) {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.val + " -> ");
                temp = temp.next;
            }
            System.out.println("END");
        }

        // Delete first node
        public static Node deleteFirst(Node head) {
            if (head == null) {
                throw new RuntimeException("List is empty");
            }
            return head.next;
        }



        // Delete last node
        public static Node deleteLast(Node head) {
            if (head == null) {
                throw new RuntimeException("List is empty");
            }

            if (head.next == null) {
                return null;
            }

            Node curr = head;
            while (curr.next.next != null) {
                curr = curr.next;
            }

            curr.next = null;
            return head;
        }

        public static void main(String[] args) {

            // Manually building the list
            Node head = new Node(1);
            head.next = new Node(2);
            head.next.next = new Node(3);
            head.next.next.next = new Node(4);

            display(head);

            head = deleteFirst(head);
            display(head);

            head = deleteLast(head);
            display(head);
        }
    }

