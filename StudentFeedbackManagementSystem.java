import java.io.*;
import java.util.*;

/* ---------- ADMIN CLASS ---------- */
class Admin {
    static final String USERNAME = "feedback";
    static final String PASSWORD = "feedbacklogin";
}

/* ---------- FEEDBACK CLASS ---------- */
class Feedback implements Serializable {
    int rollNo;
    String studentClass;     // Stores class name (FY BSc CS, SY IT, TY-A)
    String studentName;
    String subject;
    int rating;              // Rating from 1 to 5
    String comments;

    void display() {
        System.out.println("----------------------------------------");
        System.out.println("Roll No   : " + rollNo);
        System.out.println("Name      : " + studentName);
        System.out.println("Class     : " + studentClass);
        System.out.println("Subject   : " + subject);
        System.out.println("Rating    : " + rating + " / 5");
        System.out.println("Comments  : " + comments);
        System.out.println("----------------------------------------");
    }
}

/* ---------- MAIN CLASS ---------- */
public class StudentFeedbackManagementSystem {

    static final String FILE_NAME = "feedback.dat";
    static Scanner sc = new Scanner(System.in);
    static ArrayList<Feedback> feedbackList = new ArrayList<>();

    public static void main(String[] args) {

        if (!adminLogin()) return;
        loadData();

        while (true) {
            System.out.println("\n===== FEEDBACK MENU =====");
            System.out.println("1. Add Feedback");
            System.out.println("2. View Feedback by Roll No");
            System.out.println("3. Modify Feedback");
            System.out.println("4. Search Feedback by Student Name");
            System.out.println("5. Class-wise Feedback List");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addFeedback();
                case 2 -> viewFeedback();
                case 3 -> modifyFeedback();
                case 4 -> searchByName();
                case 5 -> classWiseList();
                case 6 -> {
                    saveData();
                    System.out.println("Data saved. Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    /* ---------- ADMIN LOGIN ---------- */
    static boolean adminLogin() {
        System.out.print("Admin Username: ");
        String u = sc.next();
        System.out.print("Admin Password: ");
        String p = sc.next();

        if (u.equals(Admin.USERNAME) && p.equals(Admin.PASSWORD)) {
            System.out.println("Login successful.");
            return true;
        }
        System.out.println("Invalid login.");
        return false;
    }

    /* ---------- ADD FEEDBACK ---------- */
    static void addFeedback() {
        Feedback f = new Feedback();

        System.out.print("Roll No: ");
        f.rollNo = sc.nextInt();
        sc.nextLine();

        for (Feedback fb : feedbackList) {
            if (fb.rollNo == f.rollNo) {
                System.out.println("Feedback already exists for this roll no.");
                return;
            }
        }

        System.out.print("Student Name: ");
        f.studentName = sc.nextLine();

        System.out.print("Class (FY BSc CS / SY IT / TY-A): ");
        f.studentClass = sc.nextLine();

        System.out.print("Subject: ");
        f.subject = sc.nextLine();

        System.out.print("Rating (1-5): ");
        f.rating = sc.nextInt();
        sc.nextLine();

        System.out.print("Comments: ");
        f.comments = sc.nextLine();

        feedbackList.add(f);
        System.out.println("Feedback added successfully.");
    }

    /* ---------- VIEW FEEDBACK ---------- */
    static void viewFeedback() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        for (Feedback f : feedbackList) {
            if (f.rollNo == roll) {
                f.display();
                return;
            }
        }
        System.out.println("Feedback not found.");
    }

    /* ---------- MODIFY FEEDBACK ---------- */
    static void modifyFeedback() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine();

        for (Feedback f : feedbackList) {
            if (f.rollNo == roll) {
                while (true) {
                    System.out.println("\n--- MODIFY MENU ---");
                    System.out.println("1. Change Subject");
                    System.out.println("2. Change Rating");
                    System.out.println("3. Change Comments");
                    System.out.println("4. Back");
                    System.out.print("Choose option: ");

                    int ch = sc.nextInt();
                    sc.nextLine();

                    switch (ch) {
                        case 1 -> {
                            System.out.print("New Subject: ");
                            f.subject = sc.nextLine();
                        }
                        case 2 -> {
                            System.out.print("New Rating (1-5): ");
                            f.rating = sc.nextInt();
                            sc.nextLine();
                        }
                        case 3 -> {
                            System.out.print("New Comments: ");
                            f.comments = sc.nextLine();
                        }
                        case 4 -> {
                            return;
                        }
                        default -> System.out.println("Invalid option.");
                    }
                }
            }
        }
        System.out.println("Feedback not found.");
    }

    /* ---------- SEARCH BY NAME ---------- */
    static void searchByName() {
        sc.nextLine();
        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        boolean found = false;
        for (Feedback f : feedbackList) {
            if (f.studentName.equalsIgnoreCase(name)) {
                f.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No feedback found.");
        }
    }

    /* ---------- CLASS-WISE LIST ---------- */
    static void classWiseList() {
        sc.nextLine();
        System.out.print("Enter Class: ");
        String cls = sc.nextLine();

        boolean found = false;
        System.out.println("\nROLL NO  NAME                SUBJECT        RATING");
        System.out.println("--------------------------------------------------");

        for (Feedback f : feedbackList) {
            if (f.studentClass.equalsIgnoreCase(cls)) {
                System.out.printf("%-8d %-20s %-14s %d/5\n",
                        f.rollNo, f.studentName, f.subject, f.rating);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No records found for this class.");
        }
    }

    /* ---------- SAVE DATA ---------- */
    static void saveData() {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(feedbackList);
        } catch (Exception e) {
            System.out.println("Error saving data.");
        }
    }

    /* ---------- LOAD DATA ---------- */
    static void loadData() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            feedbackList = (ArrayList<Feedback>) ois.readObject();
            System.out.println("Previous feedback data loaded.");
        } catch (Exception e) {
            System.out.println("No previous data found.");
        }
    }
}
