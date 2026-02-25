package selectsort;

public class SelectSort {
    public static void main(String[] args) {
        int[] nums = {7, 5, 10, 3, 2, 6, 1, 9, -250};
        selectSort(nums);
    }

    public static void selectSort(int[] array) {
        int arr = array[0];
        int indexArr = 0;

        for (int i = 0; i < array.length; i++) {
            if (arr > array[i]){
                arr = array[i];
                indexArr = i;
            }
        }
        System.out.printf("Less value array: %d%n", arr);
        System.out.printf("Index: %d%n", indexArr);
    }
}

