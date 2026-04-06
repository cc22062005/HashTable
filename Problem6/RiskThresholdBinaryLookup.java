import java.util.*;

// Problem 6: Risk Threshold Binary Lookup
public class RiskThresholdBinaryLookup {

    // Linear Search - find threshold match in unsorted risk bands
    static int linearSearchThreshold(int[] riskBands, int threshold) {
        int comparisons = 0;
        for (int i = 0; i < riskBands.length; i++) {
            comparisons++;
            if (riskBands[i] == threshold) {
                System.out.println("Linear: threshold=" + threshold +
                    " found at index " + i + " (" + comparisons + " comps)");
                return i;
            }
        }
        System.out.println("Linear: threshold=" + threshold +
            " --> not found (" + comparisons + " comps)");
        return -1;
    }

    // Binary Search - find floor (largest <= target) in sorted risk bands
    static int binarySearchFloor(int[] sortedBands, int target) {
        int low = 0, high = sortedBands.length - 1, comparisons = 0;
        int floorIdx = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;
            if (sortedBands[mid] <= target) {
                floorIdx = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        if (floorIdx != -1)
            System.out.println("Binary floor(" + target + "): " + sortedBands[floorIdx] +
                " (" + comparisons + " comps)");
        else
            System.out.println("Binary floor(" + target + "): none (" + comparisons + " comps)");
        return floorIdx;
    }

    // Binary Search - find ceiling (smallest >= target) in sorted risk bands
    static int binarySearchCeiling(int[] sortedBands, int target) {
        int low = 0, high = sortedBands.length - 1, comparisons = 0;
        int ceilIdx = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;
            if (sortedBands[mid] >= target) {
                ceilIdx = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        if (ceilIdx != -1)
            System.out.println("Binary ceiling(" + target + "): " + sortedBands[ceilIdx] +
                " (" + comparisons + " comps)");
        else
            System.out.println("Binary ceiling(" + target + "): none (" + comparisons + " comps)");
        return ceilIdx;
    }

    // Find insertion point for a new client risk score
    static int findInsertionPoint(int[] sortedBands, int newScore) {
        int low = 0, high = sortedBands.length;
        while (low < high) {
            int mid = (low + high) / 2;
            if (sortedBands[mid] < newScore) low = mid + 1;
            else high = mid;
        }
        System.out.println("Insertion point for " + newScore + ": index " + low);
        return low;
    }

    public static void main(String[] args) {
        int[] sortedRisks = {10, 25, 50, 100};
        System.out.println("Sorted risks: " + Arrays.toString(sortedRisks));

        // Linear search for threshold=30 (not in list)
        linearSearchThreshold(sortedRisks, 30);

        // Binary search for floor and ceiling of 30
        binarySearchFloor(sortedRisks, 30);    // should return 25
        binarySearchCeiling(sortedRisks, 30);  // should return 50

        // Find insertion point for new client with risk 30
        findInsertionPoint(sortedRisks, 30);

        System.out.println();
        System.out.println("Use Cases: Dynamic risk pricing tables, Compliance band assignment");
    }
}
