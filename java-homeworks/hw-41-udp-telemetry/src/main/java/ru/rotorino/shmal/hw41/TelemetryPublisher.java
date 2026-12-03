package ru.rotorino.shmal.hw41;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.concurrent.*;
public class TelemetryPublisher {
    public static void main(String[] args) throws Exception {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);
        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress address = InetAddress.getByName("127.0.0.1");
            try {
                for (int seq = 1; seq <= 15; seq++) {
                    ThreadLocalRandom random = ThreadLocalRandom.current();
                    String payload = String.format(Locale.ROOT, "%d;%.1f;%d", seq, random.nextDouble(20, 80), random.nextInt(101));
                    byte[] data = payload.getBytes(StandardCharsets.UTF_8);
                    long delay = (seq - 1L) * 150 + (random.nextDouble() < 0.25 ? 300 : 0);
                    scheduler.schedule(() -> { try { socket.send(new DatagramPacket(data, data.length, address, 9877)); } catch (Exception e) { System.err.println("Ошибка отправки: " + e.getMessage()); } }, delay, TimeUnit.MILLISECONDS);
                }
            } finally {
                scheduler.shutdown();
                try { if (!scheduler.awaitTermination(10, TimeUnit.SECONDS)) scheduler.shutdownNow(); }
                catch (InterruptedException e) { scheduler.shutdownNow(); Thread.currentThread().interrupt(); }
            }
        }
    }
}
