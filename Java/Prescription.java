package Java;
import java.util.Scanner;
public class Prescription {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Symptom :");
		String  Pateint1=sc.nextLine();
		Details d=new Details();
		String result=d.prescriptDetails( Pateint1);
		System.out.println(result);
	
}}

class Details{
	public String prescriptDetails(String Pateint1) {
		
		   if(Patient1.equalsIgnoreCase("fever")) {
	            return "Paracetamol, Dolo 650";
	        }
	        else if (Patient1.equalsIgnoreCase("headache")) {
	            return "Paracetamol, Ibuprofen";
	        }
	        else if (Patient1.equalsIgnoreCase("cold")) {
	            return "Cetirizine, Loratadine";
	        }
	        else if (Patient1.equalsIgnoreCase("cough")) {
	            return "Dextromethorphan, Guaifenesin";
	        }
	        else if (Patient1.equalsIgnoreCase("diabetes")) {
	            return "Metformin, Sitagliptin";
	        }
	        else if (Patient1.equalsIgnoreCase("asthma")) {
	            return "Salbutamol, Budesonide";
	        }
	        else if (Patient1.equalsIgnoreCase("malaria")) {
	            return "Artemether, Lumefantrine";
	        }
	        else if (Patient1.equalsIgnoreCase("dengue")) {
	            return "Consult a doctor - no specific antiviral tablet";
	        }
	        else if (Patient1.equalsIgnoreCase("typhoid")) {
	            return "Doctor-prescribed antibiotics only";
	        }
	        else if (Patient1.equalsIgnoreCase("allergy")) {
	            return "Cetirizine, Fexofenadine";
	        }
	        else {
	            return "Disease not found";
	        }

	}

}


// or by using equals also achievable
// 	 if(n.equals("fever")) {
// 	            return "Paracetamol, Dolo 650";
// 	        }
// 	        else if (Patient1.equals("headache")) {
// 	            return "Paracetamol, Ibuprofen";
// 	        }
// 	        else if (Patient1.equals("cold")) {
// 	            return "Cetirizine, Loratadine";
// 	        }
// 	        else if (Patient1.equals("cough")) {
// 	            return "Dextromethorphan, Guaifenesin";
// 	        }
// 	        else if (Patient1.equals("diabetes")) {
// 	            return "Metformin, Sitagliptin";
// 	        }
// 	        else if (Patient1.equals("asthma")) {
// 	            return "Salbutamol, Budesonide";
// 	        }
// 	        else if (Patient1.equals("malaria")) {
// 	            return "Artemether, Lumefantrine";
// 	        }
// 	        else if (Patient1.equals("dengue")) {
// 	            return "Consult a doctor - no specific antiviral tablet";
// 	        }
// 	        else if (Patient1.equals("typhoid")) {
// 	            return "Doctor-prescribed antibiotics only";
// 	        }
// 	        else if (Patient1.equals("allergy")) {
// 	            return "Cetirizine, Fexofenadine";
// 	        }
// 	        else {
// 	            return "Disease not found";
// 	        }
