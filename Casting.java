public class Casting {
public static void main(String[] args) {

int maxScore = 500;
int userScore =423;
double percentage = (double) userScore / maxScore * 100.0d;
byte percentageB = (byte) percentage;
System.out.println("Max Score: " + maxScore + "\nUser Score: " +userScore + "\nUser's percentage is: " +percentage + "\nUsing Widening Casting");
System.out.println("User's percentage in \"Byte\": " +percentageB);
//Widening Casting: No data loss. Smaller type->larger data type 

//Narrowing  Casting: Data may loss. Larger data-type -> smaler data-type


 }
}
