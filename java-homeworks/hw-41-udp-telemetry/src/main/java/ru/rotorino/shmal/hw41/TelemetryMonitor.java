package ru.rotorino.shmal.hw41;
import java.net.*;
import java.nio.charset.StandardCharsets;
public class TelemetryMonitor {
    public static void main(String[] args) throws Exception {
        int lastSeq = 0;
        try (DatagramSocket socket = new DatagramSocket(9877)) {
            socket.setSoTimeout(2000);
            while (true) {
                DatagramPacket packet = new DatagramPacket(new byte[1024], 1024);
                try { socket.receive(packet); } catch (SocketTimeoutException e) { break; }
                try {
                    String[] fields = new String(packet.getData(), packet.getOffset(), packet.getLength(), StandardCharsets.UTF_8).trim().split(";", -1);
                    if (fields.length != 3) throw new IllegalArgumentException("ожидаются три поля");
                    int seq = Integer.parseInt(fields[0]); double temp = Double.parseDouble(fields[1]); int load = Integer.parseInt(fields[2]);
                    if (seq <= lastSeq) { System.out.println("[STALE] " + seq); continue; }
                    if (seq > lastSeq + 1) System.out.println("Пропущено: " + (seq - lastSeq - 1));
                    lastSeq = seq; System.out.printf("%d: температура %.1f, нагрузка %d%%%n", seq, temp, load);
                } catch (IllegalArgumentException e) { System.err.println("Некорректный пакет: " + e.getMessage()); }
            }
        }
    }
}
