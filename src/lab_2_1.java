public class lab_2_1 {
    public static void main(String[] args) {
        // Завдання 1: Ділення та залишок
        int a = 25;
        int b = 4;
        System.out.println("--- Завдання 1 ---");
        System.out.println("Результат ділення: " + (a / b));
        System.out.println("Залишок від ділення: " + (a % b));

        // Завдання 2: Сума цифр двозначного числа
        int number = 45;
        int sum = (number / 10) + (number % 10);
        System.out.println("\n--- Завдання 2 ---");
        System.out.println("Сума цифр числа " + number + " дорівнює: " + sum);

        // Завдання 3: Округлення числа double до найближчого цілого
        double c = 5.7;
        int rounded = (int) Math.round(c);
        System.out.println("\n--- Завдання 3 ---");
        System.out.println("Округлене число " + c + " дорівнює: " + rounded);
    }
}