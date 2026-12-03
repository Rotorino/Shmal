package ru.rotorino.shmal.hw22;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in, java.nio.charset.StandardCharsets.UTF_8)) {
            System.out.print("Введите год рождения: ");
            int age = 2026 - scanner.nextInt();
            System.out.println("Вам " + age + " лет.");
            System.out.println(age >= 18 ? "Вы совершеннолетний." : "Вы еще несовершеннолетний.");
        }
    }
}
