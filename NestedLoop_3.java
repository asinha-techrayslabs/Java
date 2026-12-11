public class NestedLoop_3 {
public static void main(String[] args) {
 //Nested Loop
 for (int num1 =0; num1 <= 2; num1++) {
 System.out.println("Outer: " +num1 +"*");
 //inner Loop
for (int num2= 1; num2 <= 3; num2++) {
System.out.println("Inner: " +num2 +"&");
} }
System.out.println("==============================="); 
//Table
for (int tabNu = 1; tabNu <= 3; tabNu++) {
System.out.print("Table of " +tabNu +": ");
for (int nuTimes = 1; nuTimes<=10; nuTimes++){
System.out.print(tabNu * nuTimes + " ");
} System.out.println();
}System.out.println("===============================");
//Output for this
for (int outL= 1; outL<=2; outL++){
for (int inL=1; inL<=3; inL++){
System.out.print(outL +", " +inL +" ");
}} System.out.println("\n==============================");
//For-each Loop
String[] cars = {"Volvo", "BMW", "Ford", "Mazda"};
for(String car : cars) {
System.out.println(car);
} System.out.println("================================");


 }}
 
 
 
