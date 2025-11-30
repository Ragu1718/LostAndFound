import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class LostFoundApp {

    private static Scanner sc = new Scanner(System.in);

    private static UserDAO userDAO = new UserDAO();
    private static LostItemDAO lostItemDAO = new LostItemDAO();
    private static FoundItemDAO foundItemDAO = new FoundItemDAO();
    private static MatchDAO matchDAO = new MatchDAO();

    public static void main(String[] args) {

        int choice;
        do {
            printMenu();
            System.out.print("Enter your choice: ");
            choice = getIntInput();

            switch (choice) {
                case 1:
                    registerUser();
                    break;
                case 2:
                    addLostItem();
                    break;
                case 3:
                    addFoundItem();
                    break;
                case 4:
                    autoMatchItems();
                    break;
                case 5:
                    viewLostItems();
                    break;
                case 6:
                    viewFoundItems();
                    break;
                case 7:
                    viewMatchRecords();
                    break;
                case 8:
                    markMatchReturned();
                    break;
                case 0:
                    System.out.println("Exiting application... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            System.out.println();

        } while (choice != 0);

        sc.close();
    }

    private static void printMenu() {
        System.out.println("============================================");
        System.out.println(" SMART LOST & FOUND RECORD MANAGEMENT SYSTEM");
        System.out.println("============================================");
        System.out.println("1. Register User");
        System.out.println("2. Add Lost Item");
        System.out.println("3. Add Found Item");
        System.out.println("4. Auto-Match Lost & Found Items");
        System.out.println("5. View Lost Items");
        System.out.println("6. View Found Items");
        System.out.println("7. View Match Records");
        System.out.println("8. Mark Match as RETURNED");
        System.out.println("0. Exit");
        System.out.println("============================================");
    }

    private static int getIntInput() {
        while (true) {
            try {
                String s = sc.nextLine();
                return Integer.parseInt(s.trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    // ---------- 1. Register User ----------

    private static void registerUser() {
        System.out.println("---- Register User ----");

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Mobile No: ");
        String mobile = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        User user = new User(name, mobile, email);
        int id = userDAO.addUser(user);
        if (id != -1) {
            System.out.println("User registered successfully! User ID: " + id);
        } else {
            System.out.println("Failed to register user.");
        }
    }

    // ---------- 2. Add Lost Item ----------

    private static void addLostItem() {
        System.out.println("---- Add Lost Item ----");

        System.out.print("Do you know your User ID? (y/n): ");
        String ans = sc.nextLine().trim().toLowerCase();

        int userId = 0;
        if (ans.equals("y")) {
            System.out.print("Enter User ID: ");
            userId = getIntInput();
            User u = userDAO.getUserById(userId);
            if (u == null) {
                System.out.println("No user found with that ID. Setting user as null.");
                userId = 0;
            } else {
                System.out.println("User: " + u);
            }
        }

        System.out.print("Item Name: ");
        String itemName = sc.nextLine();

        System.out.print("Category: ");
        String category = sc.nextLine();

        System.out.print("Description: ");
        String description = sc.nextLine();

        System.out.print("Lost Place: ");
        String lostPlace = sc.nextLine();

        System.out.print("Lost Date (yyyy-mm-dd): ");
        String dateStr = sc.nextLine();
        Date lostDate;
        try {
            lostDate = Date.valueOf(dateStr);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid date format. Using today's date.");
            lostDate = new Date(System.currentTimeMillis());
        }

        LostItem item = new LostItem(userId, itemName, category, description,
                                     lostPlace, lostDate, "OPEN");
        int id = lostItemDAO.addLostItem(item);
        if (id != -1) {
            System.out.println("Lost item recorded successfully! Lost ID: " + id);
        } else {
            System.out.println("Failed to add lost item.");
        }
    }

    // ---------- 3. Add Found Item ----------

    private static void addFoundItem() {
        System.out.println("---- Add Found Item ----");

        System.out.print("Finder Name: ");
        String finderName = sc.nextLine();

        System.out.print("Finder Contact No: ");
        String contact = sc.nextLine();

        System.out.print("Item Name: ");
        String itemName = sc.nextLine();

        System.out.print("Category: ");
        String category = sc.nextLine();

        System.out.print("Description: ");
        String description = sc.nextLine();

        System.out.print("Found Place: ");
        String foundPlace = sc.nextLine();

        System.out.print("Found Date (yyyy-mm-dd): ");
        String dateStr = sc.nextLine();
        Date foundDate;
        try {
            foundDate = Date.valueOf(dateStr);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid date format. Using today's date.");
            foundDate = new Date(System.currentTimeMillis());
        }

        FoundItem item = new FoundItem(finderName, contact, itemName, category,
                                       description, foundPlace, foundDate, "OPEN");

        int id = foundItemDAO.addFoundItem(item);
        if (id != -1) {
            System.out.println("Found item recorded successfully! Found ID: " + id);
        } else {
            System.out.println("Failed to add found item.");
        }
    }

    // ---------- 4. Auto-Match ----------

    private static void autoMatchItems() {
        System.out.println("---- Auto-Match Lost & Found Items ----");
        int count = matchDAO.autoMatchItems();
        System.out.println("Auto-match completed. New matches created: " + count);
    }

    // ---------- 5. View Lost Items ----------

    private static void viewLostItems() {
        System.out.println("---- Lost Items ----");
        List<LostItem> list = lostItemDAO.getAllLostItems();
        if (list.isEmpty()) {
            System.out.println("No lost items found.");
            return;
        }

        for (LostItem item : list) {
            System.out.println("-----------------------------------");
            System.out.println("Lost ID   : " + item.getLostId());
            System.out.println("User ID   : " + item.getUserId());
            System.out.println("Item Name : " + item.getItemName());
            System.out.println("Category  : " + item.getCategory());
            System.out.println("Desc      : " + item.getDescription());
            System.out.println("Lost Place: " + item.getLostPlace());
            System.out.println("Lost Date : " + item.getLostDate());
            System.out.println("Status    : " + item.getStatus());
        }
    }

    // ---------- 6. View Found Items ----------

    private static void viewFoundItems() {
        System.out.println("---- Found Items ----");
        List<FoundItem> list = foundItemDAO.getAllFoundItems();
        if (list.isEmpty()) {
            System.out.println("No found items recorded.");
            return;
        }

        for (FoundItem item : list) {
            System.out.println("-----------------------------------");
            System.out.println("Found ID    : " + item.getFoundId());
            System.out.println("Finder Name : " + item.getFoundByName());
            System.out.println("Contact No  : " + item.getContactNo());
            System.out.println("Item Name   : " + item.getItemName());
            System.out.println("Category    : " + item.getCategory());
            System.out.println("Desc        : " + item.getDescription());
            System.out.println("Found Place : " + item.getFoundPlace());
            System.out.println("Found Date  : " + item.getFoundDate());
            System.out.println("Status      : " + item.getStatus());
        }
    }

    // ---------- 7. View Match Records ----------

    private static void viewMatchRecords() {
        System.out.println("---- Match Records ----");
        List<MatchRecord> list = matchDAO.getAllMatchRecords();
        if (list.isEmpty()) {
            System.out.println("No match records found.");
            return;
        }

        for (MatchRecord m : list) {
            System.out.println("-----------------------------------");
            System.out.println("Match ID      : " + m.getMatchId());
            System.out.println("Lost ID       : " + m.getLostId());
            System.out.println("Found ID      : " + m.getFoundId());
            System.out.println("Matched On    : " + m.getMatchedOn());
            System.out.println("Return Status : " + m.getReturnStatus());
        }
    }

    // ---------- 8. Mark match as RETURNED ----------

    private static void markMatchReturned() {
        System.out.println("---- Mark Match as RETURNED ----");
        System.out.print("Enter Match ID: ");
        int matchId = getIntInput();
        matchDAO.markReturned(matchId);
    }
}
