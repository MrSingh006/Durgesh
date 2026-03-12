package linkedList.singlyLinkedList;

public class Main {
    public static void main(String[] args) {
        Singly sll = new Singly();
        sll.insertAtBeginning(10);
        sll.insertAtBeginning(20);
        sll.insertAtBeginning(30);
        sll.insertAtLast(40);
        sll.insertAtLast(50);
        sll.insertAtLast(60);
        sll.insertInMiddle(100,3);
        sll.insertInMiddle(200,1);
        sll.display();
    }
}
