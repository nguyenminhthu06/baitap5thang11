import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class ListSortable<E extends Comparable<E>>  {
    private List<E> list;

    public ListSortable() {
        this.list = new ArrayList<>();
    }

    public void add (E value) {
        list.add(value);
    }

    public void print() {
        Collections.sort(list);
        for (E value : list) {
            System.out.println(value);
        }
    }
}