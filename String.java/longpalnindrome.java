import java.util.*;
public class longpalnindrome {
    public static boolean ispalindrome (String s){
         String s1=new StringBuilder(s).reverse().toString();
         return s.equals(s1);
    }
    
    public static String lengths (String ss){
        String longest ="";
        //int num=longest.length();
        for(int i=0;i<ss.length();i++){
            for(int j=i+1;j<ss.length();j++){
                String str=ss.substring(i,j);
                if (ispalindrome(str)&&str.length()>longest.length()){
                               longest=str;
                               
                }
            }
        }return longest;
    }
    public static void main(String[] args){
       String pali="abccbafghijk";
       String res=lengths(pali);
       int num=res.length();
       System.out.println(num);
    }



}
