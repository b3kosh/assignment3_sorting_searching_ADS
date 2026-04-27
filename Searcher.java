public class Searcher {

    // Бинарный поиск (Binary Search) [cite: 23, 35]
    // Важно: массив ДОЛЖЕН быть отсортирован [cite: 83]
    public int search(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == target) return mid; // Нашли!
            if (arr[mid] < target) low = mid + 1; // Ищем в правой части
            else high = mid - 1; // Ищем в левой части
        }
        return -1; // Не нашли
    }
}