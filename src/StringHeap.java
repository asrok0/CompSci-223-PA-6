
import java.util.ArrayList;
import java.util.Arrays;

public class StringHeap {

    private ArrayList<String> heapArray;

    public StringHeap() {
        heapArray = new ArrayList<>();
    }   //End Constructor

    public String top() {
        return heapArray.get(0);
    }   //End top()

    private void swap(int index1, int index2) {
        String temp = heapArray.get(index1);
        heapArray.set(index1, heapArray.get(index2));
        heapArray.set(index2, temp);
    }   //End swap()

    public void insert(String value) {

        heapArray.add(value);
        int i = heapArray.size() - 1;

        while (i > 0) {
            int parent = (i - 1)/2;

            if (heapArray.get(i).compareTo(heapArray.get(parent)) < 0) {
                swap(i, parent);
                i = parent;
            }
            else {break;}
        }

    }   //End insert()

    public void extract() {

        if (heapArray.size() == 0) {return;}

        int lastIndex = heapArray.size() - 1;

        heapArray.set(0, heapArray.get(lastIndex));
        heapArray.remove(lastIndex);

        int i = 0;
        int size = heapArray.size();

        while (true) {
            int left = 2*i+1;
            int right = 2*i+2;
            int minIndex = i;

            if (left < size && heapArray.get(left).compareTo(heapArray.get(minIndex)) < 0) {
                minIndex = left;
            }

            if (right < size && heapArray.get(right).compareTo(heapArray.get(minIndex)) < 0) {
                minIndex = right;
            }

            if (minIndex == i) {break;}

            swap(i, minIndex);
            i = minIndex;

        }

    }   //End extract()

    public static void heapSort(String array[], int arrayLen) throws Exception {
        StringHeap heap = new StringHeap();
        for (String s : array)
            heap.insert(s);
        System.out.println("After Insertion: " + heap.heapArray);
        for (int i = 0; i < arrayLen; i++) {
            array[i] = heap.top();
            heap.extract();
        }
    }   //End heapSort()

    public int size() {
        return heapArray.size();
    }   //End size()

    public String toString() {
        return heapArray.toString();
    }   //End toString()

}   //End Class