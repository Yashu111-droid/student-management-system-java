package sortinglogic;

import java.util.Comparator;

import com.Student;

public class StudentMarksComparator implements Comparator<Student>{

	public int compare(Student s1,Student s2) {
		Double x=s1.getMarks();//Auto Boxing double>>>Double
		Double y=s2.getMarks();//Auto Boxing double>>>Double
		return x.compareTo(y);
	}
}
