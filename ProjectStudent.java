class StudentDetails{
    StudentDetails(int studentId, String name, int age, String department,double cgpa ){
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.department = department;
        this.cgpa = cgpa;
    }




    private int studentId;
    public int getStudentId(){
        return studentId;
    }
    public void setStudentId(int studentId){
        if(studentId <= 0){
            System.out.println("give valid student ID!!!!");
        }
        this.studentId = studentId;
    }

    private String name;
    public String getName(){
        return name;
    }
    public void setName(String name){
        if(name.length() <= 0){
            System.out.println("please enter valid name!!!!");

        }
        this.name = name;
    }

    private int age;
    public int getAge(){
        return age;
    }
    public void setAge(int age){
        if(age <= 16 | age >= 50 ){
            System.out.println("please enter valid name");
        }
        this.age = age;
    }

    private String department;
    public String getDepartment(){
        return department;
    }

    private double cgpa;
    public double getCgpa(){
        return cgpa;
    }
    public void setCgpa(double cgpa){
        if(cgpa <= 0.0 | cgpa > 10.0){
            System.out.println("please only enter values 0.0 to 10.0");
        }
    }

    @Override
    public String toString(){
        return "ID : "+studentId+" | Name : "+name+" | Age : "+age+" | Department : "+department+" | CGPA : "+cgpa;
    }
}

public class ProjectStudent{
    public static  void main(String []args){
        StudentDetails s1 = new StudentDetails(123, "SUHANI NARESH PATIL",20, "AI&DS", 6.9);
        System.out.println(s1);
    }
}
