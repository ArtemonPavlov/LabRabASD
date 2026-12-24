package LabRab5;

public class HashTable {

    private BinarySearchTree[] table;
    private int count;

    public HashTable() {
        table = createTable(13);
        count = 0;
    }

    private BinarySearchTree[] createTable(int size) {
        BinarySearchTree[] trees = new BinarySearchTree[size];
        for (int i = 0; i < size; i++) {
            trees[i] = new BinarySearchTree();
        }

        return trees;
    }

    public int getSize() {
        return table.length;
    }

    public int getCount() {
        return count;
    }

    // Хэш-функция
    public int hash(String key) {
        long h = 0;
        for (int i = 0; i < key.length(); i++) {
            h = (h * 21 + key.charAt(i)) % table.length;
        }

        return (int) h;
    }

    // Вставка
    public boolean insert(String key) {
        int index = hash(key);
        if (!table[index].insert(key)) {
            return false;
        }
        count++;
        if (count * 4L > table.length * 3L) {
            rehash();
        }

        return true;
    }

    // Поиск
    public boolean search(String key) {
        int index = hash(key);
        return table[index].search(key);
    }

    // Удаление
    public boolean delete(String key) {
        int index = hash(key);
        if (!table[index].delete(key)) {
            return false;
        }
        count--;

        return true;
    }

    // Вывод таблицы
    public void printTable() {
        System.out.println("Ячеек: " + table.length + ". Адресов: " + count);

        for (int i = 0; i < table.length; i++) {
            System.out.print("[" + i + "] ");
            table[i].print();
        }
    }

    // Рехэширование
    public void rehash() {
        BinarySearchTree[] oldTable = table;
        int newSize = oldTable.length * 2 + 1;
        while (!isPrime(newSize)) {
            newSize += 2;
        }
        table = createTable(newSize);
        for (int i = 0; i < oldTable.length; i++) {
            moveNodes(oldTable[i].root);
        }
    }

    // Перенос узлов
    private void moveNodes(TreeNode node) {
        if (node == null) {
            return;
        }
        int index = hash(node.key);
        table[index].insert(node.key);
        moveNodes(node.left);
        moveNodes(node.right);
    }

    // Проверка числа на простоту
    private boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        for (int d = 2; d <= number / d; d++) {
            if (number % d == 0) {
                return false;
            }
        }

        return true;
    }
}