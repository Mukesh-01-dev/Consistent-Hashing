public class ConsistentHash {
    private final HashFunction hashFunction;
    private final ConsistentHashRing ring;
    private final int virtualNodes;


    public ConsistentHash(HashFunction hashFunction, ConsistentHashRing ring, int virtualNodes) {
        this.hashFunction = hashFunction;
        this.ring = ring;
        this.virtualNodes = virtualNodes;
    }

    public void addServer(String serverName) {
        for (int i = 0; i < virtualNodes; i++) {
            String virtualNodeId = serverName + "#" + i;
            long position = hashFunction.hash(virtualNodeId);
            ring.add(position, serverName);
        }
    }

    public void removeServer(String serverName) {
        for (int i = 0; i < virtualNodes; i++) {
            String virtualNodeId = serverName + "#" + i;
            long position = hashFunction.hash(virtualNodeId);
            ring.remove(position);
        }
    }

    public String getServer(String key) {
        long position = hashFunction.hash(key);
        return ring.getNext(position);
    }
}
