package Java;
import java.util.Scanner;
public class GradingSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Value :");
		double n = sc.nextDouble();
		GradeDetails d = new GradeDetails();
		String result = d.gradeDetails(n);
		System.out.println(result);
		sc.close();
	}
}

class GradeDetails {
	public String gradeDetails(double n) {

		if (n >= 85) {
			return "Grade: A+";
		} else if (n >= 75) {
			return "Grade: A";
		} else if (n >= 50) {
			return "Grade: B";
		} else if (n >= 35) {
			return "Grade: C";
		} else {
			return "Fail";
		}
	}
}
