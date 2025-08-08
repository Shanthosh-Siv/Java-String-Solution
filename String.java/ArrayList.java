import java.util.*;
public class ArrayList {
    public static void String(String[] args){
        String str ="abcdefghijklmnopqrstuvwxyz";
        int count=0;
        for(int i=65;i<=90;i++){
            int ch = str.charAt(i);
            for(int j=0;j<str.length();j++){
                if(ch==j){
                    count++;
                    break;
                }
            }
        }
        if(count==26){
            System.out.println("palindrome");
        }
        }
    }
