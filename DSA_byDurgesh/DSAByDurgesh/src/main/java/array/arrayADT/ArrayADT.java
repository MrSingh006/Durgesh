package array.arrayADT;

public interface ArrayADT {
    // insert data into our array
    void insert(int value);

    // delete
    void delete(int deleteIndex);

    // search element and return index
    int search(int value);

    // get data
    int get(int index);

    // traverse array
    void traverse();

    // update array
    void update(int updateIndex, int value);

    // get size of array
    int getSize();
}
