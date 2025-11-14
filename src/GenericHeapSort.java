import java.util.ArrayList;
import java.util.Comparator;
import java.util.PriorityQueue;

class StringComparator implements Comparator<String> {

    @Override
    public int compare(String arg1, String arg2) {
        return arg1.compareTo(arg2);
    }
}

class StudentComparator implements Comparator<Student> {
    @Override
    public int compare(Student o1, Student o2) {
        if (o1.grade == o2.grade)
            return o1.name.compareTo(o2.name);
        return o1.grade - o2.grade;
    }
}

public class GenericHeapSort {

    public static void sort(String[] arr, int len) {

        // creates a priority queue using the StringComparator
        PriorityQueue<String> heap = new PriorityQueue<>(new StringComparator());

        for (int i = 0; i < len; i++)
            heap.add(arr[i]);

        int i = 0;
        while (heap.size() > 0) { // as long as the heap is not empty
            String ele = heap.peek(); // get the topmost item
            heap.remove(); // remove the topmost item
            arr[i++] = ele;
        }
    }

    public static void sort(ArrayList<Student> students) {
        // creates a priority queue using the StringComparator
        PriorityQueue<Student> heap = new PriorityQueue<>(new StudentComparator());

        for (int i = 0; i < students.size(); i++)
            heap.add(students.get(i));

        students.clear();
        while (heap.size() > 0) { // as long as the heap is not empty
            Student ele = heap.peek(); // get the topmost item
            heap.remove(); // remove the topmost item
            students.add(ele);
        }
    }
}