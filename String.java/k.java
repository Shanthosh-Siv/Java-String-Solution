import java.util.*;
public class k {
   public static String rep (String str1,String str2){
    for(char ch:str2.toCharArray()){
        str1=str1.replace(String.valueOf(ch),"");
    }return str1;
   }

   public static void main(String[] args){
     String s1="tiger";
     String s2="tri";
     String s3=rep(s1,s2);
     System.out.println(s3);
   }


}
