public class Statements_B {
public static void main(String[] args) {
int timeToPlay = 16;
int timeNow = 20;
//if Statement
if ( timeToPlay >= timeNow) {
System.out.println("Yipiie!, let\'s go play and have some fun.....");
}
//else
else {
System.out.println("Not now, Go complete all your work first");
}
System.out.println("==========================================");

//else-if
String weather = "cold"; // sunny, rainy, cold
if (weather =="sunny") {
System.out.println("Bring cap.");
} else if(weather =="rainy") {
System.out.println("Bring an umbrella");
} else {
System.out.println("Bring quilt");
}
System.out.println("==========================================");
 
String print = (weather=="sunny") ? "Bring Water." :
               (weather=="rainy")? "Bring Rain-coat." : 
               "Bring Shawls, jackets"; 
System.out.println(print);
System.out.println("==========================================");
//Nested if
boolean haveVechile = true;
if (weather=="sunny") {
System.out.println("Let's go to hill station");
String print1 = (haveVechile ==false)? "Book Vechile." : "Tank Full";
} 
else if (weather=="rainy") {
System.out.println("Let's go fir fishing");
String print1 = (haveVechile ==false)? "Book Vechile." : "Tank Full";
}
else {
System.out.println("Let's go for Sauna");
String print1 = (haveVechile ==false)? "Book Vechile." : "Tank Full";
}

System.out.println("===========================================");

 }
}
