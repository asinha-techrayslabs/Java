public class DoWhileLoop {
public static void main(String[] args) {
//Do-While Loop
int i = 0;
do {
System.out.print(i + ", ");
i++;
} while (i < 7);
System.out.println("\n===============================================");
//Condition is False
int num = 10;
do {
System.out.println("\nnum is " +num);
num++;
} while (num < 5);
System.out.println("================================================");
//Real-Life Examples: EX 1
int dice = 2;
while(dice <= 6) {
if (dice < 6) {
System.out.println("No Yatzy.");
} else {
System.out.println("Yatzy!");
}
dice = dice +1;
}

//Ex 2 : Countdown 
int countDown = 7;
while(countDown > 0) {
System.out.println(countDown);
countDown--;
} System.out.println("HAPPY NEW YEAR"); 
System.out.println("==============================================");



}}
