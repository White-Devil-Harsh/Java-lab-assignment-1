import java.util.Scanner;
//Task 1 student class
class Student{
    String rollNo;
    String name;
    String course;
    Double marks;
    String grade;

    Scanner sc=new Scanner(System.in);
    public void inputStudent(){
        System.out.println("Enter Roll Number:");
        rollNo = sc.nextLine();
        System.out.print("Enter COurse: ");
        course = sc.nextLine();
        System.out.print("Enter Marks:");
        marks = sc.nextDouble();
        sc.nextLine();
        calculateGrade();
    }
    //Method to calculate grade based on marks 
    public void calculateGrade(){
        if (marks >=90) grade ="A+";
        else if(marks>=80) grade="A";
        else if(marks>=70) grade="B";
        else if(marks>=60) grade="c";
        else if(marks>=50) grade="D";
        else grade ="F";

    }
    public void displayStudent(){
        System.out.println("Roll No:"+rollNo);
        System.out.println("Name:"+ name);
        System.out.println("Course:"+ course);
        System.out.println("Marks:"+ marks);
        System.out.println("Grade:"+ grade);
    }
}
//Task 2
class StudentManagementSystem{
    Student[] students;
    int studentCount;
    Scanner sc =new Scanner(Sytem.in);
    public void intializeSystem(int size){
        students = new Student[size];
        studentCount=0;
    }
    public void addStudent(){
        if(studentCount >=students.length){
            System.out.println("cannot add more students. Array is full!");
            return;

        }
        Student s = new Student();
        s.inputStudent();
        students[studentCount]=s;
        studentCount++;
        System.out.println("Student added successfully!\n");
    }
    public void displayAllStudents(){
        if (studentCount==0){
            System.out.println("No student records available\n");
            return;
        }
        System.out.println("===Student Records===");
        for (int i=0;i<studentCount;i++){
            students[i].displayStudent();
        }
    }
}
//TASK 3
public class Assignment1 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        StudentManagementSystem sms = new StudentManagementSystem();
        System.out.print("Enter the maximum numbers of students:");
        int size = sc.nextInt();
        sc.nextLine();
        sms.intializeSystem(size);
        int choice;
        do{
            System.out.println("\nStudent Record Management System");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            
            switch (choice) {
                case 1:
                sms.addStudent();
                break;
                case 2:
                sms.displayAllStudents();
                break;
                case 3:
                System.out.println("Exiting the program. Goodbye!");
                break;
                default:
                System.out.println("Invalid choice! please try again.");
            }
         }while (choice !=3);
         sc.close();
    }

}