public class LifeExa_B1 {
public static void main(String[] args) {
//Examples for Conditional Statements && Logical Operators
int doorCode = 4448880;
if (doorCode ==4448881) {
System.out.println("Correct code. The door is openning, please step-a-side");
} else { 
System.out.println("Wait, u theif.....I'm calling to Police,...\n Just u wait\n Wait did u actually forgot the password...");
}
System.out.println("=====================");
//If number is +ve or -ve
int givenNum = 10;
if(givenNum < 0) {
System.out.println("Given Value is negative");
} else if (givenNum > 0 ) {
System.out.println("Given Value is positive");
} else {
System.out.println("Given value is 0");
}
System.out.println("=====================");
//Old enough to vote or not
int voterAge = 35;
int votingAge = 18;
if(voterAge < votingAge) {
System.out.println("Need to wait, to be old enough to vote. \nAs, voting age is 18.");
} else {
System.out.println("Go Vote, for the better of our Country.");
} 
System.out.println("================================");

//can vote only if there are that country citizen.
String canVote = (voterAge>=votingAge) ? " Go Vote" : "Wait to be able to vote";
boolean isCitizen =true;
if (canVote == " Go Vote") {
System.out.println("go vote, but first let me check, if u have citizenShip of   this country");
if (isCitizen) {
System.out.println(" go go, give Vote");
} else { System.out.println("Kindly, visit your country, and do voting there.");
}} else  {
System.out.println("Not old enough to vote.");
} 
System.out.println("===========================");
//Logical operator: System Access Control Example
boolean isLoggedIn = true;
boolean isAdmin = false;
int securityLevel = 3;   // 1= highest

if (isLoggedIn &&(isAdmin || securityLevel <= 2)) {
System.out.println("Access granted");
} else {
System.out.println("Access denied");
}
System.out.println("===========================");

 }
}
