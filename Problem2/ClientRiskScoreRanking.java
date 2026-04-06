import java.util.*;

// Problem 2: Client Risk Score Ranking
public class ClientRiskScoreRanking {

    static class Client {
        String name;
        int riskScore;
        double accountBalance;

        Client(String name, int riskScore, double accountBalance) {
            this.name = name;
            this.riskScore = riskScore;
            this.accountBalance = accountBalance;
        }

        @Override
        public String toString() {
            return name + ":" + riskScore;
        }
    }

    // Bubble Sort by riskScore ascending - visualize swaps
    static void bubbleSortAsc(Client[] arr) {
        int n = arr.length;
        int swaps = 0;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].riskScore > arr[j + 1].riskScore) {
                    Client temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaps++;
                }
            }
        }
        System.out.println("Bubble (asc): " + Arrays.toString(arr) + " // Swaps: " + swaps);
    }

    // Insertion Sort by riskScore DESC, then accountBalance ASC
    static void insertionSortDesc(Client[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            Client key = arr[i];
            int j = i - 1;
            while (j >= 0 && (arr[j].riskScore < key.riskScore ||
                    (arr[j].riskScore == key.riskScore && arr[j].accountBalance > key.accountBalance))) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
        System.out.println("Insertion (desc): " + Arrays.toString(arr));
    }

    // Identify top N highest risk clients
    static void topRiskClients(Client[] arr, int n) {
        Client[] sorted = arr.clone();
        // Sort descending by risk
        Arrays.sort(sorted, (a, b) -> b.riskScore - a.riskScore);
        System.out.print("Top " + n + " risks: ");
        for (int i = 0; i < Math.min(n, sorted.length); i++) {
            System.out.print(sorted[i] + (i < n - 1 ? ", " : ""));
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Client[] clients = {
            new Client("clientC", 80, 50000),
            new Client("clientA", 20, 10000),
            new Client("clientB", 50, 30000)
        };

        Client[] copy = clients.clone();

        bubbleSortAsc(clients);
        insertionSortDesc(copy);
        topRiskClients(clients, 3);
    }
}
