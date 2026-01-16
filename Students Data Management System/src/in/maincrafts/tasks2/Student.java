package in.maincrafts.tasks2;


public class Student {
	private String name ;
	private int age ;
	private int id;
	
	public Student(int id , String name ,int  age) {
		this.id = id ;
		this.age = age;
		this.name = name; 
		
		
	}

	public int getId(){
		return id;
	}
	
	public String toFileString() {
		return id+","+name+","+age ;
	}
	
	public static Student fromFileString(String line ) {
		String[] parts = line.split(",");
		if(parts.length != 3)
			return null ;
		try {
			int id = Integer.parseInt(parts[0].trim());
			String name = parts[1].trim();
			int age = Integer.parseInt(parts[2].trim());
			return new Student(id,name,age) ;
		}catch(Exception e ) {
			return null;
			}
		
	}
	
	@Override
	public String toString() {
		return "ID: "+id+" | Name: "+name+" | Age: "+age ;
	}
	
	@Override
	public boolean equals(Object o) {
		if(this==o)
			return true;
		if(!(o instanceof Student))
			return false ;
		Student student = (Student) o ;
		return id == student.id ;
	}

	
	
}
