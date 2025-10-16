import java.util.Scanner;

public class ch6 {

    public static void main(String[] args) {
        // Testing...
        String msg = "I have a pen, I have a apple";
        System.out.println(ppap(msg));
        System.out.println(isPalindrome("!tacocat!"));
        System.out.println(isPalindrome("tai!!ocat"));
        System.out.println(isPalindrome("A man, a plan, a canal: Panama."));
        System.out.println(convertToBinary(23));
        System.out.println(pigLatin("I love starcraft"));
        
    }
    
    public static String ppap(String str) {
        return "Uh!" + str.substring(str.lastIndexOf(" ") ) + " " + str.substring(9, str.indexOf(","));
    } 
    
    public static boolean isPalindrome(String str) {
        String res = "";
        String old = "";
        String nonLetters = ",.:;()[]{}!@#$%^&* ";
        
        for (int i = str.length(); i > 0; i--) {
            if (!nonLetters.contains(str.substring(i-1, i))) res += str.charAt(i-1);
        }
        
        for (int i = 0; i < str.length(); i++) {
            if (!nonLetters.contains(str.substring(i, i+1))) old += str.charAt(i);
        }
        
        res = res.toLowerCase();
        old = old.toLowerCase();
        
        System.out.println(res);
        System.out.println(old);
        return res.equals(old);
    }
    
    public static String convertToBinary(int num) {
        String a = "";
        while (num != 0) {
            a += num%2;
            num = num/2;
        }
        String res = "";
        //reverse res
        for (int i = a.length()-1; i >= 0; i--) {
            res += a.charAt(i);
        }
        
        return res;
    }
    
    public static String pigLatin(String msg) {
        String res = "";
        int i = 0;
        
        while (msg.indexOf(" ") >= 0) {
            String word = msg.substring(0, msg.indexOf(" "));
            res += pigWord(word) + " ";
            msg = msg.substring(msg.indexOf(" ")+1);
        }
        
        res += pigWord(msg);
        return res;
            
        }
        
    
    public static String pigWord(String str) {
        if (str.length() <= 2) return str;
        else {
            return str.substring(1) + str.charAt(0) + "ay";
        }
        
    }
    
    
    
    
    
    
}