import java.util.Scanner;

public class HabitTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] habits = new String[10];
        int[] streak = new int[10];

        int count = 0;

        while (true) {

            System.out.println("\n===== HABIT TRACKER =====");
            System.out.println("1. Add Habit");
            System.out.println("2. Mark Habit Completed");
            System.out.println("3. View Habits");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    if (count == habits.length) {
                        System.out.println("Habit List Full!");
                        break;
                    }

                    System.out.print("Enter Habit Name: ");
                    habits[count] = sc.nextLine();

                    streak[count] = 0;
                    count++;

                    System.out.println("Habit Added!");
                    break;

                case 2:

                    if (count == 0) {
                        System.out.println("No Habits Added.");
                        break;
                    }

                    for (int i = 0; i < count; i++) {
                        System.out.println((i + 1) + ". " + habits[i]);
                    }

                    System.out.print("Select Habit Number: ");
                    int index = sc.nextInt();

                    if (index >= 1 && index <= count) {
                        streak[index - 1]++;
                        System.out.println("Habit Completed!");
                        System.out.println("Current Streak: " + streak[index - 1] + " days");
                    } else {
                        System.out.println("Invalid Choice!");
                    }

                    break;

                case 3:

                    if (count == 0) {
                        System.out.println("No Habits Found!");
                    } else {

                        System.out.println("\n----- MY HABITS -----");

                        for (int i = 0; i < count; i++) {

                            System.out.println(
                                    habits[i] +
                                    " --> " +
                                    streak[i] +
                                    " Day Streak");
                        }
                    }

                    break;

                case 4:

                    System.out.println("Keep Building Good Habits!");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid Choice!");
            }

        }

    }

}