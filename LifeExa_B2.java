public class LifeExa_B2 {
public static void main(String[] args) {
//Program that counts to 100 by tens
for(int num0 = 0; num0<=100; num0+=10) {
System.out.print(num0 +", ");
} System.out.println("\n========================");
//Program to print specific number table
int tabNu= 5;
for (int nuTim=1; nuTim<=10; nuTim++) {
System.out.println(tabNu +" x " +tabNu +" = " +(tabNu * nuTim));
} System.out.println("===========================");
//print seat number in theater row
for(int seat=1; seat<= 17; seat++) {
System.out.println("Seat number: " +seat);
} System.out.println("============================");
//Calculate factorial of given number
int givNu = 5;
int fact = 1;
for(int calFact=1; calFact<=givNu; calFact++) {
fact = fact * calFact;
} System.out.println("Factorial of " +givNu +" is: " +fact);
System.out.println("================================");



}}
