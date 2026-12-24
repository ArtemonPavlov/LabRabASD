package LabRab6;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class ExternalSort {

    public static void sort(File input, File output) throws IOException {
        long count = NumberFiles.copyAndCount(input, output);
        NumberFiles.show("Исходные числа", output);
        if (count < 2) {
            return;
        }

        // A и B — два отдельных временных файла
        File a = File.createTempFile("sort_A_", ".txt");
        a.deleteOnExit();
        File b = File.createTempFile("sort_B_", ".txt");
        b.deleteOnExit();

        long size = 1;
        while (size < count) {
            System.out.println("\nДлина серии: " + size);
            split(output, a, b, size);
            NumberFiles.show("Файл A", a);
            NumberFiles.show("Файл B", b);

            merge(a, b, output, size);
            NumberFiles.show("После слияния", output);

            size *= 2;
        }
    }

    // Чередуем файлы после каждой серии из size чисел
    private static void split(File source, File a, File b, long size) throws IOException {
        try (Scanner in = new Scanner(source, "UTF-8");
             PrintWriter outA = new PrintWriter(a, "UTF-8");
             PrintWriter outB = new PrintWriter(b, "UTF-8")) {

            boolean writeToA = true;
            long written = 0;

            while (in.hasNextInt()) {
                int value = in.nextInt();
                if (writeToA) {
                    outA.println(value);
                } else {
                    outB.println(value);
                }

                written++;
                if (written == size) {
                    writeToA = !writeToA;
                    written = 0;
                }
            }

            NumberFiles.checkRead(in);
            NumberFiles.checkWrite(outA);
            NumberFiles.checkWrite(outB);
        }
    }

    // Сливаем по одной серии из A и B, пока не закончатся оба файла
    private static void merge(File a, File b, File output, long size) throws IOException {
        try (Scanner inA = new Scanner(a, "UTF-8");
             Scanner inB = new Scanner(b, "UTF-8");
             PrintWriter out = new PrintWriter(output, "UTF-8")) {

            while (inA.hasNextInt() || inB.hasNextInt()) {
                long usedA = 0;
                long usedB = 0;
                boolean hasA = inA.hasNextInt();
                boolean hasB = inB.hasNextInt();

                int x = 0;
                int y = 0;
                if (hasA) {
                    x = inA.nextInt();
                }
                if (hasB) {
                    y = inB.nextInt();
                }

                // Пока хотя бы в одной из двух текущих серий остались числа
                while (hasA || hasB) {
                    if (hasA && (!hasB || x <= y)) {
                        out.println(x);
                        usedA++;
                        hasA = usedA < size && inA.hasNextInt();
                        if (hasA) {
                            x = inA.nextInt();
                        }
                    } else {
                        out.println(y);
                        usedB++;
                        hasB = usedB < size && inB.hasNextInt();
                        if (hasB) {
                            y = inB.nextInt();
                        }
                    }
                }
            }

            NumberFiles.checkRead(inA);
            NumberFiles.checkRead(inB);
            NumberFiles.checkWrite(out);
        }
    }
}
