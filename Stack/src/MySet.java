import java.util.ArrayList;
import java.util.List;

public class MySet {

    private List<String> items;

    public MySet() {
        items = new ArrayList<>();
    }

    public boolean add(String item) {
        if (items.contains(item)) {
            return false;
        }

        items.add(item);
        return true;
    }

    public boolean remove(String item) {
        return items.remove(item);
    }

    public boolean contains(String item) {
        return items.contains(item);
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public int size() {
        return items.size();
    }

    public void clear() {
        items.clear();
    }
}