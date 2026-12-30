import java.util.Scanner;

import java.util.ArrayList;
import java.util.List;
import java.util.Collection;
class Librarian{
    private long librarianId;
    private String name;

    Librarian(long librarianId, String name){
        this.librarianId = librarianId;
        this.name = name;

    }
    public void issueBook(Library library, int bookId, int studentId) {
        Book book = library.findBookBYId(bookId);
        Student student = library.findStudentById(studentId);

        if (book != null && student != null && book.getisAvailable()) {
            book.setisAvailable(false);
            student.addBook(book);
            System.out.println(book.getBookName() + " issued to " + student.getStudentName() + " by " + name);
        } else {
            System.out.println("Cannot issue book. Check IDs or availability.");
        }
    }

    public void returnBook(Library library, int bookId, int studentId) {
        Book book = library.findBookBYId(bookId);
        Student student = library.findStudentById(studentId);

        if (book != null && student != null && !book.getisAvailable()) {
            book.setisAvailable(true);
            student.removeBook(book);
            System.out.println(book.getBookName() + " returned by " + student.getStudentName());
        } else {
            System.out.println("Cannot return book.");
        }
    }


}

class Library{
    private List<Book> books = new ArrayList<>();
    private List<Student> students = new ArrayList<>();

    public void addBook(Book obj){
        books.add(obj);
    }
    public void addStudent(Student obj){
        students.add(obj);
    }

    public  Book findBookBYId(int bookId){
        for(Book book:books){
            if(book.getBookId() == bookId){
                return book;
            }
        }
        return null;
    }

    public Student findStudentById(int studentId){
        for(Student student:students){
            if(student.getStudentId() == studentId){
                return student;
            }
        }
        return null;
    }

    public void displayAllBooks(){
        if(books.isEmpty() == true){
            System.out.println("no books available");
            return;
        }

        for(Book book:books){
            System.out.println("ID: "+book.getBookId() +" | Name: "+ book.getBookName() +" | Author: "+ book.getAuthorName() +" | Available: "+ book.getisAvailable());
        }
    }

}
class Book{
    //book id
    private int bookId;
    public int getBookId(){
         return bookId;
    }


    //book name
    private String bookName;
    public String getBookName(){
       return bookName;
    }


    //author name
    private String authorName;
    public String getAuthorName(){
         return authorName;
    }


    //book category
    private String bookCategory;
    public String getBookCategory(){
       return bookCategory;
    }


    //publsiher name
    private String publisher;
    public String getpublisher(){
       return publisher;
    }


    Book(int bookId, String bookName, String authorName, String bookCategory, String publisher ){
        this.bookId = bookId;
        this.bookName = bookName;
        this.authorName = authorName;
        this.bookCategory = bookCategory;
        this.publisher = publisher;

    }

    //availability
    private boolean isAvailable = true;
    public boolean getisAvailable(){
        return isAvailable;
    }
    public void setisAvailable(boolean available){
        isAvailable = available;

    }

}

class Student{

    Student(int studentId, String studentName, String department, String yearOfStudy, String phoneNumber, String email ){
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.yearOfStudy = yearOfStudy;

        setPhoneNumber(phoneNumber);

        this.email = email;

    }

    private List<Book> borrowedBooks = new ArrayList<>();
    public void addBook(Book obj){
        borrowedBooks.add(obj);
    }
    public void removeBook(Book obj){
        borrowedBooks.remove(obj);

    }

    // student id
    private int studentId;
    public int  getStudentId(){
        return studentId;
    }



    //student name
    private String studentName;
    public String getStudentName(){
       return studentName;
    }


    //department of student
    private String department;
    public String getdepartment(){
        return department;
    }


    //year of study
    private String yearOfStudy;
    public String  getyearOfStudy(){
       return yearOfStudy;
    }


    //phone numebr
    private String phoneNumber;
    public String  getphoneNumber(){
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber){
        int len = phoneNumber.length();
        if(len == 10){
            this.phoneNumber = phoneNumber;

        }
        else{
            System.out.println("invalid number. phone number must be 10 digits.");
        }

    }

    //email
    private String email;
    public String getemail(){
        return email;
    }


}


class Projectlibraray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();
        Librarian admin = new Librarian(101L, "Rahul");

        // Pre-load your existing objects so you don't start with an empty library
        Book b1 = new Book(1234, "Pride & Prejudice", "Jane Austen", "Classic Novel", "Thomas Egerton");
        Student s1 = new Student(12, "Suhani Patil", "Artificial Intelligence & Data Science", "Third", "9834426570", "suhapatil2005@gmail.com");
        lib.addBook(b1);
        lib.addStudent(s1);

        while (true) {
            System.out.println("\n=== Library Menu ===");
            System.out.println("1. Add Book");
            System.out.println("2. Register Student");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. View All Books");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // Clears the leftover newline after nextInt()

            switch (choice) {
                case 1:
                    System.out.print("Book ID: ");
                    int bId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Book Name: ");
                    String bName = sc.nextLine();
                    System.out.print("Author Name: ");
                    String author = sc.nextLine();
                    System.out.print("Category: ");
                    String category = sc.nextLine();
                    System.out.print("Publisher: ");
                    String publisher = sc.nextLine();

                    lib.addBook(new Book(bId, bName, author, category, publisher));
                    System.out.println("Book added!");
                    break;

                case 2:
                    System.out.print("Student ID: ");
                    int sId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Student Name: ");
                    String sName = sc.nextLine();
                    System.out.print("Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Year of Study: ");
                    String year = sc.nextLine();
                    System.out.print("Phone (10 digits): ");
                    String phone = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    lib.addStudent(new Student(sId, sName, dept, year, phone, email));
                    System.out.println("Student registered!");
                    break;

                case 3:
                    System.out.print("Enter Book ID to issue: ");
                    int issueBookId = sc.nextInt();
                    System.out.print("Enter Student ID: ");
                    int issueStudentId = sc.nextInt();
                    admin.issueBook(lib, issueBookId, issueStudentId);
                    break;

                case 4:
                    System.out.print("Enter Book ID to return: ");
                    int returnBookId = sc.nextInt();
                    System.out.print("Enter Student ID: ");
                    int returnStudentId = sc.nextInt();
                    admin.returnBook(lib, returnBookId, returnStudentId);
                    break;

                case 5:
                    lib.displayAllBooks();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}