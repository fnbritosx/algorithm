package quicksort;

public class QuickSort {
    public static void main(String[] args) {
        int[] nums = {33, 10, -5, 2, 100, 55, 2, 0};
        System.out.println("Antes: " + java.util.Arrays.toString(nums));
        quickSort(nums, 0, nums.length - 1);
        System.out.println("Depois: " + java.util.Arrays.toString(nums));
    }

    public static void quickSort(int[] array, int left, int right){
        if (left < right){
            int pivotIndex = partition(array, left, right);
            quickSort(array, left, pivotIndex - 1);
            quickSort(array, pivotIndex + 1, right);
        }
    }

    public static int partition(int[] array, int left, int right){
        int pivot = array[right];
        int lastSmallerIndex = left -1;

        for (int i = left; i < right; i++) {
            if (array[i] <= pivot){
                lastSmallerIndex++;

                int temp = array[lastSmallerIndex];
                array[lastSmallerIndex] = array[i];
                array[i] = temp;
            }
        }

        int temp = array[lastSmallerIndex + 1];
        array[lastSmallerIndex + 1] = array[right];
        array[right] = temp;

        return lastSmallerIndex + 1;
    }
}
