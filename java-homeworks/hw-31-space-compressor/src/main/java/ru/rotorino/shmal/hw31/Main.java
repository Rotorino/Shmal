package ru.rotorino.shmal.hw31;
import java.io.*;
import java.nio.charset.StandardCharsets;
public class Main {
    public static String compress(String text) {
        try (ByteArrayInputStream in = new ByteArrayInputStream(text.getBytes(StandardCharsets.UTF_8)); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            int current, previous = -1;
            while ((current = in.read()) != -1) { if (current != ' ' || previous != ' ') out.write(current); previous = current; }
            return out.toString(StandardCharsets.UTF_8);
        } catch (IOException e) { throw new UncheckedIOException(e); }
    }
    public static void main(String[] args) { System.out.println(compress("Java   IO  streams   are powerful.")); }
}
