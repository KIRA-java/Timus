package Timus.Task_1535;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        // Для минимизации: жадный алгоритм
        ArrayList<Integer> minOrder = new ArrayList<>();
        minOrder.add(1);
        for (int i = 2; i <= N; i++) {
            minOrder.add(i);
        }
        Collections.sort(minOrder);
        minOrder.remove(0);
        minOrder.add(0, 1);

        // Для максимизации: обратный порядок
        ArrayList<Integer> maxOrder = new ArrayList<>();
        maxOrder.add(1);
        for (int i = N; i >= 2; i--) {
            maxOrder.add(i);
        }

        // Вывод
        for (int i = 0; i < minOrder.size(); i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(minOrder.get(i));
        }
        System.out.println();

        for (int i = 0; i < maxOrder.size(); i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(maxOrder.get(i));
        }
        System.out.println();

        sc.close();
    }
}
