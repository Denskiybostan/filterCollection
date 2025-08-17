package org.example;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Integer[] numbers = {1, 2, 3, 4};
        Filter<Integer> multiplyByTwo = x -> x * 2;
        Integer[] result = filter(numbers, multiplyByTwo);
        System.out.println("Исходный" + Arrays.toString(numbers));
        System.out.println("Результат" + Arrays.toString(result));
        System.out.println(numbers == result);
    }
    public static <T> T[] filter(T[] input, Filter<T> filter) {
        @SuppressWarnings("unchecked")
        T[] result = (T[]) java.lang.reflect.Array.newInstance(
                input.getClass().getComponentType(), input.length
        );
        for (int i = 0; i < input.length; i++) {
            result[i] = filter.apply(input[i]);
        }

        return result;
    }

}