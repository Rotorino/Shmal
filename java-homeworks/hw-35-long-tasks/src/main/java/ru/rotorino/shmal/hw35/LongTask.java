package ru.rotorino.shmal.hw35;
public class LongTask implements Runnable {
    private final String name; private final int steps;
    public LongTask(String name, int steps) { this.name = name; this.steps = steps; }
    public void run() {
        for (int i = 1; i <= steps; i++) {
            try { Thread.sleep(600); } catch (InterruptedException e) { Thread.currentThread().interrupt(); System.out.println(name + ": остановлена"); return; }
            System.out.println("[" + Thread.currentThread().getName() + "] " + name + ": шаг " + i + " из " + steps);
        }
    }
}
