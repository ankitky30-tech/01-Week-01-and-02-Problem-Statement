import java.util.*;

class Transaction {

    int id;
    int amount;
    String merchant;

    Transaction(int id, int amount, String merchant) {
        this.id = id;
        this.amount = amount;
        this.merchant = merchant;
    }
}

class FraudDetection {

    public static void findTwoSum(List<Transaction> list, int target) {

        Map<Integer, Transaction> map = new HashMap<>();

        for (Transaction t : list) {

            int complement = target - t.amount;

            if (map.containsKey(complement)) {

                Transaction other = map.get(complement);

                System.out.println("Pair: " + other.id + " + " + t.id);
            }

            map.put(t.amount, t);
        }
    }

    public static void detectDuplicates(List<Transaction> list) {

        Map<String, List<Transaction>> map = new HashMap<>();

        for (Transaction t : list) {

            String key = t.amount + "-" + t.merchant;

            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(t);
        }

        for (String key : map.keySet()) {

            if (map.get(key).size() > 1)
                System.out.println("Duplicate: " + key);
        }
    }

    public static void main(String[] args) {

        List<Transaction> list = new ArrayList<>();

        list.add(new Transaction(1, 500, "StoreA"));
        list.add(new Transaction(2, 300, "StoreB"));
        list.add(new Transaction(3, 200, "StoreC"));

        findTwoSum(list, 500);

        detectDuplicates(list);
    }
}