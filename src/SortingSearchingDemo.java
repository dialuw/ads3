import java.util.*;

public class SortingSearchingDemo {

    // ==================== BUBBLE SORT ====================
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // ==================== HEAP SORT ====================
    public static void heapSort(int[] arr) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            heapify(arr, i, 0);
        }
    }

    private static void heapify(int[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        if (left < n && arr[left] > arr[largest]) largest = left;
        if (right < n && arr[right] > arr[largest]) largest = right;
        if (largest != i) {
            int swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;
            heapify(arr, n, largest);
        }
    }

    // ==================== MERGE SORT ====================
    public static void mergeSort(int[] arr, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        int[] L = new int[n1];
        int[] R = new int[n2];
        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];
        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    // ==================== QUICK SORT ====================
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    // ==================== LINEAR SEARCH ====================
    public static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) return i;
        }
        return -1;
    }

    // ==================== BINARY SEARCH ====================
    public static int binarySearch(int[] arr, int key) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == key) return mid;
            if (arr[mid] < key) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    // ==================== MAIN METHOD ====================
    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("ДЕМОНСТРАЦИЯ АЛГОРИТМОВ СОРТИРОВКИ И ПОИСКА");
        System.out.println("============================================================");

        // Тестовый массив
        int[] original = {64, 34, 25, 12, 22, 11, 90};

        // 1. Bubble Sort
        System.out.println("\n1. BUBBLE SORT:");
        int[] bubbleArr = original.clone();
        System.out.println("  Исходный: " + Arrays.toString(bubbleArr));
        bubbleSort(bubbleArr);
        System.out.println("  Отсортированный: " + Arrays.toString(bubbleArr));

        // 2. Heap Sort
        System.out.println("\n2. HEAP SORT:");
        int[] heapArr = original.clone();
        System.out.println("  Исходный: " + Arrays.toString(heapArr));
        heapSort(heapArr);
        System.out.println("  Отсортированный: " + Arrays.toString(heapArr));

        // 3. Merge Sort
        System.out.println("\n3. MERGE SORT:");
        int[] mergeArr = original.clone();
        System.out.println("  Исходный: " + Arrays.toString(mergeArr));
        mergeSort(mergeArr, 0, mergeArr.length - 1);
        System.out.println("  Отсортированный: " + Arrays.toString(mergeArr));

        // 4. Quick Sort
        System.out.println("\n4. QUICK SORT:");
        int[] quickArr = original.clone();
        System.out.println("  Исходный: " + Arrays.toString(quickArr));
        quickSort(quickArr, 0, quickArr.length - 1);
        System.out.println("  Отсортированный: " + Arrays.toString(quickArr));

        // 5. Linear Search
        System.out.println("\n5. LINEAR SEARCH:");
        int[] searchArr = {10, 20, 30, 40, 50};
        int targetLin = 30;
        int linResult = linearSearch(searchArr, targetLin);
        System.out.println("  Массив: " + Arrays.toString(searchArr));
        System.out.println("  Ищем: " + targetLin);
        System.out.println("  Результат: индекс " + linResult +
                (linResult != -1 ? " (значение найдено)" : " (значение не найдено)"));

        // 6. Binary Search
        System.out.println("\n6. BINARY SEARCH:");
        int[] binaryArr = {11, 12, 22, 25, 34, 64, 90}; // Отсортированный!
        int targetBin = 22;
        System.out.println("  Массив: " + Arrays.toString(binaryArr));
        System.out.println("  Ищем: " + targetBin);
        int binResult = binarySearch(binaryArr, targetBin);
        System.out.println("  Результат: индекс " + binResult +
                (binResult != -1 ? " (значение найдено)" : " (значение не найдено)"));

        System.out.println("\n============================================================");
    }
}