package ru.rotorino.shmal.hw30;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
public class Main {
    public static List<Integer> generate(int n, Supplier<Integer> supplier) {
        List<Integer> result = new ArrayList<>(); for (int i = 0; i < n; i++) result.add(supplier.get()); return result;
    }
    public static void main(String[] args) {
        MathOperation add = (a,b) -> a+b, multiply = (a,b) -> a*b, power = (a,b) -> (int) Math.pow(a,b);
        System.out.println(add.calculate(2,3)); System.out.println(multiply.calculate(2,3)); System.out.println(power.calculate(2,3));
        Consumer<User> greet = user -> { if (user.getAge() >= 18) System.out.println("Привет, " + user.getName() + "! Вам доступен полный функционал."); };
        List.of(new User("Алексей", 20), new User("Анна", 16)).forEach(greet);
        System.out.println(generate(10, () -> ThreadLocalRandom.current().nextInt(1,101)));
    }
}
