import java.util.*;

public class StringBuilder_B {
public static void main(String[] args) {

//StringBuilder
StringBuilder sb = new StringBuilder("Hello");
sb.append(" Java.");
System.out.println(sb +"\"append()\" has been used, to add \"Java\"");

//Append ======> apend()
sb.append(" World. ");
System.out.println(sb);

// insert(position, text) ==> insert text at a position
StringBuilder sb1 = new StringBuilder("I like animals");
System.out.println(sb1 + ". Real string");
sb1.insert(7, "all ");
System.out.println(sb1 +". \"insert(x, replacement)\", been used to insert in middle of the sentence.");
sb1.replace(11, 19, "birds");
System.out.println(sb1 +". \"replace(x, y)\", been usde to replace \"animals with birds.");
sb1.delete(7, 11);
System.out.println(sb1 +". \"delete(x, y)\", been used to delete \"all\".");
//reverse()---> reverse the order of characters
sb1.reverse();  
System.out.println(sb1 +". \"reverse()\" been used.");

//toString()---> to turn StringBuilder in normal String, to use String methods, like toUpperClass() etc
StringBuilder sb2 = new StringBuilder("Let's");
sb2.append(" Start");
String toNormal = sb2.toString();
System.out.println(toNormal.toUpperCase() +". Converted to normal String from StringBuilder, using \"toString()\".");

 }
}
