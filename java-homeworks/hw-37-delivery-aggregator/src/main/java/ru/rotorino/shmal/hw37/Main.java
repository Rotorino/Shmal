package ru.rotorino.shmal.hw37;
import java.util.*;
import java.util.concurrent.*;
public class Main {
    public static DeliveryQuote calculateDelivery(String carrierName, double weightKg) throws InterruptedException {
        ThreadLocalRandom random = ThreadLocalRandom.current(); Thread.sleep(random.nextInt(300, 1601));
        if (random.nextDouble() < 0.25) throw new IllegalStateException("Carrier API unavailable");
        return new DeliveryQuote(carrierName, true, 100 + weightKg * 50 + random.nextInt(200), random.nextInt(1, 8), null);
    }
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        Map<String, Future<DeliveryQuote>> futures = new LinkedHashMap<>(); List<DeliveryQuote> quotes = new ArrayList<>();
        try {
            for (String carrier : List.of("FastExpress", "CityCourier", "PostBox", "CargoLine", "EcoDelivery")) futures.put(carrier, executor.submit(() -> calculateDelivery(carrier, 2.0)));
            for (Map.Entry<String, Future<DeliveryQuote>> entry : futures.entrySet()) {
                try { quotes.add(entry.getValue().get(1, TimeUnit.SECONDS)); }
                catch (TimeoutException e) { entry.getValue().cancel(true); quotes.add(failed(entry.getKey(), "таймаут")); }
                catch (ExecutionException e) { quotes.add(failed(entry.getKey(), e.getCause().toString())); }
                catch (InterruptedException e) { Thread.currentThread().interrupt(); entry.getValue().cancel(true); quotes.add(failed(entry.getKey(), "прервано")); }
            }
            quotes.forEach(System.out::println);
            quotes.stream().filter(DeliveryQuote::isAvailable).min(Comparator.comparingDouble(DeliveryQuote::getPrice)).ifPresentOrElse(q -> System.out.println("Самый дешёвый вариант: " + q), () -> System.out.println("Доступных предложений нет."));
        } finally {
            executor.shutdown();
            try { if (!executor.awaitTermination(2, TimeUnit.SECONDS)) executor.shutdownNow(); }
            catch (InterruptedException e) { executor.shutdownNow(); Thread.currentThread().interrupt(); }
        }
    }
    private static DeliveryQuote failed(String carrier, String message) { return new DeliveryQuote(carrier, false, 0, 0, message); }
}
