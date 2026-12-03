package ru.rotorino.shmal.hw33;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.*;
public class Main {
    public static void main(String[] args) throws Exception {
        List<CountryInfo> result = readPairs();
        System.out.println("По странам:"); result.stream().sorted(Comparator.comparing(CountryInfo::getCountry)).forEach(System.out::println);
        System.out.println("По столицам:"); result.stream().sorted(Comparator.comparing(CountryInfo::getCapital)).forEach(System.out::println);
    }
    static List<CountryInfo> readPairs() throws Exception {
        BlockingQueue<Optional<String>> queue = new SynchronousQueue<>();
        Semaphore readNext = new Semaphore(1);
        List<CountryInfo> result = new ArrayList<>();
        ExecutorService executor = Executors.newFixedThreadPool(2);
        CompletionService<Void> completed = new ExecutorCompletionService<>(executor);
        try {
            completed.submit(() -> {
                try (BufferedReader reader = reader("/countries.txt")) {
                    while (true) {
                        readNext.acquire(); String line = next(reader);
                        queue.put(Optional.ofNullable(line));
                        if (line == null) return null;
                    }
                } catch (IOException e) { throw new UncheckedIOException(e); }
                catch (InterruptedException e) { Thread.currentThread().interrupt(); throw new CancellationException(); }
            });
            completed.submit(() -> {
                try (BufferedReader reader = reader("/capitals.txt")) {
                    while (true) {
                        Optional<String> country = queue.take(); String capital = next(reader);
                        if (country.isEmpty() && capital == null) return null;
                        if (country.isEmpty() || capital == null) throw new IllegalStateException("Количество стран и столиц не совпадает");
                        result.add(new CountryInfo(country.get(), capital));
                        readNext.release();
                    }
                } catch (IOException e) { throw new UncheckedIOException(e); }
                catch (InterruptedException e) { Thread.currentThread().interrupt(); throw new CancellationException(); }
            });
            completed.take().get(); completed.take().get(); return result;
        } finally { executor.shutdownNow(); executor.awaitTermination(2, TimeUnit.SECONDS); }
    }
    private static BufferedReader reader(String path) { return new BufferedReader(new InputStreamReader(Objects.requireNonNull(Main.class.getResourceAsStream(path)), StandardCharsets.UTF_8)); }
    private static String next(BufferedReader reader) throws IOException { String line; while ((line = reader.readLine()) != null) if (!line.isBlank()) return line.trim(); return null; }
}
