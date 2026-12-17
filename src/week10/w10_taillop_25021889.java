package week10;

public class w10_taillop_25021889 {

    // Lớp để lưu trữ kết quả cặp (max, min)
    static class Pair {
        int min;
        int max;

        public Pair(int min, int max) {
            this.min = min;
            this.max = max;
        }
    }

    // Hàm đệ quy tìm max, min bằng phương pháp chia để trị
    public static Pair getMinMax(int[] arr, int low, int high) {
        // Trường hợp 1: Mảng chỉ có 1 phần tử
        if (low == high) {
            return new Pair(arr[low], arr[low]);
        }

        // Trường hợp 2: Mảng có 2 phần tử
        if (high == low + 1) {
            if (arr[low] > arr[high]) {
                return new Pair(arr[high], arr[low]);
            } else {
                return new Pair(arr[low], arr[high]);
            }
        }

        // Trường hợp 3: Mảng có nhiều hơn 2 phần tử -> Chia đôi mảng
        int mid = low + (high - low) / 2;

        // Đệ quy tìm max, min của nửa trái và nửa phải
        Pair leftPair = getMinMax(arr, low, mid);
        Pair rightPair = getMinMax(arr, mid + 1, high);

        // Kết hợp kết quả từ 2 nửa
        int overallMin = Math.min(leftPair.min, rightPair.min);
        int overallMax = Math.max(leftPair.max, rightPair.max);

        return new Pair(overallMin, overallMax);
    }

    public static void main(String[] args) {
        int[] arr = {3, 8, 1, 9, 2, 5, 12, -4, 7};
        int n = arr.length;

        Pair result = getMinMax(arr, 0, n - 1);

        System.out.println("Dãy số ban đầu: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.println("Giá trị nhỏ nhất (Min): " + result.min);
        System.out.println("Giá trị lớn nhất (Max): " + result.max);
    }
}