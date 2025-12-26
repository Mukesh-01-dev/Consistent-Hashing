import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.nio.ByteBuffer;

public class HashFunction{
    public long hash(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");

            byte[] hashBytes = md.digest(input.getBytes());

            ByteBuffer buffer = ByteBuffer.wrap(hashBytes);
            long hashValue = buffer.getLong();

            // Ensure non-negative value 
            return hashValue & Long.MAX_VALUE;

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("MD5 algorithm not found", e);
        }
    }
}