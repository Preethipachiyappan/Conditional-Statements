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
		
		   if(n.equalsIgnoreCase("fever")) {
	            return "Paracetamol, Dolo 650";
	        }
	        else if (n.equalsIgnoreCase("headache")) {
	            return "Paracetamol, Ibuprofen";
	        }
	        else if (n.equalsIgnoreCase("cold")) {
	            return "Cetirizine, Loratadine";
	        }
	        else if (n.equalsIgnoreCase("cough")) {
	            return "Dextromethorphan, Guaifenesin";
	        }
	        else if (n.equalsIgnoreCase("diabetes")) {
	            return "Metformin, Sitagliptin";
	        }
	        else if (n.equalsIgnoreCase("asthma")) {
	            return "Salbutamol, Budesonide";
	        }
	        else if (n.equalsIgnoreCase("malaria")) {
	            return "Artemether, Lumefantrine";
	        }
	        else if (n.equalsIgnoreCase("dengue")) {
	            return "Consult a doctor - no specific antiviral tablet";
	        }
	        else if (n.equalsIgnoreCase("typhoid")) {
	            return "Doctor-prescribed antibiotics only";
	        }
	        else if (n.equalsIgnoreCase("allergy")) {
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
// 	        else if (n.equals("headache")) {
// 	            return "Paracetamol, Ibuprofen";
// 	        }
// 	        else if (n.equals("cold")) {
// 	            return "Cetirizine, Loratadine";
// 	        }
// 	        else if (n.equals("cough")) {
// 	            return "Dextromethorphan, Guaifenesin";
// 	        }
// 	        else if (n.equals("diabetes")) {
// 	            return "Metformin, Sitagliptin";
// 	        }
// 	        else if (n.equals("asthma")) {
// 	            return "Salbutamol, Budesonide";
// 	        }
// 	        else if (n.equals("malaria")) {
// 	            return "Artemether, Lumefantrine";
// 	        }
// 	        else if (n.equals("dengue")) {
// 	            return "Consult a doctor - no specific antiviral tablet";
// 	        }
// 	        else if (n.equals("typhoid")) {
// 	            return "Doctor-prescribed antibiotics only";
// 	        }
// 	        else if (n.equals("allergy")) {
// 	            return "Cetirizine, Fexofenadine";
// 	        }
// 	        else {
// 	            return "Disease not found";
// 	        }
