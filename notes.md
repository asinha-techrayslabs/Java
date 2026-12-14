 # Java_ 
 
 Introduction:
 - High-level, class -based, object-oritnted programming language
 - Developed by Sun Microsystems --- 1995, now maintained by Oracle
 - Source code comppiled into bytecode, which runs on JVM.
 - General-purpose programming language, used to develop applications accross different platform and industries.
 
 - Features: OOP, Platform Independence, Robust and Secure, Multithreading and Concurrency.
 
 - Main.java
public class Main {
  public static void main(String[] args) {
    System.out.println("Hello World");
  } }
  - main() method, print(), println() etc...
  - Java Variables: 
  String, int(whole numbers, without decimals), float(numbers with decimals), char(single character), boolean(0,1 OR true, false)
  - Final Variables ==> not to overwrite existing values. Want to keep a variable's value constants, use"final" keyword. Means unchangeable and read-only.
  
  - Display Variable ==> 
  ex. String firstName = "Abcd";  String lastName = "Dobby"; String fullName = firstName+lastName;  Syso ("Hello" + fullName); Syso("h" + "" + fullName);
  
  - Java Identifiers: variables must be identified with unique names. Those unique names are "Identifiers".
  
  - Numbers: Primitive Number Types: 
  Integer Type: byte(-128..127), short(-32768..32767), int(-2147483647..2147483647), long(-9223372036854775808..9223372036854775807); Floating Point Type: float(f), double(d)
  - Boolean Data Types: Can only take 2 values "true" or "false".Mostly used for conditional testing.
  - Primitive data-type holds a value, but, non-primitives data-types can be "null".
  - Var ==> Intoduced in Java10(2018). Ex. var = 14, will take data-type automatically & accordingly.
  
  - Type Casting: Converting one data type into another.
  2 main types of type-casting: Widening Casting(automatic)--> converting smaller data type to large type size. No risk of losing information.;  Narrowing Casting(manual)--> converting a larger type to smaller type size by placing () in front of value. May result in data loss.
  - Java Operators: 
  Arithmetic Operators: +, -, *, /, %, ++(increment), --(decrement);{ ++x-> increment by 1}
  
  Assignment Operators: 
  A list of all assignment operators:
Operator	Example	Same As	
=	x = 5	x = 5	
+=	x += 3	x = x + 3	
-=	x -= 3	x = x - 3	
*=	x *= 3	x = x * 3	
/=	x /= 3	x = x / 3	
%=	x %= 3	x = x % 3	
&=	x &= 3	x = x & 3	
|=	x |= 3	x = x | 3	
^=	x ^= 3	x = x ^ 3	
>>=	x >>= 3	x = x >> 3	
<<=	x <<= 3	x = x << 3	

  Comparison Operators: 
  A list of all comparison operators:
Operator	Name	Example
==	Equal to	x == y	
!=	Not equal	x != y	
>	Greater than	x > y	
<	Less than	x < y	
>=	Greater than or equal to	x >= y	
<=	Less than or equal to	x <= y 

Logical Operators:
Logical operators are used to determine the logic between variables or values, by combining multiple conditions::
Operator	Name	Description	Example
&& 	Logical and	Returns true if both statements are true 	x<5 &&  x < 10	
|| 	Logical or Returns true if one of the statement is true	x<5 || x < 4	
! Logical not	Reverse the result,returns false if the result is true !(x<5 && x<10)
Bitwise Operators

- Java Operator Precedence: Java follows order of operations rules to decide which part to calculate first.
Order of Operations
Here are some common operators, from highest to lowest priority:
() - Parentheses
*, /, % - Multiplication, Division, Modulus
+, - - Addition, Subtraction
>, <, >=, <= - Comparison
==, != - Equality
&& - Logical AND
|| - Logical OR
= - Assignment

- Java Strings: Contains collection of characters, inside Double Quotes(" ").
Actually an objects, contains methods---> length(), toUpperCase(), toLowerCase(), indexOf(), charAt(), equals(),trim()--> remove whiteSpace
E.x. ---> Syso(VariableName.method()/indexOf("e"));
Concatenation in Sentences: concat(), 

- String Builder: 
  String that can be changed.Can add,insert, replace, delete, and reverse text.
  E.x. ---> StringBuilder sb = new StringBuilder(); sb.apend("Let\'s"); sb.append("Go"); Syso(sb);
 - Append(), insert(position, text), replace(start, end, text), delete(start, end), reverse(){reverse order of characters}
 Convert to String---> toString(), to turn StringBuilder into normal "String".

- Java Math ===> Methoda that allows to perform mathematical tasks on numbers
Math.max(x, y); Math.min(x,y); Math.sqrt(x); Math.abs(x)--> will return absolute(positive) value of x; Math.pow(x,y)--->will return value of: x^y; 
Rounding Method: Math.round(x)--->rounds to nearest integer like: 5.4-->5.0 & if 5.5-->6.0 ; Math.ceil(x)--->rounds up(returns the smallest integer greater than or equal to x); Math.floor(x)--->rounds down(returns the largest integer less than or equal to x).
Random Numbers: Math.random().... e.x: int randomNum =(int)(Math.random()*endNumber)
- Boolean Expression:like, true or false; on or off; yes or no. Can use "Comparison Operator", like===> >(greater than), ==(equal to). E.g: syso(10>9);
- Java Conditions & If Statements
Conditions: a<b; a<=b; a>b; a>=b; a==b; a!=b
Conditional Statements: if; else; else-if; switch;
Short Hand if...else =====> known as "ternary operator". 
syntax: variable = (condition) ? expressionTrue : expressionFalse;
Java Logical Operators in Condition: 
&& (AND) - all conditions must be true
|| (OR) - at least one condition must be true
! (NOT) - reverses a condition (true = false, false = true)
- Java Switch Case: writing many "if...else" statements, ca
- Java While Loop : Execute a block of code as long as specified condition is true.
  Syntax: while(condition) {
// Code block to be executed.
 }
 - For Loop: 
 Syntax: for (initialization; condition; update) {//code block to be executed}
 - Nested Loop: Place a loop inside another loop . "Inner loop & Outer Loop" 
- for-each loop =====> to loop through the elements in array.
Syntax: for(data-type variableName : arrayName){ //code to be executed}

ARRAYS: 

mooc.fi:    #Amrita@607
 
 
 
 
 
 
 
 
 ========================================================================
 From "baeldung.com"
 scriptfp for main method ==> used for compstibility between processors when working with floating values "public scriptfp static void main(String[] args)"
 -------------
final static synchronized scriptfp void main(final String[] args){}

