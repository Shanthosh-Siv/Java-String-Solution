import java.util.*;
public class string {
    static int isvowel(String str){
        int count=0;
        String str1="";
           for(int i=0;i<str.length();i++){
              char ch1=str.charAt(i);
              if(ch1=='a'||ch1=='e'||ch1=='i'||ch1=='o'||ch1=='u'){
                count++;
              }
              else{
                str1=str1+ch1;
              }
           }
           //return new Object[]{count,str1};
           System.out.println(str1);
           return count;
           

           
    }
     public static void main(String[] args){
        String str3= "aeigu";
        System.out.println(isvowel(str3));
        
      
     }



}
