package linkedList.singlyLinkedList;

public class Node {

    public int value;
    public Node next;

    // constructor
    public Node(int value)
    {
        this.value = value;
    }

    // constructor
    public Node(int value, Node next)
    {
        this.value = value;
        this.next = next;
    }
}
