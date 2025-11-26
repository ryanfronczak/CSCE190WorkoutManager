import java.io.IOException;
import java.util.Scanner;

//
//  Ryan Fronczak
//

public class WorkoutManager {
    
    static Scanner in;
    static Node head; 
    static int lastSort;
    
    
    private static class Node 
    {
        Workout data;
        Node next;
        
        Node(Workout data) 
        {
            this.data = data;
            this.next = null;
        }
    }
    
    public static void main(String[] args)
    {
        in = new Scanner(System.in);
        
        // initialize workouts list manually
        addWorkoutDirect(new Workout("Chest Shoulders Triceps", 1.5, 7, 8, 0));
        addWorkoutDirect(new Workout("Back Biceps", 1.25, 6, 7, 0));
        addWorkoutDirect(new Workout("Legs Abs Shoulders", 2.0, 8, 10, 1));
        addWorkoutDirect(new Workout("Chest Back", 1.75, 8, 9, 0));
        addWorkoutDirect(new Workout("Shoulders Arms", 1.0, 5, 6, 0));
        addWorkoutDirect(new Workout("Legs Arms", 1.5, 7, 8, 2));
        
        while (true)
        {
            printWorkouts();
            System.out.println("__________________________\n|Here are the menu options|");
            System.out.println("|1) Add a workout         |\n|2) Remove a workout      |\n|3) Edit a workout        |\n|4) Total hours           |\n|5) Sort the list         |\n|6) Exit                  |\n|_________________________|");
            int choice = in.nextInt();
            
            switch (choice)
            {
                case 1:
                addWorkout();
                break;
                
                case 2:
                removeWorkout();
                break;
                
                case 3:
                in.nextLine(); // FLUSH BUFFER
                editWorkout();
                break;
                
                case 4:
                totalHours();
                break;
                
                case 5:
                sortWorkouts();
                break;
                
                case 6:
                System.out.println("\nBye now");
                break;
                
                default:
                System.out.println("\nInvalid option! Try again!");
            }
            if (choice == 6)
            break;
        }
    }
    
    // helper to directly add initial workouts
    private static void addWorkoutDirect(Workout w)
    {
        Node newNode = new Node(w);
        if (head == null)
        {
            head = newNode;
        } else
        {
            Node curr = head;
            while (curr.next != null)
            curr = curr.next;
            curr.next = newNode;
        }
    }
    
    public static void addWorkout()
    {
        in.nextLine();
        System.out.println("\nEnter the focus of the workout: ");
        String focus = in.nextLine();
        System.out.println("Enter the number of hours: ");
        double hours = in.nextDouble();
        System.out.println("Enter the difficulty (out of 10): ");
        int difficulty = in.nextInt();
        System.out.println("Enter the number of exercises: ");
        int numberOfExercises = in.nextInt();
        System.out.println("Enter the number of partners: ");
        int numberOfPartners = in.nextInt();
        
        Workout newWorkout = new Workout(focus, hours, difficulty, numberOfExercises, numberOfPartners);
        
        addWorkoutDirect(newWorkout);
        
        switch (lastSort)
        {
            case 2:
            sortByHours();
            break;
            case 3:
            sortByDifficulty();
            break;
            case 4:
            sortByNumberOfExercises();
            break;
            case 5:
            sortByNumberOfPartners();
            break;
            default:
            sortByFocus();
            lastSort = 1;
        }
    }
    
    public static void editWorkout()
    {
        if (Workout.numberOfWorkouts == 0)
        {
            System.out.println("\nThe list is empty!");
            moveOn();
            return;
        }
        
        printIndexedList();
        
        System.out.println("Enter the number of the workout that you'd like to edit");
        int workoutNumber = in.nextInt() - 1;
        
        Node node = getNodeAt(workoutNumber);
        if (node == null)
        {
            System.out.println("Invalid workout number!");
            return;
        }
        
        System.out.println("\nWhat would you like to edit?\n1. Focus\n2. Hours\n3. Difficulty\n4. Number of exercises\n5. Number of partners");
        int choice = in.nextInt();
        
        if (choice == 1)
        {
            in.nextLine();
            System.out.println("\nWhat would you like to change it to?");
            node.data.setFocus(in.nextLine());
        } else if (choice == 2)
        {
            System.out.println("\nWhat would you like to change it to?");
            node.data.setHours(in.nextDouble());
        } else
        {
            System.out.println("\nWhat would you like to change it to?");
            int change = in.nextInt();
            switch (choice)
            {
                case 3:
                node.data.setDifficulty(change);
                break;
                case 4:
                node.data.setNumberOfExercises(change);
                break;
                case 5:
                node.data.setNumberOfPartners(change);
                break;
                default:
                System.out.println("\nInvalid option.");
            }
        }
    }
    
    public static void removeWorkout()
    {
        if (Workout.numberOfWorkouts == 0)
        {
            System.out.println("\nThe list is empty!");
            moveOn();
            return;
        }
        
        printIndexedList();
        
        System.out.println("Enter the number of the workout that you'd wish to remove");
        int workoutNumber = in.nextInt() - 1;
        
        if (workoutNumber < 0 || workoutNumber >= Workout.numberOfWorkouts)
        {
            System.out.println("Invalid index");
            return;
        }
        
        if (workoutNumber == 0)
        {
            head = head.next;
        } else
        {
            Node prev = getNodeAt(workoutNumber - 1);
            if (prev != null && prev.next != null)
            prev.next = prev.next.next;
        }
        
        Workout.removeWorkout();
        moveOn();
    }
    
    public static void sortWorkouts()
    {
        if (Workout.numberOfWorkouts == 0)
        {
            System.out.println("\nThe list is empty!");
            moveOn();
            return;
        }
        System.out.println("\nHow would you like the workouts sorted?\n1. Focus\n2. Hours\n3. Difficulty\n4. Number of exercises\n5. Number of partners");
        int response = in.nextInt();
        switch (response)
        {
            case 1:
            lastSort = 1;
            sortByFocus();
            break;
            case 2:
            lastSort = 2;
            sortByHours();
            break;
            case 3:
            lastSort = 3;
            sortByDifficulty();
            break;
            case 4:
            lastSort = 4;
            sortByNumberOfExercises();
            break;
            case 5:
            lastSort = 5;
            sortByNumberOfPartners();
            break;
            default:
            System.out.println("\nInvalid option");
        }
    }
    
    // Basic bubble sorts implemented using linked list traversal
    public static void sortByFocus()
    {
        for (int i = 0; i < Workout.numberOfWorkouts; i++)
        {
            Node curr = head;
            while (curr != null && curr.next != null) 
            {
                if (curr.data.focus.compareToIgnoreCase(curr.next.data.focus) > 0)
                {
                    swap(curr, curr.next);
                }
                curr = curr.next;
            }
        }
    }
    
    public static void sortByHours()
    {
        for (int i = 0; i < Workout.numberOfWorkouts; i++)
        {
            Node curr = head;
            while (curr != null && curr.next != null)
            {
                if (curr.data.hours > curr.next.data.hours)
                {
                    swap(curr, curr.next);
                }
                curr = curr.next;
            }
        }
    }
    
    public static void sortByDifficulty()
    {
        for (int i = 0; i < Workout.numberOfWorkouts; i++)
        {
            Node curr = head;
            while (curr != null && curr.next != null)
            {
                if (curr.data.difficulty > curr.next.data.difficulty)
                {
                    swap(curr, curr.next);
                }
                curr = curr.next;
            }
        }
    }
    
    public static void sortByNumberOfExercises() 
    
    {
        for (int i = 0; i < Workout.numberOfWorkouts; i++)
        {
            Node curr = head;
            while (curr != null && curr.next != null)
            {
                if (curr.data.numberOfExercises > curr.next.data.numberOfExercises)
                {
                    swap(curr, curr.next);
                }
                curr = curr.next;
            }
        }
    }
    
    public static void sortByNumberOfPartners() 
    {
        for (int i = 0; i < Workout.numberOfWorkouts; i++) 
        {
            Node curr = head;
            while (curr != null && curr.next != null) 
            {
                if (curr.data.numberOfPartners > curr.next.data.numberOfPartners)
                {
                    swap(curr, curr.next);
                }
                curr = curr.next;
            }
        }
    }
    
    private static void swap(Node a, Node b) //helper method to swap data of two nodes to get rid of repetitiev code
    {
        Workout temp = a.data;
        a.data = b.data;
        b.data = temp;
    }
    
    public static void totalHours() 
    {
        if (Workout.numberOfWorkouts == 0)
        {
            System.out.println("\nThe list is empty!");
            moveOn();
            return;
        }
        double total = 0;
        Node curr = head;
        while (curr != null) 
        {
            total += curr.data.hours;
            curr = curr.next;
        }
        System.out.println("\nThe total number of hours from your " + Workout.numberOfWorkouts + " workouts is " + String.format("%.2f", total) + " hours");
        moveOn();
    }
    
    private static Node getNodeAt(int index) //helper method to get node at specific index
    {
        Node curr = head;
        int i = 0;
        while (curr != null)
        {
            if (i == index)
            return curr;
            curr = curr.next;
            i++;
        }
        return null;
    }
    
    private static void printIndexedList() 
    {
        Node curr = head;
        int i = 1;
        while (curr != null)
        {
            System.out.println(i + ": " + curr.data);
            curr = curr.next;
            i++;
        }
    }
    
    public static void printWorkouts() 
    {
        System.out.println();
        Node curr = head;
        while (curr != null)
        {
            System.out.println(curr.data);
            curr = curr.next;
        }
        System.out.println("|--- Above are the current workouts in the list ---|");
    }
    
    public static void moveOn() 
    {
        System.out.println("Press Enter to continue...");
        try
        {
            System.in.read();
        } catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}

