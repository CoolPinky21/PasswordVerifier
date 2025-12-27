 /*
  Ashley Palmer
July 2025
Chapter 9
*/
import java.util.*;
public class PasswordVerifier{
   static Scanner scanner = new Scanner(System.in);
   public static boolean check(String password){
   //declare variables
      boolean digit = false;
      boolean upper = false;
      boolean lower = false;
      //need at least 6 characters
      if (password.length() < 6)
         return false;
      //convert to a list
      char[] characters = password.toCharArray();
      for(int i = 0; i < password.length(); i++){
         if (Character.isDigit(characters[i]))
            digit = true;
         if (Character.isLowerCase(characters[i]))
            lower = true;
         if (Character.isUpperCase(characters[i]))
            upper = true;
      }
      //check it all character requirements are met
      if ((digit && lower) && upper)
         return true;
      else
         return false;
   }
   public static void main(String[] args){
   //get the password
      System.out.print("Enter a password: ");
      String password = scanner.nextLine();
      //check the password
      boolean verify = check(password);
      //say if it is valid or not
      if (verify == true)
         System.out.println("The password is valid");
      else
         System.out.println("The password is invalid");
      scanner.close();
   }
}