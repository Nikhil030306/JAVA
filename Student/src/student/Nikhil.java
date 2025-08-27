package student; 

public class Nikhil {
	int RollNumber;
	String Name;
	String Department;
	char section;
	
public void studying(int No_of_hours) {
	System.out.println("Studying is playinng");
}
public void display() {
	System.out.println("The name of the student is "+Name);
}
public static void main(String args[]) {
	Nikhil student1=new Nikhil();
	Nikhil student2=new Nikhil();
	student1.Department="AI";
	student1.Name="Rachit";
	student1.RollNumber=100;
	student1.section='C';
	student1.display();
	student1.studying(9);
	
}
}
