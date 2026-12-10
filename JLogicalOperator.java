public class JLogicalOperator {
public static void main(String[] args) {
//Java Logical Operators in Condition
int num1 = 270;
int num2 = 77;
int num3 = 600;

if(num1 > num2 && num3 > num1) {
System.out.println("Both Conditions are true");
}

if (num1 > num2 || num1 > num3) {
System.out.println("At least one condition is true");
}

if(!(num2 > num1)) {
System.out.println("num2 is NOT greater than num1");
}

 }
}
