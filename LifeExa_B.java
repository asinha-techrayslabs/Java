public class LifeExa_B {
public static void main(String[] args){
int myAge = 25;
int votingAge = 18;
System.out.println(myAge >= votingAge);

//Better Approach
if (myAge >= votingAge) {
System.out.println("Old enough to vote!");
} else {
System.out.println("Not old enough to vote.");
}
 }
}
