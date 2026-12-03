package ru.rotorino.shmal.hw30;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import static org.junit.jupiter.api.Assertions.*;
class MainTest {
    @Test void supplierIsCalledForEachElement() {
        AtomicInteger counter = new AtomicInteger();
        assertEquals(List.of(1, 2, 3), Main.generate(3, counter::incrementAndGet));
        assertTrue(Main.generate(0, () -> 1).isEmpty());
    }
}
