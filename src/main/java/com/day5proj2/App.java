package com.day5proj2;
import java.util.List;
import java.util.Scanner;
import com.day5proj2.dao.BugDAO;
import com.day5proj2.models.Bug;
public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BugDAO bugDAO = new BugDAO();
        while (true) {
            System.out.println("\n===== ISSUE TRACKER =====");
            System.out.println("1. Add Bug");
            System.out.println("2. View All Bugs");
            System.out.println("3. Update Bug Status");
            System.out.println("4. Delete Bug");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:

                    System.out.print("Enter title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter description: ");
                    String desc = sc.nextLine();

                    System.out.print("Enter status: ");
                    String status = sc.nextLine();

                    Bug bug = new Bug(0, title, desc, status);

                    bugDAO.insertBug(bug);

                    break;

                case 2:

                    List<Bug> bugs = bugDAO.getAllBugs();

                    for (Bug b : bugs) {

                        System.out.println("\nID: " + b.getId());
                        System.out.println("Title: " + b.getTitle());
                        System.out.println("Description: " + b.getDescription());
                        System.out.println("Status: " + b.getStatus());
                    }

                    break;

                case 3:

                    System.out.print("Enter Bug ID: ");
                    int updateId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter New Status: ");
                    String newStatus = sc.nextLine();

                    bugDAO.updateBugStatus(updateId, newStatus);

                    break;

                case 4:

                    System.out.print("Enter Bug ID to Delete: ");
                    int deleteId = sc.nextInt();

                    bugDAO.deleteBug(deleteId);

                    break;

                case 5:

                    System.out.println("Exiting...");

                    sc.close();

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}