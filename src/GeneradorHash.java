import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class GeneradorHash {

public static String sha256(String input) {
    try {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hash = digest.digest(input.getBytes(StandardCharsets.UTF_8));

        StringBuilder hexString = new StringBuilder(hash.length * 2);
        for (byte b : hash) {
            hexString.append(String.format("%02x", b));
        }
        return hexString.toString();

    } catch (Exception e) {
        throw new RuntimeException("Error calculant SHA-256", e);
    }
}
}
