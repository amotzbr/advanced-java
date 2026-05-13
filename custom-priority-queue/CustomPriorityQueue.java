import java.util.ArrayList;
import java.util.Iterator;


public class CustomPriorityQueue<T> implements Iterable<T> {
    private ArrayList<T>[] queues;
    private final int MAX_PRIORITY = 10;
    private final int MIN_PRIORITY = 1;

//constructor
    public CustomPriorityQueue(int n) {
        if (n < MIN_PRIORITY || n > MAX_PRIORITY) {
            throw new IllegalArgumentException("Error-size of queue should be between " + MIN_PRIORITY + "-" + MAX_PRIORITY);
        }
        queues = (ArrayList<T>[]) new ArrayList[n];
//initialize
        for (int i = 0; i < n; i++) {
            queues[i] = new ArrayList<T>();
        }
    }
//Add function
    public void add(T item, int priority) {
        if (priority < MIN_PRIORITY || priority > queues.length) {
            throw new IllegalArgumentException("Error-size of queue should be between " + MIN_PRIORITY + "-" + queues.length);
        }
        queues[priority - 1].add(item);// priority - 1 because array start with index 0 priority with 1

    }

    public T poll() {
        for (int i = 0; i < queues.length; i++) {
            if (!queues[i].isEmpty()) {
                return queues[i].remove(0);

            }

        }
        return null;
    }

    public boolean contains(T item) {
        for (int i = 0; i < queues.length; i++) {
            for (T element : queues[i]) {
                if (item.equals(element)) {
                    return true;
                }
            }

        }
        return false;


    }

    public boolean remove(T item) {
        for (ArrayList<T> queue : queues) {
            Iterator<T> iterator = queue.iterator();
            while (iterator.hasNext()) {
                T element = iterator.next();
                if (element.equals(item) ) {
                    iterator.remove();
                    return true;
                }
            }
        }
        return false;
    }

    public int size() {
        int size = 0;
        for (int i = 0; i < queues.length; i++) {
            for (T element : queues[i]) {
                size++;

            }
        }
        return size;
    }
    //creating an iterator using the array list iterator of each cell on the array of arraylists
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private int priorityIndex = 0;
            private Iterator<T> current_Iterator = queues[0].iterator();

            private void advance() {
                //Skip empty list
                while (priorityIndex < queues.length && !current_Iterator.hasNext()) {
                    //As long as we didn't reach the end of the queue and the current arraylist is empty
                    priorityIndex++;//Skip to next queue
                    if (priorityIndex < queues.length) {
                        current_Iterator = queues[priorityIndex].iterator();//Initialize iterator to next line
                    }

                }
            }

            @Override
            public boolean hasNext() {
                advance();
                return priorityIndex < queues.length && current_Iterator.hasNext();
            }

            @Override
            public T next() {
                advance();
                return current_Iterator.next();
            }
        };
    }
}













