package LabRab5;

import java.util.Scanner;

// Реализовать алгоритмы поиска, вставки, удаления элементов таблицы и распечатки таблицы
// и метод рехэширования таблицы при увеличении размера данных.
// (Адрес Компании, Функции работы со строковыми ключами, Использование бинарных деревьев)

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        HashTable table = new HashTable();

        System.out.println("Пример адреса: Россия, Нижний Новгород, Минина, 15");

        while (true) {

            System.out.println();
            System.out.println("1. Добавить адрес");
            System.out.println("2. Найти адрес");
            System.out.println("3. Удалить адрес");
            System.out.println("4. Показать таблицу");
            System.out.println("5. Увеличить таблицу и пересчитать индексы");
            System.out.println("0. Выйти");
            System.out.print("Выберите пункт: ");

            if (!input.hasNextLine()) {
                break;
            }

            String command = input.nextLine();

            if (command.length() != 1) {
                System.out.println("Введите одну цифру от 0 до 5.");
                continue;
            }

            char action = command.charAt(0);

            if (action == '0') {
                break;
            }

            if (action == '4') {
                table.printTable();
                continue;
            }

            if (action == '5') {
                int oldSize = table.getSize();
                table.rehash();
                System.out.println("Размер таблицы: " + oldSize + " -> " + table.getSize());

                continue;
            }

            if (action < '1' || action > '3') {
                System.out.println("Нет такого пункта.");
                continue;
            }

            System.out.print("Введите адрес (страна, город, улица, дом): ");

            if (!input.hasNextLine()) {
                break;
            }

            String key = input.nextLine();

            if (!validAddress(key)) {
                System.out.println(
                        "Введите четыре непустых поля через запятую."
                );
                continue;
            }

            // Вставка
            if (action == '1') {
                int oldSize = table.getSize();
                if (table.insert(key)) {
                    if (oldSize != table.getSize()) {
                        System.out.println(
                                "Автоматическое расширение: " + oldSize + " -> " + table.getSize()
                        );
                    }

                    System.out.println(
                            "Адрес добавлен в ячейку " + table.hash(key)
                    );

                } else {
                    System.out.println("Такой адрес уже есть.");
                }
            }

            // Поиск
            else if (action == '2') {
                if (table.search(key)) {
                    System.out.println(
                            "Адрес найден в ячейке " + table.hash(key)
                    );
                } else {
                    System.out.println("Адрес не найден.");
                }
            }

            // Удаление
            else {
                if (table.delete(key)) {
                    System.out.println("Адрес удалён.");
                } else {
                    System.out.println("Адрес не найден.");
                }
            }
        }

        input.close();
    }

    // Проверка правильности введённого адреса
    private static boolean validAddress(String key) {

        int commas = 0;
        boolean hasText = false;

        for (int i = 0; i < key.length(); i++) {
            char c = key.charAt(i);
            if (c == ',') {
                if (!hasText) {
                    return false;
                }
                commas++;
                hasText = false;
            } else if (c != ' ' && c != '\t') {
                hasText = true;
            }
        }

        return commas == 3 && hasText;
    }
}
