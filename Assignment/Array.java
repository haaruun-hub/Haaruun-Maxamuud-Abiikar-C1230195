package Assignment;
import java.util.Arrays;
import java.util.EmptyStackException;

public class Array<H> {
    private static final int DATASIZE = 2;
    private H[] data;
    private int size;


    public Array() {
        this(DATASIZE);
    }


    public Array(int capacity) {
        data = (H[]) new Object[capacity];
        size = 0;
    }


    public void add(H value) {
        if (size == data.length) {
            grow();
        }
        data[size] = value;
        size++;
    }

    public H remove() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        H topValue = data[--size];
        data[size] = null;
        return topValue;
    }

    public H peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return data[size - 1];
    }

    // Return true if stack is empty
    public boolean isEmpty() {
        return size == 0;
    }

    public int getSize() {
        return size;
    }


    private void grow() {
        data = Arrays.copyOf(data, data.length * 2);
    }

    public void printStack() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        System.out.println(" elements:");
        for (int i = 0; i < size; i++) {
            System.out.println(data[i]);
        }
    }
}

