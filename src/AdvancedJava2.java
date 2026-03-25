import java.util.*;

public class AdvancedJava2 {

    static class Transaction {
        String id;
        double fee;
        String timestamp;

        Transaction(String id, double fee, String timestamp) {
            this.id = id;
            this.fee = fee;
            this.timestamp = timestamp;
        }

        public String toString() {
            return id + ":" + fee + "@" + timestamp;
        }
    }

    static void bubbleSortByFee(List<Transaction> list) {
        int n = list.size();
        int swaps = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).fee > list.get(j + 1).fee) {
                    Collections.swap(list, j, j + 1);
                    swaps++;
                    swapped = true;
                }
            }

            if (!swapped) break;
        }

        System.out.println("Bubble Sort Swaps: " + swaps);
    }

    static void insertionSortByFeeTimestamp(List<Transaction> list) {
        for (int i = 1; i < list.size(); i++) {
            Transaction key = list.get(i);
            int j = i - 1;

            while (j >= 0 &&
                    (list.get(j).fee > key.fee ||
                            (list.get(j).fee == key.fee &&
                                    list.get(j).timestamp.compareTo(key.timestamp) > 0))) {

                list.set(j + 1, list.get(j));
                j--;
            }

            list.set(j + 1, key);
        }
    }

    static void findHighFee(List<Transaction> list) {
        for (Transaction t : list) {
            if (t.fee > 50) {
                System.out.println("High Fee: " + t);
            }
        }
    }

    static class Client {
        String name;
        int riskScore;
        double balance;

        Client(String name, int riskScore, double balance) {
            this.name = name;
            this.riskScore = riskScore;
            this.balance = balance;
        }

        public String toString() {
            return name + ":" + riskScore;
        }
    }

    static void bubbleSortClients(Client[] arr) {
        int swaps = 0;

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j].riskScore > arr[j + 1].riskScore) {
                    Client temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaps++;
                }
            }
        }

        System.out.println("Client Bubble Swaps: " + swaps);
    }

    static void insertionSortClientsDesc(Client[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Client key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j].riskScore < key.riskScore) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }

    static void mergeSort(int[] arr, int l, int r) {
        if (l >= r) return;

        int mid = (l + r) / 2;

        mergeSort(arr, l, mid);
        mergeSort(arr, mid + 1, r);

        merge(arr, l, mid, r);
    }

    static void merge(int[] arr, int l, int m, int r) {
        int[] temp = new int[r - l + 1];

        int i = l;
        int j = m + 1;
        int k = 0;

        while (i <= m && j <= r) {
            if (arr[i] <= arr[j]) temp[k++] = arr[i++];
            else temp[k++] = arr[j++];
        }

        while (i <= m) temp[k++] = arr[i++];
        while (j <= r) temp[k++] = arr[j++];

        System.arraycopy(temp, 0, arr, l, temp.length);
    }

    static void quickSortDesc(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);

            quickSortDesc(arr, low, pi - 1);
            quickSortDesc(arr, pi + 1, high);
        }
    }

    static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] > pivot) {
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

    static int linearSearch(String[] arr, String target) {
        int comps = 0;

        for (int i = 0; i < arr.length; i++) {
            comps++;

            if (arr[i].equals(target)) {
                System.out.println("Linear Comparisons: " + comps);
                return i;
            }
        }

        return -1;
    }

    static int binarySearch(String[] arr, String target) {
        int low = 0;
        int high = arr.length - 1;
        int comps = 0;

        while (low <= high) {
            comps++;

            int mid = (low + high) / 2;

            if (arr[mid].equals(target)) {
                System.out.println("Binary Comparisons: " + comps);
                return mid;
            } else if (arr[mid].compareTo(target) < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return -1;
    }

    static void floorCeil(int[] arr, int target) {
        int floor = -1;
        int ceil = -1;

        int low = 0;
        int high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == target) {
                floor = ceil = arr[mid];
                break;
            } else if (arr[mid] < target) {
                floor = arr[mid];
                low = mid + 1;
            } else {
                ceil = arr[mid];
                high = mid - 1;
            }
        }

        System.out.println("Floor: " + floor + ", Ceiling: " + ceil);
    }

    public static void main(String[] args) {

        List<Transaction> tx = new ArrayList<>();

        tx.add(new Transaction("id1", 10.5, "10:00"));
        tx.add(new Transaction("id2", 25.0, "09:30"));
        tx.add(new Transaction("id3", 5.0, "10:15"));

        bubbleSortByFee(tx);
        System.out.println("Bubble Sorted: " + tx);

        insertionSortByFeeTimestamp(tx);
        System.out.println("Insertion Sorted: " + tx);

        findHighFee(tx);

        Client[] clients = {
                new Client("C", 80, 1000),
                new Client("A", 20, 500),
                new Client("B", 50, 700)
        };

        bubbleSortClients(clients);
        System.out.println(Arrays.toString(clients));

        insertionSortClientsDesc(clients);
        System.out.println("Desc: " + Arrays.toString(clients));

        int[] trades = {500, 100, 300};

        mergeSort(trades, 0, trades.length - 1);
        System.out.println("Merge Sorted: " + Arrays.toString(trades));

        quickSortDesc(trades, 0, trades.length - 1);
        System.out.println("Quick Desc: " + Arrays.toString(trades));

        String[] logs = {"accA", "accB", "accB", "accC"};

        System.out.println("Linear index: " + linearSearch(logs, "accB"));
        System.out.println("Binary index: " + binarySearch(logs, "accB"));

        int[] risks = {10, 25, 50, 100};

        floorCeil(risks, 30);
    }
}