package ru.rotorino.shmal.hw28;
import java.util.*;
public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(Arrays.asList(5, 2, 8, 1, 9));
        numbers.sort(new Comparator<Integer>() { public int compare(Integer a, Integer b) { return Integer.compare(b, a); } });
        System.out.println(numbers);
    }
}
