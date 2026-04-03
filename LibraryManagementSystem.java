import java.util.ArrayList;
import java.util.Scanner;

public class LibraryManagement {

    // Book Data
    static ArrayList<String> bookIds      = new ArrayList<>();
    static ArrayList<String> bookNames    = new ArrayList<>();
    static ArrayList<String> authors      = new ArrayList<>();
    static ArrayList<String> category     = new ArrayList<>();
    static ArrayList<Integer> totalCopies = new ArrayList<>();
    static ArrayList<Integer> availCopies = new ArrayList<>();

    // Issued Book Data
    static ArrayList<String> issuedBookIds    = new ArrayList<>();
    static ArrayList<String> issuedBookNames  = new ArrayList<>();
    static ArrayList<String> issuedStudents   = new ArrayList<>();
    static ArrayList<String> issuedRollNos    = new ArrayList<>();
    static ArrayList<Integer> issuedDays      = new ArrayList<>();

    static final double FINE_PER_DAY = 2.00;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        // Add some default books
        addDefaultBooks();

        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║     KK Library Management        ║");
        System.out.println("║         System                   ║");
        System.out.println("╚══════════════════════════════════╝");

        do {
            System.out.println("\n================================");
            System.out.println("         MAIN MENU              ");
            System.out.println("================================");
            System.out.println("1.  View All Books");
            System.out.println("2.  Add New Book");
            System.out.println("3.  Search Book");
            System.out.println("4.  Issue Book");
            System.out.println("5.  Return Book");
            System.out.println("6.  View Issued Books");
            System.out.println("7.  Delete Book");
            System.out.println("8.  Exit");
            System.out.println("================================");
            System.out.print("Enter choice (1-8): ");
            choice = sc.nextInt();

            switch(choice) {
                case 1: viewAllBooks(); break;
                case 2: addBook(sc); break;
                case 3: searchBook(sc); break;
                case 4: issueBook(sc); break;
                case 5: returnBook(sc); break;
                case 6: viewIssuedBooks(); break;
                case 7: deleteBook(sc); break;
                case 8:
                    System.out.println("================================");
                    System.out.println("  Thank you for using           ");
                    System.out.println("  KK Library System!            ");
                    System.out.println("================================");
                    break;
                default:
                    System.out.println("❌ Invalid choice!");
            }
        } while(choice != 8);

        sc.close();
    }

    // ==================
    // Default Books
    // ==================
    static void addDefaultBooks() {
        bookIds.add("B001");
        bookNames.add("Core Java Volume I");
        authors.add("Cay Horstmann");
        category.add("Programming");
        totalCopies.add(5);
        availCopies.add(5);

        bookIds.add("B002");
        bookNames.add("Head First Java");
        authors.add("Kathy Sierra");
        category.add("Programming");
        totalCopies.add(3);
        availCopies.add(3);

        bookIds.add("B003");
        bookNames.add("Data Structures");
        authors.add("Narasimha Karumanchi");
        category.add("Computer Science");
        totalCopies.add(4);
        availCopies.add(4);

        bookIds.add("B004");
        bookNames.add("DBMS Concepts");
        authors.add("Ramez Elmasri");
        category.add("Database");
        totalCopies.add(3);
        availCopies.add(3);

        bookIds.add("B005");
        bookNames.add("Operating Systems");
        authors.add("Galvin Silberschatz");
        category.add("Computer Science");
        totalCopies.add(2);
        availCopies.add(2);
    }

    // ==================
    // 1. View All Books
    // ==================
    static void viewAllBooks() {
        System.out.println("\n--- All Books ---");
        System.out.println("Total Books: " + bookIds.size());
        System.out.println();

        if(bookIds.isEmpty()) {
            System.out.println("❌ No books found!");
            return;
        }

        for(int i = 0; i < bookIds.size(); i++) {
            System.out.println("--------------------------------");
            System.out.println("Book ID    : " + bookIds.get(i));
            System.out.println("Book Name  : " + bookNames.get(i));
            System.out.println("Author     : " + authors.get(i));
            System.out.println("Category   : " + category.get(i));
            System.out.println("Total      : " + totalCopies.get(i));
            System.out.println("Available  : " + availCopies.get(i));
            System.out.println("Status     : " + 
                (availCopies.get(i) > 0 ? "✅ Available" : "❌ Not Available"));
        }
        System.out.println("--------------------------------");
    }

    // ==================
    // 2. Add New Book
    // ==================
    static void addBook(Scanner sc) {
        System.out.println("\n--- Add New Book ---");
        sc.nextLine();

        System.out.print("Enter Book ID (e.g. B006): ");
        String id = sc.nextLine().toUpperCase();

        if(bookIds.contains(id)) {
            System.out.println("❌ Book ID already exists!");
            return;
        }

        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        System.out.print("Enter Category: ");
        String cat = sc.nextLine();

        System.out.print("Enter Number of Copies: ");
        int copies = sc.nextInt();

        if(copies <= 0) {
            System.out.println("❌ Invalid copies number!");
            return;
        }

        bookIds.add(id);
        bookNames.add(name);
        authors.add(author);
        category.add(cat);
        totalCopies.add(copies);
        availCopies.add(copies);

        System.out.println("✅ Book added successfully!");
        System.out.println("Book ID   : " + id);
        System.out.println("Book Name : " + name);
        System.out.println("Copies    : " + copies);
    }

    // ==================
    // 3. Search Book
    // ==================
    static void searchBook(Scanner sc) {
        System.out.println("\n--- Search Book ---");
        sc.nextLine();
        System.out.print("Enter Book Name or ID: ");
        String keyword = sc.nextLine();

        boolean found = false;
        for(int i = 0; i < bookIds.size(); i++) {
            if(bookIds.get(i).equalsIgnoreCase(keyword) ||
               bookNames.get(i).toLowerCase()
               .contains(keyword.toLowerCase())) {

                System.out.println("\n✅ Book Found!");
                System.out.println("--------------------------------");
                System.out.println("Book ID    : " + bookIds.get(i));
                System.out.println("Book Name  : " + bookNames.get(i));
                System.out.println("Author     : " + authors.get(i));
                System.out.println("Category   : " + category.get(i));
                System.out.println("Total      : " + totalCopies.get(i));
                System.out.println("Available  : " + availCopies.get(i));
                System.out.println("Status     : " +
                    (availCopies.get(i) > 0 ? 
                    "✅ Available" : "❌ Not Available"));
                System.out.println("--------------------------------");
                found = true;
            }
        }
        if(!found) System.out.println("❌ Book not found!");
    }

    // ==================
    // 4. Issue Book
    // ==================
    static void issueBook(Scanner sc) {
        System.out.println("\n--- Issue Book ---");
        sc.nextLine();

        System.out.print("Enter Book ID: ");
        String bookId = sc.nextLine().toUpperCase();

        int bookIndex = bookIds.indexOf(bookId);
        if(bookIndex == -1) {
            System.out.println("❌ Book not found!");
            return;
        }

        if(availCopies.get(bookIndex) <= 0) {
            System.out.println("❌ No copies available!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String studentName = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        String rollNo = sc.nextLine();

        // Check if student already has this book
        for(int i = 0; i < issuedRollNos.size(); i++) {
            if(issuedRollNos.get(i).equals(rollNo) &&
               issuedBookIds.get(i).equals(bookId)) {
                System.out.println("❌ Student already has this book!");
                return;
            }
        }

        System.out.print("Enter number of days to keep: ");
        int days = sc.nextInt();

        if(days <= 0 || days > 30) {
            System.out.println("❌ Days must be between 1-30!");
            return;
        }

        // Issue the book
        availCopies.set(bookIndex, availCopies.get(bookIndex) - 1);
        issuedBookIds.add(bookId);
        issuedBookNames.add(bookNames.get(bookIndex));
        issuedStudents.add(studentName);
        issuedRollNos.add(rollNo);
        issuedDays.add(days);

        System.out.println("✅ Book Issued Successfully!");
        System.out.println("--------------------------------");
        System.out.println("Book       : " + 
            bookNames.get(bookIndex));
        System.out.println("Student    : " + studentName);
        System.out.println("Roll No    : " + rollNo);
        System.out.println("Days       : " + days + " days");
        System.out.println("Fine/Day   : Rs." + FINE_PER_DAY);
        System.out.println("Return by  : " + days + " days");
        System.out.println("--------------------------------");
    }

    // ==================
    // 5. Return Book
    // ==================
    static void returnBook(Scanner sc) {
        System.out.println("\n--- Return Book ---");
        sc.nextLine();

        System.out.print("Enter Roll Number: ");
        String rollNo = sc.nextLine();

        System.out.print("Enter Book ID: ");
        String bookId = sc.nextLine().toUpperCase();

        int issuedIndex = -1;
        for(int i = 0; i < issuedRollNos.size(); i++) {
            if(issuedRollNos.get(i).equals(rollNo) &&
               issuedBookIds.get(i).equals(bookId)) {
                issuedIndex = i;
                break;
            }
        }

        if(issuedIndex == -1) {
            System.out.println("❌ No issued record found!");
            return;
        }

        System.out.print("Enter actual days kept: ");
        int actualDays = sc.nextInt();

        int allowedDays = issuedDays.get(issuedIndex);
        double fine = 0;

        if(actualDays > allowedDays) {
            int extraDays = actualDays - allowedDays;
            fine = extraDays * FINE_PER_DAY;
            System.out.println("⚠️  Late Return!");
            System.out.println("Extra Days : " + extraDays);
            System.out.println("Fine       : Rs." + 
                String.format("%.2f", fine));
        }

        // Update available copies
        int bookIndex = bookIds.indexOf(bookId);
        availCopies.set(bookIndex, 
            availCopies.get(bookIndex) + 1);

        // Remove from issued list
        issuedBookIds.remove(issuedIndex);
        issuedBookNames.remove(issuedIndex);
        issuedStudents.remove(issuedIndex);
        issuedRollNos.remove(issuedIndex);
        issuedDays.remove(issuedIndex);

        System.out.println("✅ Book Returned Successfully!");
        System.out.println("--------------------------------");
        System.out.println("Book    : " + 
            bookNames.get(bookIndex));
        System.out.println("Student : " + 
            issuedStudents.size() >= 0 ? "" : "");
        if(fine > 0) {
            System.out.println("Fine    : Rs." + 
                String.format("%.2f", fine));
        } else {
            System.out.println("Fine    : No fine! ✅");
        }
        System.out.println("--------------------------------");
    }

    // ==================
    // 6. View Issued Books
    // ==================
    static void viewIssuedBooks() {
        System.out.println("\n--- Issued Books ---");

        if(issuedBookIds.isEmpty()) {
            System.out.println("No books currently issued!");
            return;
        }

        System.out.println("Total Issued: " + issuedBookIds.size());
        System.out.println();

        for(int i = 0; i < issuedBookIds.size(); i++) {
            System.out.println("--------------------------------");
            System.out.println("No.        : " + (i+1));
            System.out.println("Book ID    : " + issuedBookIds.get(i));
            System.out.println("Book Name  : " + issuedBookNames.get(i));
            System.out.println("Student    : " + issuedStudents.get(i));
            System.out.println("Roll No    : " + issuedRollNos.get(i));
            System.out.println("Days Given : " + issuedDays.get(i));
        }
        System.out.println("--------------------------------");
    }

    // ==================
    // 7. Delete Book
    // ==================
    static void deleteBook(Scanner sc) {
        System.out.println("\n--- Delete Book ---");
        sc.nextLine();

        System.out.print("Enter Book ID to delete: ");
        String bookId = sc.nextLine().toUpperCase();

        int index = bookIds.indexOf(bookId);
        if(index == -1) {
            System.out.println("❌ Book not found!");
            return;
        }

        // Check if book is issued
        if(issuedBookIds.contains(bookId)) {
            System.out.println("❌ Cannot delete! Book is currently issued.");
            return;
        }

        System.out.println("Are you sure to delete: " + 
            bookNames.get(index) + "? (yes/no)");
        String confirm = sc.nextLine();

        if(confirm.equalsIgnoreCase("yes")) {
            bookIds.remove(index);
            bookNames.remove(index);
            authors.remove(index);
            category.remove(index);
            totalCopies.remove(index);
            availCopies.remove(index);
            System.out.println("✅ Book deleted successfully!");
        } else {
            System.out.println("❌ Delete cancelled!");
        }
    }
}