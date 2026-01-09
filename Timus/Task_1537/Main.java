package Timus.Task_1537;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long K = sc.nextLong();
        long P = sc.nextLong();

        // Молодой эндт знает 2 слова
        // Каждое следующее поколение энтов знает на 1 слово больше
        // Количество энтов, знающих ровно K слов = 2
        // (кроме случая K = 2, когда это только молодой эндт)

        long result;
        if (K == 2) {
            result = 1;
        } else if (K > 2) {
            result = 2;
        } else {
            result = 0;
        }

        result = result % P;
        System.out.println(result);
        sc.close();
    }
}
