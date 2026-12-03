package ru.rotorino.shmal.hw31;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class MainTest {
    @Test void compressesOnlyOrdinarySpaces() {
        assertEquals(" привет мир \t ", Main.compress("  привет   мир  \t   "));
        assertEquals("", Main.compress(""));
        assertEquals("без пробелов", Main.compress("без пробелов"));
    }
}
