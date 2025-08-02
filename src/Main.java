//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println(" Задача 1 ");
        int[] expenses = {1025, 2500, 1569, 4679, 2379};
        int total = 0;
        for (int expense : expenses) {
            total += expense;
        }
        System.out.println("Сумма трат за месяц составила " + total + " рублей.");

        System.out.println(" Задача 2 ");
        int[] expensesA = {10658, 20579, 15678, 30453, 25567};
        int minExpense = expensesA[0];
        int maxExpense = expensesA[0];

        for (int expense : expensesA) {
            if (expense < minExpense) {
                minExpense = expense;
            }
            if (expense > maxExpense) {
                maxExpense = expense;
            }
        }

        System.out.println("Минимальная сумма трат за неделю составила " + minExpense + " рублей.");
        System.out.println("Максимальная сумма трат за неделю составила " + maxExpense + " рублей.");

        System.out.println(" Задача 3 ");
        int[] expensesB = {10245, 45678, 27489, 37568, 22989};
        total = 0;
        for (int expense : expensesB) {
            total += expense;
        }
        double average = (double) total / expensesB.length;
        System.out.println("Средняя сумма трат за месяц составила " + average + " рублей.");

        System.out.println("Задача  4");
        char[] reverseFullName = { 'n', 'a', 'v', 'I', ' ', 'v', 'o', 'n', 'a', 'v', 'I'};
        int left = 0;
        int right = reverseFullName.length - 1;

        while (left < right) {
            char temp = reverseFullName[left];
            reverseFullName[left] = reverseFullName[right];
            reverseFullName[right] = temp;
            left++;
            right--;
        }
        for (char c : reverseFullName) {
            System.out.print(c);
        }
    }
}





