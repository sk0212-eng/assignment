import java.util.Scanner;//importing the scanner class from the java util package.

public class Basic_Calculator{
public static void main(String[] args){

Scanner sc = new Scanner(System.in);//creating a new object sc from the scanner class so that the system now takes inputs via this object.

System.out.print("Enter the first number:");//without ln the cursor will stay on the same line.
float number1 = sc.nextFloat();//sc.float takes float input from user.

System.out.print("Enter the second number:");
float number2 = sc.nextFloat();

float addition = number1+number2;
float subtraction = number1-number2;
float multiplication = number1*number2;

float division;
if(number2!=0){
division = number1/number2;
}
else{
System.out.println("Division by zero is not allowed");
sc.close();//closes scanner properly, this is a good practice;
return ;
}
System.out.println("The addition,subtraction,multiplication and division of the two numbers " +number1+" and "+number2+" is respectively " +addition+","+subtraction+","+multiplication+"and"+division+".");
sc.close();
}
}