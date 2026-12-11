public class Loops_2 {
public static void main(String...args) {
 //For Loop:
 //Print even numbers till 10
 for (int num = 0; num <=10; num +=2) {
 System.out.println(num);
 }System.out.println("======================================");
 //Sum of numbers
 int sum = 0;
 for (int num = 1; num <=10; num++) {
 sum = sum + num;
System.out.println("Sum is: " +sum);
} System.out.println("=====================================");
//Countdown
for(int num = 5; num > 0; num--) {
System.out.println(num);
} System.out.println("=====================");
//For loop with False Condition
for(int num = 10;num <5; num++) {
System.out.println("This will not be printed");
}
 }}
