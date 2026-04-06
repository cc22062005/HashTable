import java.util.*;

// Problem 4: Portfolio Return Sorting
public class PortfolioReturnSorting {

    static class Asset {
        String symbol;
        double returnRate;
        double volatility;

        Asset(String symbol, double returnRate, double volatility) {
            this.symbol = symbol;
            this.returnRate = returnRate;
            this.volatility = volatility;
        }

        @Override
        public String toString() {
            return symbol + ":" + returnRate + "%";
        }
    }

    // Merge Sort by returnRate ascending (stable - preserves original order for ties)
    static void mergeSort(Asset[] arr, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid + 1, right);
            merge(arr, left, mid, right);
        }
    }

    static void merge(Asset[] arr, int left, int mid, int right) {
        Asset[] temp = new Asset[right - left + 1];
        int i = left, j = mid + 1, k = 0;
        while (i <= mid && j <= right) {
            // stable: use <= to preserve original order for equal returnRate
            if (arr[i].returnRate <= arr[j].returnRate) temp[k++] = arr[i++];
            else temp[k++] = arr[j++];
        }
        while (i <= mid) temp[k++] = arr[i++];
        while (j <= right) temp[k++] = arr[j++];
        for (int x = 0; x < temp.length; x++) arr[left + x] = temp[x];
    }

    // Quick Sort by returnRate DESC + volatility ASC (median-of-3 pivot)
    static void quickSort(Asset[] arr, int low, int high) {
        if (low < high) {
            if (high - low < 10) {
                insertionSort(arr, low, high); // hybrid for small partitions
                return;
            }
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    static int medianOfThree(Asset[] arr, int low, int high) {
        int mid = (low + high) / 2;
        if (arr[low].returnRate < arr[mid].returnRate) {
            Asset t = arr[low]; arr[low] = arr[mid]; arr[mid] = t;
        }
        if (arr[low].returnRate < arr[high].returnRate) {
            Asset t = arr[low]; arr[low] = arr[high]; arr[high] = t;
        }
        if (arr[mid].returnRate < arr[high].returnRate) {
            Asset t = arr[mid]; arr[mid] = arr[high]; arr[high] = t;
        }
        Asset t = arr[mid]; arr[mid] = arr[high]; arr[high] = t;
        return high;
    }

    static int partition(Asset[] arr, int low, int high) {
        medianOfThree(arr, low, high);
        Asset pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            // DESC returnRate, then ASC volatility
            boolean shouldSwap = arr[j].returnRate > pivot.returnRate ||
                (arr[j].returnRate == pivot.returnRate && arr[j].volatility < pivot.volatility);
            if (shouldSwap) {
                i++;
                Asset temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
            }
        }
        Asset temp = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = temp;
        return i + 1;
    }

    static void insertionSort(Asset[] arr, int low, int high) {
        for (int i = low + 1; i <= high; i++) {
            Asset key = arr[i];
            int j = i - 1;
            while (j >= low && arr[j].returnRate < key.returnRate) {
                arr[j + 1] = arr[j]; j--;
            }
            arr[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        Asset[] assets = {
            new Asset("AAPL", 12.0, 0.3),
            new Asset("TSLA", 8.0, 0.5),
            new Asset("GOOG", 15.0, 0.2)
        };

        Asset[] copy = assets.clone();

        mergeSort(assets, 0, assets.length - 1);
        System.out.println("Merge (asc): " + Arrays.toString(assets));

        quickSort(copy, 0, copy.length - 1);
        System.out.println("Quick (desc): " + Arrays.toString(copy));
    }
}
