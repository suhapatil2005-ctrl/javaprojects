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

    //we need to add availability

}

class Student{

    Student(int studentId, String studentName, String department, String yearOfStudy, String phoneNumber, String email ){
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.yearOfStudy = yearOfStudy;

        int len = phoneNumber.length();
        if(len != 10){
            System.out.println("invalid number.");
        }
        this.phoneNumber = phoneNumber;
        this.email = email;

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
    public void setPhoneNumber(int phoneNumber){



        int len = phoneNumber.length();
        if(len != 10){
            System.out.println("invalid number.");
        }
        this.phoneNumber = phoneNumber;
    }

    //email
    private String email;
    public String getemail(){
        return email;
    }


}


class Projectlibraray{
    public static void main(String []args){
        Book b1 = new Book(1234,"Pride & Prejudice", "Jane Austen","Classic Novel","Thomas Egerton");
        Student s1 = new Student(12, "Suhani Patil" ,"Artificial Intelligence & Data Science", "Third", 983442657, "suhapatil2005@gmail.com");


    }
}