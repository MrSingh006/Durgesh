package array.arrayADT;

public class ArrayADTImpl implements ArrayADT {

    private int[] array;

    // it defines how much array is full
    private int index;

    // total size of our array
    private int size;

    public ArrayADTImpl(int size)
    {
        this.size = size;
        this.index = 0;
        this.array = new int[this.size];
    }

    // insert data into our array
    @Override
    public void insert(int value)
    {
        if(index == this.size)
        {
            System.out.println("Array is full");
            return;
        }
        array[index] = value;
        index++;
    }

    // delete
    @Override
    public void delete(int deleteIndex)
    {
        if(deleteIndex >= index || deleteIndex<0)
        {
            System.out.println("invalid index");
            return;
        }
        for(int i = deleteIndex;i<index-1;i++)
        {
            array[i] = array[i+1];
        }
        index--;
    }

    // search element and return index
    @Override
    public int search(int value)
    {
        // default value
        int resultIndex = -1;
        for(int i=0;i<index;i++)
        {
            if(array[i] == value)
            {
                resultIndex = i;
                break;
            }
        }
        return resultIndex;
    }

    // get data
    @Override
    public int get(int index)
    {
        if(index<0 || index >= this.size)
        {
            System.out.println("Invalid index");
            return -1;
        }
        return array[index];
    }

    // traverse array
    @Override
    public void traverse()
    {
        for(int i = 0; i<index; i++)
        {
            System.out.println(array[i]+"\t");
        }
        System.out.println();
    }

    // update array
    @Override
    public void update(int updateIndex, int value)
    {
        if(updateIndex<0 || updateIndex>=index)
        {
            System.out.println("Invalid index");
            return;
        }
        array[updateIndex] = value;
    }

    // get size of array
    @Override
    public int getSize()
    {
        return this.index;
    }
}
