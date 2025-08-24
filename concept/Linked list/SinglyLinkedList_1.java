public class SinglyLinkedList_1 {
    static class Node {
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    public static void main(String[] args) {
        Node firstNode = new Node(3);
        Node secondNode = new Node(6);
        Node thirdNode = new Node(9);
        Node fourthNode = new Node(12);

        firstNode.next = secondNode;
        secondNode.next = thirdNode;
        thirdNode.next = fourthNode;

        Node currentNode = firstNode;
        while (currentNode != null) {
            System.err.print(currentNode.data + " -> ");
            currentNode = currentNode.next;
        }
        System.err.print("null");
    }
}
