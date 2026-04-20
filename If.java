import java.util.Scanner;
public class If{
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
System.out.print("Please enter your age: ");
int age = scanner.nextInt();
String ageGroup = getAgeGroup(age);
System.out.println(ageGroup);
scanner.close();
}
public static String getAgeGroup(int age) {
if (age < 13) {
return "You are a Child";
} else if (age >= 13 && age <= 19) {
return "You are a Teenager";
} else if (age >= 20 && age <= 64) {
return "You are an Adult";
} else {
return "You are a Senior";
}
}
}
}
