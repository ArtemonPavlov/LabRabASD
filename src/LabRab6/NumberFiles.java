package LabRab6;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class NumberFiles {

    public static long copyAndCount(File input, File output) throws IOException {
        long count = 0;

        try (Scanner in = new Scanner(input, "UTF-8");
             PrintWriter out = new PrintWriter(output, "UTF-8")) {

            while (in.hasNext()) {

                if (!in.hasNextInt()) {
                    throw new IOException(
                            "Ожидалось целое число в позиции " + (count + 1)
                    );
                }

                out.println(in.nextInt());
                count++;
            }

            checkRead(in);
            checkWrite(out);
        }
        return count;
    }


    public static void show(String title, File file) throws IOException {
        System.out.print(title + ": ");

        try (Scanner in = new Scanner(file, "UTF-8")) {
            int shown = 0;

            while (shown < 24 && in.hasNextInt()) {
                System.out.print(in.nextInt() + " ");
                shown++;
            }

            if (in.hasNext()) {
                System.out.print("...");
            }

            if (shown == 0) {
                System.out.print("(пусто)");
            }
            checkRead(in);
        }

        System.out.println();
    }


    public static void checkRead(Scanner in)
            throws IOException {

        if (in.ioException() != null) {
            throw in.ioException();
        }
    }


    public static void checkWrite(PrintWriter out) throws IOException {
        if (out.checkError()) {
            throw new IOException("Не удалось записать файл.");
        }
    }
}