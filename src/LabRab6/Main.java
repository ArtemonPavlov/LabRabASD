package LabRab6;

import java.io.File;
import java.io.IOException;

// Вариант 15. Реализовать внешнюю сортировку.

public class Main {

    public static void main(String[] args) {

        File input = new File("input.txt");
        File output = new File("result.txt");

        if (!input.isFile()) {
            System.out.println(
                    "Помести файл с числами по адресу " + input.getAbsolutePath()
            );
            return;
        }

        try {
            ExternalSort.sort(input, output);
            System.out.println(
                    "Готово. Результат в " + output.getAbsolutePath()
            );

        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}