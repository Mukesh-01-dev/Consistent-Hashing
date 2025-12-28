import java.util.TreeMap;
import java.util.Map;

public class ConsistentHashRing {
    private final TreeMap<Long, String> ring = new TreeMap<>();

    public void add(long position, String value) {
        ring.put(position, value);
    }

    public void remove(long position) {
        ring.remove(position);
    }
    public String getNext(long keyPosition) {
        Map.Entry<Long, String> entry = ring.ceilingEntry(keyPosition);
        if (entry != null) {
            return entry.getValue();
        }
        return ring.firstEntry().getValue();
    }
}
