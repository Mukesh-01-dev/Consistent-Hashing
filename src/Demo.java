import java.util.HashMap;
import java.util.Map;

public class Demo {

    public static void main(String[] args) {

        // Step 1: Core components
        HashFunction hashFunction = new HashFunction();
        ConsistentHashRing ring = new ConsistentHashRing();

        // 5 virtual nodes per server (small but enough to demonstrate)
        ConsistentHash consistentHash =
                new ConsistentHash(hashFunction, ring, 5);

        // Step 2: Add initial servers
        consistentHash.addServer("A");
        consistentHash.addServer("B");
        consistentHash.addServer("C");

        // Step 3: Map keys to servers BEFORE adding new server
        Map<String, String> before = new HashMap<>();
        for (int i = 0; i < 100; i++) {
            String key = "user" + i;
            before.put(key, consistentHash.getServer(key));
        }

        // Step 4: Add a new server (scale horizontally)
        consistentHash.addServer("D");

        // Step 5: Map keys again AFTER adding server
        Map<String, String> after = new HashMap<>();
        for (int i = 0; i < 100; i++) {
            String key = "user" + i;
            after.put(key, consistentHash.getServer(key));
        }

        // Step 6: Count how many keys moved
        int moved = 0;
        for (String key : before.keySet()) {
            if (!before.get(key).equals(after.get(key))) {
                moved++;
            }
        }

        // Step 7: Print results
        System.out.println("Total keys: 100");
        System.out.println("Keys moved after adding server D: " + moved);
    }
}

