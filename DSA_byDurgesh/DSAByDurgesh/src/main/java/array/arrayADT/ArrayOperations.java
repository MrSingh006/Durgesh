package array.arrayADT;

public class ArrayOperations {
    public static void main(String[] args)
    {
        ArrayADT array = new ArrayADTImpl(10);

        array.insert(10);
        array.insert(20);
        array.insert(30);

        System.out.println("Array Size : "+array.getSize());

        // print all elements
        array.traverse();

        array.update(1,80);

        array.traverse();

        int search = array.search(80);
        System.out.println(search);

        array.delete(1);

        array.traverse();

        int search1 = array.search(30);
        System.out.println(search1);
    }
}
