public class ArrayList {

    private String[] elements;
    private int size;

    public ArrayList(int capacity) {
        elements = new String[capacity];
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void add(String element) {
        elements[size] = element;
        size++;
    }

    public int size() {
        return size;
    }
}