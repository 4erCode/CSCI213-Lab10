public class CourseInfo {
	public static void main(String[] args){
		String courseName = "Object Oriented Programming";
		String instructor = "Dr. Elouni";
		String semester = "Spring 2026";
		int numCredits = 4;
		String classLocation = "COP 204";
		String classTime = "MW 1:10-2:40 PM, TR 1:20-2:50 PM";
		int numStudent = 23;
		
		System.out.println(String.format("Course: %s", courseName));
		System.out.println(String.format("Course Professor: %s", instructor));
		System.out.println(String.format("Semester: %s", semester));
		System.out.println(String.format("Number of Credits: %d", numCredits));
		System.out.println(String.format("Room Location: %s", classLocation));
		System.out.println(String.format("Class Time: %s", classTime));
		System.out.println(String.format("Number of Students: %d", numStudent));
	}
}