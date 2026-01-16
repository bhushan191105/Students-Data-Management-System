package in.maincrafts.tasks2;
import java.util.*;

public class StudentApplication {
	
	private static List<Student> students = new ArrayList<>();
	private static final Scanner input = new Scanner(System.in);
	
	public static void main(String[] args) {
		students = FileManager.loadStudents();
		System.out.println("Students records loaded : "+students.size());
		
		while(true) {
			System.out.println("\n===============================");
	        System.out.println(" STUDENT MANAGEMENT SYSTEM");
	        System.out.println("===============================");
	        System.out.println("1. Add Student");
	        System.out.println("2. View Students");
	        System.out.println("3. Search Student (by ID)");
	        System.out.println("4. Update Student (by ID)");
	        System.out.println("5. Delete Student (by ID)");
	        System.out.println("6. Exit");
	        System.out.println("===============================");
			
	        int choice = getIntInput("Enter choice: ");
	        switch(choice) {
	        case 1 :
	        	addStudent();
	        	break;
	        case 2 :
	        	viewStudents();
	        	break;
	        case 3 : 
	        	searchStudent();
	        	break;
	        case 4 :
	        	updateStudent();
	        	break;
	        case 5 :
	        	deleteStudent();
	        	break;
	        	
	        case 6 :
	        	System.out.println("Exiting ... Data Saved ");
	        	FileManager.saveAllStudents(students);
	        	System.exit(0);
	        	break;
	         
	        default : 
	        	System.out.println("Invalid Choice ! Try Again...");
	        	break;
	        }
		}
		
	}

	private static void deleteStudent() {
		  int id = getIntInput("Enter Student ID to delete: ");
	        Student s = findStudentById(id);

	        if (s == null) {
	            System.out.println(" Student not found!");
	            return;
	        }

	        students.remove(s);
	        FileManager.saveAllStudents(students);
	        System.out.println(" Student deleted successfully!");
	}

	private static void updateStudent() {
		int id = getIntInput("Enter Student ID to update: ");
        Student s = findStudentById(id);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("Current Data: " + s);

        System.out.println("Enter New Name: ");
        
        String newName = input.nextLine();

        int newAge = getIntInput("Enter New Age: ");

        if (newAge <= 0 || newAge > 120) {
            System.out.println("Invalid age entered !");
            return;
        }

        // Update by removing & re-adding
        students.remove(s);
        students.add(new Student(id, newName, newAge));

        FileManager.saveAllStudents(students);
        System.out.println(" Student updated successfully!");
	}

	private static void searchStudent() {
		int id = getIntInput("Enter Student ID to search: ");
        Student s = findStudentById(id);

        if (s == null) {
            System.out.println("Student not found!");
        } else {
            System.out.println("Student Found: " + s);
        }
	}

	private static void viewStudents() {
		if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("\n---- Student List ----");
        for (Student s : students) {
            System.out.println(s);
        }
	}

	private static void addStudent() {
		int id  = getIntInput("Enter Student ID : ");
		if(findStudentById(id)!= null ) {
			System.out.println("Student With This ID Already Exists !!! ");
			return ;
		}
		
		System.out.println("Enter Students Name : ");
		String name = input.nextLine();
		
		int age = getIntInput("Enter the Students Age : ");
		if(age<=0 || age >120) {
			System.out.println("Invaalid Age Entered ! ");
			return ; 
		}
		
		Student s = new Student(id,name,age);
		students.add(s);
		
		FileManager.saveAllStudents(students);
		System.out.println("Students Added and Saved Successfully ");
		
		
	}
	
	private static int getIntInput(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(input.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Please enter a valid number!");
            }
        }
        
	}  
	
	
	private static Student findStudentById(int id) {
		for(Student s : students) {
			if(s.getId()==id)
				return s;
			
		}
		return null;
	}
}
	
	
