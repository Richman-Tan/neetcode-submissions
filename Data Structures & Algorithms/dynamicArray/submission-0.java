class DynamicArray {
    private int[] array;
    private int size;
    private int capacity;

    // Constructor to initialize an empty array with the given capacity
    public DynamicArray(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0");
        }
        this.array = new int[capacity];
        this.size = 0;
        this.capacity = capacity;
    }

    // Get the element at index i
    public int get(int i) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("Index is out of bounds");
        }
        return array[i];
    }

    // Set the element at index i to n
    public void set(int i, int n) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("Index is out of bounds");
        }
        array[i] = n;
    }

    // Push the element n to the end of the array
    public void pushback(int n) {
        if (size == capacity) {
            resize();
        }
        array[size++] = n;
    }

    // Pop and return the element at the end of the array
    public int popback() {
        if (size == 0) {
            throw new IllegalStateException("Array is empty");
        }
        return array[--size];
    }

    // Double the capacity of the array
    private void resize() {
        int newCapacity = capacity * 2;
        int[] newArray = new int[newCapacity];
        for (int i = 0; i < size; i++) {
            newArray[i] = array[i];
        }
        array = newArray;
        capacity = newCapacity;
    }

    // Get the number of elements in the array
    public int getSize() {
        return size;
    }

    // Get the capacity of the array
    public int getCapacity() {
        return capacity;
    }
}
