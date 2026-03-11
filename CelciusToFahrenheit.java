import java.util.Scanner;
 
 public class CelciusToFahrenheit{
 public static void main(String[] args){
 Scanner sc = new Scanner(System.in);//making sc object for scanner class so that now the system takes in inputs from the user,
 System.out.print("Enter the temperature in degree Celcius:");
 float celcius = sc.nextFloat();
 float fahrenheitResult = celcius*((float)9/5)+32;
 System.out.println("The "+celcius+" celsius is "+fahrenheitResult+" fahrenheit.");
 sc.close();
 }
 }