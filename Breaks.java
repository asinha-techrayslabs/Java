public class Breaks {
public static void main(String[] args) {
//break
for(int num = 0; num < 10; num++) {
if(num==4) {
break;}
System.out.println(i);
}
//Continue
for(int num = 0; num < 6; num++) {
if(num==2) {
continue;
} 
if(num==4) {
break;
}
System.out.println(num);}
//Break & Continue
for(int i = 0; i < 6; i++) {
if (i == 2) {
continue;
}
if(i==4) {
break;
}
Sytsem.out.println(i);
}
//Break & Continue in While Loop
int i = 0;
while(i < 10) {
System.out.println(i);
i++;
if(i==4) {
break;
}}
//continue
while(i < 10) {
if(i==4) {
i++;
continue;
}
System.out.println(i);
i++;
}
//Real-life Example
int[] numbers = {3, -1, 7, 0, 9};
for(int n : numbers) {
if (n<0){
continue;  //skip -ve numbers
}
if(n==0) {
break; //stop loop when zero is found
}
System.out.println(n);
}

}}
