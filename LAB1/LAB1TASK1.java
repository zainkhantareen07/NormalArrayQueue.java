import java.util.*;
public class Bootcamp {
String name;
String slogan;
int student_capacity;
ArrayList<String> teachers = new ArrayList<>();
ArrayList<String> students = new ArrayList<>();
	public Bootcamp(String name1, String slogan1, int student_capacity1) {
		// TODO Auto-generated constructor stub
		name = name1;
		slogan = slogan1;
		student_capacity = student_capacity1;
	}
	public String name() {
		return name;
	}
	public String slogan() {
		return slogan;
	}
	public ArrayList<String> teachers() {
		return teachers;
	}
	public ArrayList<String> students() {
		return students;
	}
	public boolean hire(String teachername) {
		teachers.add(teachername);
		return true;
	}
	public boolean enroll(String studentName) {
		if (students.size() < student_capacity) {
			students.add(studentName);
			return true;
		}
		return false;
	}
	public boolean isEnrolled(String StudentName) {
		return students.contains(StudentName);
	}
	public int studentToTeacherRatio() {
		if (teachers.size() == 0) {
			return 0;
		}
		return students.size() / teachers.size();
	}
}
