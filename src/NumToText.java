import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class NumToText {

    static String[] ones = {
            "", "бир", "эки", "үч", "төрт", "беш",
            "алты", "жети", "сегиз", "тогуз"
    };

    static String[] tens = {
            "", "он", "жыйырма", "отуз", "кырк", "элүү",
            "алтымыш", "жетимиш", "сексен", "токсон"
    };

    // 1
    public static void main(String[] args) {
        String inputFile = "tests/6thCheck/input_06.txt";
        String outputFile = "output.txt";

        if (args.length >= 2) {
            inputFile = args[0];
            outputFile = args[1];
        }

        ArrayList<String> lines = readLinesFromFile(inputFile);
        ArrayList<String> results = processLines(lines);
        writeLinesToFile(outputFile, results);

        System.out.println("Даяр! Натыйжа жазылды: " + outputFile);
    }

    // 2. чтение строк с файла
    public static ArrayList<String> readLinesFromFile(String fileName) {
        ArrayList<String> lines = new ArrayList<>();
        try {
            Scanner in = new Scanner(new File(fileName));
            while (in.hasNextLine()) {
                lines.add(in.nextLine());
            }
            in.close();
        } catch (FileNotFoundException e) {
            System.out.println("Файл табылган жок: " + fileName);
        }
        return lines;
    }

    // 3. Результат
    public static void writeLinesToFile(String fileName, ArrayList<String> lines) {
        try {
            PrintWriter writer = new PrintWriter(new File(fileName));
            for (String line : lines) {
                writer.println(line);
            }
            writer.close();
        } catch (FileNotFoundException e) {
            System.out.println("Файлды жазуу мүмкүн болгон жок: " + fileName);
        }
    }

    // 4. Обработка строк
    public static ArrayList<String> processLines(ArrayList<String> lines) {
        ArrayList<String> output = new ArrayList<>();
        for (String line : lines) {
            String trimmed = line.trim();
            if (!trimmed.isEmpty()) {
                output.add(convertSingleInput(trimmed));
            }
        }
        return output;
    }

    // 5. Проверка и перевод в текст
    public static String convertSingleInput(String rawText) {
        try {
            int number = Integer.parseInt(rawText);
            if (!isInRange(number)) {
                return rawText + " -> ката: сан 0дөн 1000000гө чейин болушу керек";
            }
            return rawText + " -> " + convertToKyrgyz(number);
        } catch (NumberFormatException e) {
            return rawText + " -> ката: туура эмес сан";
        }
    }

    // 6. Проверка 0 до 1000000
    public static boolean isInRange(int number) {
        return number >= 0 && number <= 1000000;
    }

    // 7. 0-1000000
    public static String convertToKyrgyz(int number) {
        if (number == 0) {
            return "нөл";
        }
        if (number == 1_000_000) {
            return "бир миллион";
        }

        String result = "";
        int thousands = number / 1000;
        int rest = number % 1000;

        if (thousands > 0) {
            result += convertThousands(thousands);
            if (rest > 0) {
                result += " ";
            }
        }
        if (rest > 0) {
            result += convertHundredsPart(rest);
        }

        return result.trim();
    }

    // 8. тысячи
    public static String convertThousands(int thousands) {
        return convertHundredsPart(thousands) + " миң";
    }

    // 9. 1 до 999
    public static String convertHundredsPart(int num) {
        String text = "";
        int hundreds = num / 100;
        int twoDigits = num % 100;

        if (hundreds > 0) {
            text += ones[hundreds] + " жүз";
            if (twoDigits > 0) {
                text += " ";
            }
        }
        if (twoDigits > 0) {
            text += convertTwoDigits(twoDigits);
        }
        return text;
    }

    // 10. 1 до 99
    public static String convertTwoDigits(int num) {
        int tenPart = num / 10;
        int onePart = num % 10;

        String result = "";
        if (tenPart > 0) {
            result += tens[tenPart];
        }
        if (onePart > 0) {
            if (!result.isEmpty()) {
                result += " ";
            }
            result += ones[onePart];
        }
        return result;
    }
}