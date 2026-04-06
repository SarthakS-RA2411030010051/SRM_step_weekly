import java.util.*;

class Transaction {
    String id;
    double fee;

    Transaction(String id, double fee) {
        this.id = id;
        this.fee = fee;
    }
}

public class Problem1 {
    public static void bubbleSort(List<Transaction> list) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).fee > list.get(j + 1).fee) {
                    Transaction temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }
    }

    public static void main(String[] args) {
        List<Transaction> list = new ArrayList<>();
        list.add(new Transaction("id1", 10.5));
        list.add(new Transaction("id2", 25.0));
        list.add(new Transaction("id3", 5.0));

        bubbleSort(list);

        for (Transaction t : list) {
            System.out.println(t.id + " " + t.fee);
        }
    }
}