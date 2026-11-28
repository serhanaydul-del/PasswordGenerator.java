import java.util.Scanner;
import java.security.SecureRandom;

    public class PasswordGenerator{
        private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
        private static final String DIGITS    = "0123456789";
        private static final String SYMBOLS  = "!@#$%^&*()-_=+[]{};:,.<>?";
    public static void main(String[] args){
        
        Scanner input=new Scanner(System.in);
        
        int length;
        
            do{
                System.out.println("Please enter the length of password:");
                length=input.nextInt();
                input.nextLine();
            }while(!isValidLength(length));
        boolean upper = askYesNo(input, "is it included uppercase letter? (y/n): ");
    
        boolean lower = askYesNo(input, "is it included lowercase letter? (y/n): ");
    
        boolean digit = askYesNo(input, "is it included digits? (y/n): ");
    
        boolean symbol = askYesNo(input, "is it included symbols? (y/n): ");
        String pool=buildPool(upper, lower, digit, symbol);
        System.out.println(generatePassword(pool, length));
        
}
private static boolean isValidLength(int length){
    if(length>=8){
        return true;
    }
    else{
        System.out.println("Password length must be greater than 8");
        return false;
    }
}
private static boolean askYesNo(Scanner sc, String prompt) {
    while (true) {
        System.out.print(prompt);
        String input = sc.nextLine().trim().toLowerCase();
        
        if (input.equals("y")) {
            return true;
        }
        if (input.equals("n")) {
            return false;
        }
        
        System.out.println("Invalid choice. Please enter 'y' or 'n'.");
    }
}
private static String buildPool(boolean upper,boolean lower,boolean digit,boolean symbol){
    String pool="";
    if(upper){
        pool=pool+UPPERCASE;
    }
    if(lower){
        pool=pool+LOWERCASE;
    }
    if(digit){
        pool=pool+DIGITS;
    }
    if(symbol){
        pool=pool+SYMBOLS;
    }
    
    if(pool.isEmpty()){
        pool=UPPERCASE+LOWERCASE+DIGITS+SYMBOLS;
    }
    return pool;
}
private static String generatePassword(String pool,int length){
    SecureRandom random=new SecureRandom();
    String password="";
    for(int i=0;i<length;i++){
        int randomIndex=random.nextInt(pool.length());
        password=password+pool.charAt(randomIndex);

    }
    return password;

}

    





}




