package util;
import java.util.concurrent.atomic.AtomicLong;

public class IdGenerator {
    private static final AtomicLong counter = new AtomicLong(1);
    public static String generateId(String prefix) { return prefix + "-" + counter.getAndIncrement(); }
}