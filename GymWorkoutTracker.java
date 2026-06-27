import java.io.*;
import java.util.*;

class Workout {
    String exercise;
    int sets;
    int reps;

    Workout(String exercise, int sets, int reps) {
        this.exercise = exercise;
        this.sets = sets;
        this.reps = reps;
    }

    public String toString() {
        return exercise + " - Sets: " + sets + ", Reps: " + reps;
    }
}

public class GymWorkoutTracker {

    static ArrayList<Workout> workouts = new ArrayList<>();

    public static void addWorkout(Scanner sc) {
        System.out.print("Enter exercise name: ");
        String exercise = sc.nextLine();

        int sets = 0;
        int reps = 0;

        try {
            System.out.print("Enter number of sets: ");
            sets = sc.nextInt();

            System.out.print("Enter number of reps: ");
            reps = sc.nextInt();
        } catch (Exception e) {
            System.out.println("Invalid input. Workout not added.");
            sc.nextLine();
            return;
        }

        sc.nextLine();

        workouts.add(new Workout(exercise, sets, reps));
        System.out.println("Workout added successfully!");
    }

    public static void viewWorkouts() {
        if (workouts.isEmpty()) {
            System.out.println("No workouts recorded.");
            return;
        }

        for (Workout w : workouts){
            System.out.println(w);
        }
    }

    public static void saveWorkouts() {
        try (PrintWriter pw = new PrintWriter("workouts.txt")) {

            for (Workout w : workouts) {
                pw.println(w.exercise + "," + w.sets + "," + w.reps);
            }

            System.out.println("Workouts saved to file.");

        } catch (Exception e) {
            System.out.println("Error saving file.");
        }
    }

    public static void loadWorkouts() {
        workouts.clear();

        try {
            File file = new File("workouts.txt");

            if (!file.exists()) {
                return;
            }

            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] data = line.split(",");

                if (data.length == 3) {
                    workouts.add(new Workout(
                            data[0],
                            Integer.parseInt(data[1]),
                            Integer.parseInt(data[2])
                    ));
                }
            }

            fileScanner.close();

        } catch (Exception e) {
            System.out.println("Error loading file.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        loadWorkouts();

        int choice = 0;

        do {
            System.out.println("\n=== Gym Workout Tracker ===");
            System.out.println("1. Add Workout");
            System.out.println("2. View Workouts");
            System.out.println("3. Save Workouts");
            System.out.println("4. Exit");

            try {
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid input.");
                sc.nextLine();
                continue;
            }

            switch (choice) {

                case 1:
                    addWorkout(sc);
                    break;

                case 2:
                    viewWorkouts();
                    break;

                case 3:
                    saveWorkouts();
                    break;

                case 4:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 4);

        sc.close();
    }
}
