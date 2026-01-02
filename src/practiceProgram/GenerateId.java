package practiceProgram;

//Program to Genetrate id automatically when we create a object
public class GenerateId {

	String id;
	static int count=101;
	
	public GenerateId() {
		this.id="RCA"+count;
		count++;
	}
	public static void main(String[] args) {
		
		GenerateId a1=new GenerateId();
		GenerateId a2=new GenerateId();
		GenerateId a3=new GenerateId();
		GenerateId a4=new GenerateId();
		
		System.out.println(a1.id+" "+a2.id+" "+a3.id+" "+a4.id);
	}
}
