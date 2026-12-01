import java.io.*;
import java.util.ArrayList;
import java.util.Collections;

public class Lab4 {
    private static final BufferedReader console = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) {
        try {
            while (true) {
                System.out.println("\nЛабораторна робота №4");
                System.out.println("1 — Завдання 1 (варіант 9)");
                System.out.println("2 — Завдання 2 (варіант 2)");
                System.out.println("0 — Вихід");
                String choice = readLine("Оберіть дію: ").trim();

                if (choice.equals("1")) {
                    runTask1();
                } else if (choice.equals("2")) {
                    runTask2();
                } else if (choice.equals("0")) {
                    System.out.println("Роботу завершено.");
                    break;
                } else {
                    System.out.println("Невірний вибір. Спробуйте ще раз.");
                }
            }
        } catch (IOException ex) {
            System.out.println("Помилка вводу-виводу: " + ex.getMessage());
        }
    }

    // --- СПІЛЬНІ МЕТОДИ (описані один раз для всіх завдань) ---

    private static String readLine(String prompt) throws IOException {
        System.out.print(prompt);
        return console.readLine();
    }

    private static BufferedReader openInputFile(String prompt) throws IOException {
        while (true) {
            String path = readLine(prompt).trim();
            File file = new File(path);
            if (file.exists() && file.isFile()) {
                return new BufferedReader(new FileReader(file));
            }
            System.out.println("Файл '" + path + "' не знайдено. Повторіть введення.");
        }
    }

    private static BufferedWriter openOutputFile(String prompt) throws IOException {
        while (true) {
            String path = readLine(prompt).trim();
            File file = new File(path);
            boolean append = false;

            if (!file.exists()) {
                String ans = readLine("Файл не існує. Створити його? (так/ні): ").trim().toLowerCase();
                if (!ans.equals("так") && !ans.equals("yes") && !ans.equals("y") && !ans.equals("+")) {
                    System.out.println("Введіть інший шлях до файлу.");
                    continue;
                }
            } else {
                String mode = readLine("Файл існує. Перезаписати (1) чи дозаписати в кінець (2)? ").trim();
                if (mode.equals("2")) {
                    append = true;
                }
            }

            return new BufferedWriter(new FileWriter(file, append));
        }
    }

    // ЗАВДАННЯ 1 (ВАРІАНТ 9)

    private static ArrayList<String> extractLatinWords(String line) {
        ArrayList<String> words = new ArrayList<>();
        for (String part : line.split("[^A-Za-z]+")) {
            if (!part.isEmpty()) {
                words.add(part.toLowerCase());
            }
        }
        return words;
    }

    private static void runTask1() throws IOException {
        BufferedReader reader1 = openInputFile("Введіть шлях до першого файлу (список слів): ");
        ArrayList<String> firstWords = new ArrayList<>();
        String line;
        while ((line = reader1.readLine()) != null) {
            for (String w : extractLatinWords(line)) {
                if (!firstWords.contains(w)) {
                    firstWords.add(w);
                }
            }
        }
        reader1.close();

        BufferedReader reader2 = openInputFile("Введіть шлях до другого файлу (текст): ");
        ArrayList<String> secondWords = new ArrayList<>();
        while ((line = reader2.readLine()) != null) {
            secondWords.addAll(extractLatinWords(line));
        }
        reader2.close();

        Collections.sort(secondWords);

        System.out.println("\nСлова з другого файлу, що зустрічаються більше 1 разу:");
        boolean hasDuplicates = false;
        int i = 0;
        while (i < secondWords.size()) {
            String current = secondWords.get(i);
            int count = 1;
            while (i + count < secondWords.size() && secondWords.get(i + count).equals(current)) {
                count++;
            }
            if (count > 1) {
                System.out.println(current + " — " + count);
                hasDuplicates = true;
            }
            i += count;
        }
        if (!hasDuplicates) {
            System.out.println("(таких слів немає)");
        }

        ArrayList<String> onlyInSecond = new ArrayList<>();
        for (String w : secondWords) {
            if (!firstWords.contains(w) && !onlyInSecond.contains(w)) {
                onlyInSecond.add(w);
            }
        }

        BufferedWriter writer = openOutputFile("\nВведіть шлях до вихідного файлу: ");
        for (String w : onlyInSecond) {
            writer.write(w);
            writer.newLine();
        }
        writer.flush();
        writer.close();

        System.out.println("Завдання 1 виконано.");
    }

    // ЗАВДАННЯ 2 (ВАРІАНТ 2)

    private static void runTask2() throws IOException {
        BufferedWriter writer = openOutputFile("Введіть шлях до вихідного файлу: ");
        System.out.println("Вводьте текст порядково. Для завершення натисніть Ctrl+Z та Enter:");

        String line;
        while ((line = console.readLine()) != null) {
            writer.write(line);
            writer.newLine();
        }

        writer.flush();
        writer.close();
        System.out.println("\nЗавдання 2 виконано. Запис у файл завершено.");
    }
}