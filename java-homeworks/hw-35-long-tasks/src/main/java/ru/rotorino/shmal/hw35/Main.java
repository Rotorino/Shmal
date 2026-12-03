package ru.rotorino.shmal.hw35;
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Thread[] threads = {new Thread(new LongTask("Первая",3),"Поток-1"), new Thread(new LongTask("Вторая",6),"Поток-2"), new Thread(new LongTask("Третья",8),"Поток-3")};
        for (Thread thread : threads) thread.start();
        for (Thread thread : threads) { thread.join(2000); if (thread.isAlive()) { thread.interrupt(); thread.join(); } }
        System.out.println("Работа завершена.");
    }
}
