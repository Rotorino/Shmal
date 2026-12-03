package ru.rotorino.shmal.hw23;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in, java.nio.charset.StandardCharsets.UTF_8)) {
            System.out.print("Введите число от 1 до 10: ");
            int number = scanner.nextInt();
            for (int i = 1; i <= 10; i++) System.out.println(number + " x " + i + " = " + number * i);
        }
    }
}
