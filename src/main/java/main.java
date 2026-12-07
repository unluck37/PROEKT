public class main {
    public static void main(String[] args) {
        printThreeWords();
        checkSumSign();
        printColor();
        compareNumbers();
        System.out.println(isSumInRange(5, 10));
        printPositiveOrNegative(-5);
        System.out.println(isNegative(-10));
        printStringMultipleTimes("Привет!", 3);
        System.out.println((isLeapYer(2024)));
        int[] array = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        invertArray(array);
        System.out.println(java.util.Arrays.toString(array));
        int[] numbers = createNumberArray();
        System.out.println(java.util.Arrays.toString(numbers));
        int[] array2 = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        multiplyNumbers(array2);
        System.out.println(java.util.Arrays.toString(array2));
        int[][] matrix = createDiagonalArray(5);

        for (int i = 0; i < matrix.length; i++) {
            System.out.println(java.util.Arrays.toString(matrix[i]));
        }
        int[] result = createArray(5, 7);

        System.out.println(java.util.Arrays.toString(result));
    }

    // Задание 1
    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    // Задание 2
    public static void checkSumSign() {
        int a = 10;
        int b = -5;

        if (a + b >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }

    // Задание 3
    private static void printColor() {
        int value = 50;

        if (value <= 0) {
            System.out.println("Красный");
        } else if (value <= 100) {
            System.out.println("Желтый");
        } else {
            System.out.println("Зеленый");
        }
    }

    // Задание 4
    private static void compareNumbers() {
        int a = 10;
        int b = 5;

        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");
        }
    }

    // Задание 5
    private static boolean isSumInRange(int a, int b) {

        int sum = a + b;

        return sum >= 10 && sum <= 20;
    }

    // Задание 6
    private static void printPositiveOrNegative(int number) {
        if (number < 0) {
            System.out.println("Число положительное");
        } else {
            System.out.println("Число отрицательное");
        }
    }

    // Задание 7
    private static boolean isNegative(int number) {
        return number < 0;
    }

    // Задание 8
    private static void printStringMultipleTimes(String text, int count) {
        for (int i = 0; i < count; i++) {
            System.out.println(text);
        }
    }

    // Задание 9
    public static boolean isLeapYer(int year) {
        if (year % 400 == 0) {
            return true;
        } else if (year % 100 == 0) {
            return false;
        } else if (year % 4 == 0) {
            return true;
        } else {
            return false;
        }
    }
    // Задание 10
    public static void invertArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == 0) {
                array[i] = 1;
            } else {
                array[i] = 0;
            }
        }
    }
    // Заданние 11
    public static int[] createNumberArray() {
        int[] array = new int[100];
        for (int i = 0; i < array.length; i++) {
            array[i] = i + 1;
        }
        return array;
    }
    // Задание 12
    public static void multiplyNumbers(int[] array) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] < 6) {
                array[i] = array[i] * 2;
            }
        }
    }
    // Задание 13
    public static int[][] createDiagonalArray(int size) {

        int[][] array = new int[size][size];

        for (int i = 0; i < size; i++) {

            array[i][i] = 1;

            array[i][size - 1 - i] = 1;

        }

        return array;

    }
    // Задание 14
    public static int[] createArray(int len, int initialValue) {

        int[] array = new int[len];

        for (int i = 0; i < array.length; i++) {

            array[i] = initialValue;

        }

        return array;

    }
}
