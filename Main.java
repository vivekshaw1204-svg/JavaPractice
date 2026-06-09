/*Problem Statement: Write a method named calculateAverage that takes two integer variables representing total marks scored and the number of total subjects. The method must calculate and return the exact average as a fractional data type (double). Ensure that your logic does not lose the decimal remainder due to intermediate integer truncations during division.*/

class GradeSystem {
	 
	 public static double CalAvg(int TotalMarks, int TotalSubject){
		 return (double) TotalMarks/TotalSubject;
	
		}
		//for addition
	public static int addition( int m1, int m2){
		return m1 + m2; // agr data type change karna hai to small braket me data type maintion karna padega
	}
	//for multiplication
	public static int CalMul(int m1, int m2) {
		return(int) m1*m2; //data type maintion nahi karne se byDefault int le leta hai
	}
	public static int Caldiv( int m1, int m2) {
		return(double) m1/m2;
		}
	}
	
public class Main {
	public static void main( String args[]) {
		System.out.println("The Avarage Marks of the Student : " + GradeSystem.CalAvg(100,20));
		System.out.println("Addition of two number : " + GradeSystem.addition(10,20));
		System.out.println("Multiplication of two n umbers : " + GradeSystem.Caldiv(10,200));
		}
}

