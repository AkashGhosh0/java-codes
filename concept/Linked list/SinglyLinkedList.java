import java.util.*;

public class SinglyLinkedList {

    private Node head;
    private Node tail;
    private int size;

    public SinglyLinkedList() {
        this.size = 0;
    }

    private class Node {
        private int value;
        private Node next;

        public Node(int value) {
            this.value = value;
        }

        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    public void insertFirst(int val){
        Node node = new Node(val);
        node.next = head;
        head = node;

        if (tail == null) {
            tail = head;
        }

        size += 1;
    }

    public String printList(){
        StringBuilder sp = new StringBuilder();
        if(head == null){
            System.out.println("null");
        }

        Node temp = head;
        while (temp != null) {
            System.out.print(temp.value + " -> ");
            temp = temp.next;
        }
        System.out.print("null");
        System.out.println(", tail = " + tail.value);
        return sp.toString();
    }

    public String reverseList(){
        StringBuilder sb = new StringBuilder();
        ArrayList<Integer> arr = new ArrayList<>();
        if(head == null){
            System.out.println("null");   
        }

        Node temp = head;
        while (temp != null) {
            arr.add(temp.value);
            temp = temp.next;
        }

        for(int i = arr.size()-1; i >= 0; i--){
            sb.append(arr.get(i)).append(" -> ");
        }
        sb.append(" null");
        return sb.toString();
    }

}
  