import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Калькулятор запущен! Введите выражение:");

        String input = scanner.nextLine();

        try {
            String result = Calculator.calculate(input);
            System.out.println(result);                  /
        } catch (Exception e) {
            System.out.println("throws Exception");
        }
    }
}

class Calculator {

    public static String calculate(String input) throws Exception {

        String[] parts = input.split(" ");


        if (parts.length != 3) {
            throw new Exception();
        }

        String left = parts[0];
        String op = parts[1];
        String right = parts[2];


        boolean leftIsRoman = Roman.isRoman(left);
        boolean rightIsRoman = Roman.isRoman(right);


        if (leftIsRoman != rightIsRoman) {
            throw new Exception();
        }

        int a;
        int b;

        if (leftIsRoman) {

            a = Roman.toArabic(left);
            b = Roman.toArabic(right);
        } else {

            try {
                a = Integer.parseInt(left);
                b = Integer.parseInt(right);
            } catch (NumberFormatException nfe) {
                throw new Exception();
            }
        }


        if (a < 1 || a > 10 || b < 1 || b > 10) {
            throw new Exception();
        }


        int result;
        if (op.equals("+")) {
            result = a + b;
        } else if (op.equals("-")) {
            result = a - b;
        } else if (op.equals("*")) {
            result = a * b;
        } else if (op.equals("/")) {
            result = a / b;
        } else {
            throw new Exception();
        }


        if (leftIsRoman) {

            if (result < 1) {
                throw new Exception();
            }

            return Roman.toRoman(result);
        } else {

            return String.valueOf(result);
        }
    }
}

class Roman {

    // Разрешённые римские ЧИСЛА ДЛЯ ВВОДА (строго I..X)
    private static final String[] ROMAN_1_TO_10 = {
            "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X"//ЭТО МНЕ ПОЛНОСТЬЮ НАПИСАЛ ГПТ
    };
    // Их арабские значения (индексы соответствуют)
    private static final int[] ARABIC_1_TO_10 = {
            1, 2, 3, 4, 5, 6, 7, 8, 9, 10
    };

    // Проверка: строка — одно из "I".."X"?
    public static boolean isRoman(String s) {
        for (String r : ROMAN_1_TO_10) {
            if (r.equals(s)) {
                return true;
            }
        }
        return false;
    }

    // Перевод римского в арабское. Разрешены ТОЛЬКО I..X.
    public static int toArabic(String r) throws Exception {
        for (int i = 0; i < ROMAN_1_TO_10.length; i++) {
            if (ROMAN_1_TO_10[i].equals(r)) {
                return ARABIC_1_TO_10[i];
            }
        }
        // Если пришло не I..X — по ТЗ бросаем исключение
        throw new Exception();
    }

    // Перевод арабского (только 1..100) в римское: от 1 до "C".
    public static String toRoman(int number) throws Exception {
        // Защита по ТЗ: только положительные римские результаты и максимум 100
        if (number < 1 || number > 100) {
            throw new Exception();
        }

               if (number == 100) {
            return "C";
        }


        String result = "";


        if (number >= 90) {
            result += "XC";
            number = number - 90;
        } else if (number >= 50) {
            result += "L";
            number = number - 50;
            while (number >= 10) {
                result += "X";
                number = number - 10;
            }
        } else if (number >= 40) {
            result += "XL";
            number = number - 40;
        } else {
            while (number >= 10) {
                result += "X";
                number = number - 10;
            }
        }


        if (number == 9) {
            result += "IX";
            number = 0;
        } else if (number >= 5) {
            result += "V";
            int count = number - 5;
            for (int i = 0; i < count; i++) {
                result += "I";
            }
            number = 0;
        } else if (number == 4) {
            result += "IV";
            number = 0;
        } else if (number >= 1) {
            for (int i = 0; i < number; i++) {
                result += "I";
            }
            number = 0;
        }

        return result;
    }
}

// Мне очень стыдно, он на 80% написан ГПТ
// Есть понятные для меня вещи, есть которые я еще на Джавараш не дошла



