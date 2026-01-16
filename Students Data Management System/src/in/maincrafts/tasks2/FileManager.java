package in.maincrafts.tasks2;
import java.io.*;
import java.util.*;

public class FileManager {
	private static final String fileName = "students.txt";
	
	public static void saveAllStudents(List<Student> students) {
		try(BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))){
			for(Student s : students) {
				bw.write(s.toFileString());
				bw.newLine();
			}
		}catch(IOException e) {
			System.out.println("Error Writing to file : "+e.getMessage());
		}
	}
	
	public static List<Student> loadStudents(){
		List<Student> students = new ArrayList<>();
		
		File file = new File(fileName);
		if(!file.exists()) {
			//file empty -> return empty list
			return students;
		}
		
		try(BufferedReader br = new BufferedReader(new FileReader(fileName))){
			String line ;
			while((line=br.readLine())!=null) {
				Student s = Student.fromFileString(line);
				if(s!=null)
					students.add(s);
			}
		}catch(IOException e) {
			System.out.println("Error Reading From File "+ e.getMessage());
		}
		
		return students ;
	}
	
	
}
