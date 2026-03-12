package linkedList.singlyLinkedList;

public class Singly {
    public Node head;
    public Node tail;
    int size = 0;

//    insert at beginning
    public void insertAtBeginning(int data)
    {
        Node node  = new Node(data);
        if(size ==0)
        {
            head = node;
            tail = node;
        }
        else {
            node.next = head;
            head = node;
        }
        size++;
    }

    //    insert at last
    public void insertAtLast(int data)
    {
        Node node = new Node(data);
        if(size == 0)
        {
            head = node;
            tail = node;
        }
        /*theoretically we can do like this but this "WRONG" as LinkedList does not
        support index based searching. so we cannot go directly to tail we need to traverse it
        by starting from head*/

//        else {
//            tail.next = node;
//            node.next = null;
//            tail = node;
//        }

        else
        {
            Node temp = head;
            while(temp.next!=null)
            {
                temp = temp.next;
            }
            temp.next =node;
            tail = node;
        }
        size++;
    }

    //    insert at specific Position
    public void insertInMiddle(int data, int index)
    {
        if(index == 0)
        {
            insertAtBeginning(data);
        }
        else if(index == size)
        {
            insertAtLast(data);
        }
        else if(index>size)
        {
            throw new IndexOutOfBoundsException("Index greater than size");
        }
        else
        {
            Node node = new Node(data);
            Node temp = head;
            for(int i =0; i<index-1;i++)
            {
                temp = temp.next;
            }
            Node var = temp.next;
            temp.next = node;
            node.next = var;
            size++;
        }
    }

    public void display()
    {
        if(size == 0)
        {
            System.out.println("LinkedList is empty!!");
            return;
        }
        Node temp = head;
        System.out.print(temp.value);
        while(temp.next!=null)
        {
            temp = temp.next;
            System.out.print("->"+temp.value);
        }
    }

}
