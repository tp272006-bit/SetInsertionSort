public class InsertionSort {
    public static void insertionSort(int[] list) {
        for (int i = 1; i < list.length; i++) {
            int key = list[i];
            int j = i - 1;

            while(j >= 0 && list[j] > key) {
                list[j + 1] = list[j];
                j = j - 1;
            }
            list[j + 1] = key;

            System.out.println("Step " + i + ": " + java.util.Arrays.toString(list));
        }

    }
    public static void main(String[] args) {
        int[] list = {12, 3, 5, 7, 9, 1, 2, 4, 6, 8};
        insertionSort(list);
    }
}
