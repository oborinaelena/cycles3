import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите размер массива: ");
        int size = scanner.nextInt();

        double[] arr = new double[size];
        System.out.println("Введите элементы массива (вещественное число):");
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextDouble();
        }

        double sum = 0;
        for (double value : arr) {
            sum += value;
        }
        double average = sum / size;

        System.out.println("Массив, где каждый элемент умножен на среднее арифметическое суммы всех элементов:");
        for (int i = 0; i < size; i++) {
            double multipliedValue = arr[i] * average;
            System.out.println(multipliedValue);
        }

        scanner.close();
    }
}