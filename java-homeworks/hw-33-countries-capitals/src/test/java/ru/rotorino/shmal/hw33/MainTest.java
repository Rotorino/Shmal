package ru.rotorino.shmal.hw33;
import org.junit.jupiter.api.Test;
import java.time.Duration;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
class MainTest {
    @Test void readsPairsWithoutHanging() {
        List<CountryInfo> result = assertTimeoutPreemptively(Duration.ofSeconds(3), Main::readPairs);
        assertEquals(10, result.size());
        assertEquals("Austria", result.get(0).getCountry()); assertEquals("Vienna", result.get(0).getCapital());
        assertEquals("Spain", result.get(9).getCountry()); assertEquals("Madrid", result.get(9).getCapital());
    }
}
