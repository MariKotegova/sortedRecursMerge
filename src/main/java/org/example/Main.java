package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class Main {


    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(5, 2, 9, 1, 17, 8));
        System.out.println("До: " + list);
        mergeSort(list);
        System.out.println("После: " + list);
    }

    public static void mergeSort(List<Integer> list) {
        if (list.size() <= 1) {
            return; // Базовый случай
        }
        int mid = list.size() / 2;
        // Разделение списка
        List<Integer> left = new ArrayList<>(list.subList(0, mid));
        System.out.println(left);
        List<Integer> right = new ArrayList<>(list.subList(mid, list.size()));
        System.out.println(right);
        // Рекурсивный вызов
        mergeSort(left);
        mergeSort(right);
        // Слияние
        merge(list, left, right);
    }

    private static void merge(List<Integer> result,
                              List<Integer> left,
                              List<Integer> right) {
        int i = 0, j = 0, k = 0;
        // Сравнение элементов и слияние
        while (i < left.size() && j < right.size()) {
            if (left.get(i) <= right.get(j)) {
                result.set(k, left.get(i));
                i++;
                k++;
            } else {
                result.set(k, right.get(j));
                j++;
                k++;
            }
        }
        // Добавление оставшихся элементов
        while (i < left.size()) {
            result.set(k, left.get(i));
            i++;
            k++;
        }
        while (j < right.size()) {
            result.set(k, right.get(j));
            j++;
            k++;
        }
    }
}