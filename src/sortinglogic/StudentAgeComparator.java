package sortinglogic;

import java.util.Comparator;

import com.Student;

public class StudentAgeComparator implements Comparator<Student>{

	@Override
	public int compare(Student s1,Student s2) {
		return s1.getAge()-s2.getAge();
	}
}
