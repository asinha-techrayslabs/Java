import java.util.*;

public class String_B { 
public static void main(String[] args) {
//Strings

String salutation = "  Namaste , Everyone  ";
//String methods --->
String txt = "Cloudy Weather, with heavy rain. Looks like there is no Sun. But, Yeah somethings are there, even if you can't see right now. So, wait for the Sun, the ripping fruit, the breeze to go the way I want.";
System.out.println("Passage is: " +txt);
System.out.println("Length of Passage is : " +txt.length());

String t1 = "Hello World";
System.out.println(t1.toUpperCase() +t1 + ". Converted to UpperCase");
System.out.println(t1.toLowerCase() +t1 + ". Converted to LowerCase");

System.out.println(txt.indexOf("Sun") + ": index of \"Sun\" in Passage.");
System.out.println(txt.charAt(47) + ": on \"47th\" index in Passage.");
System.out.println(txt.charAt(106) + ": on \"106th\" index in Passage.");

String t2 = "Hiii";
String t3 = "Hiii";
String t4 = "H i";
System.out.println("t2 equals t3: " +t2.equals(t3) + ". t2 is: " +t2 +", t3 is: " +t3);
System.out.println("t3 equals t4: "+t3.equals(t4) +". t3 is: " +t3 +", t4 is: " +t4);
//Remove WhiteSpace ====> trim()
System.out.println("Before: [" + salutation + "]");
System.out.println("After: [" + salutation.trim() + "]");

 
 //Concatenation with "+"
 //concat()
 
 System.out.println(salutation.concat(t1));
 String concatResult = salutation.concat(t1).concat(t2);
 System.out.println(concatResult);
  }
}
