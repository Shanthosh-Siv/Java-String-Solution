import java.util.*;
public class compression {
    public static void main(String [] args){
        String str ="";
        int count =1;
        StringBuilder str1=new StringBuilder();
        if(str.isEmpty()){
            System.out.println("Empty");
        }
        else{
        for(int i=1;i<str.length();i++){
              char ch = str.charAt(i);
              if(ch==str.charAt(i-1)){
                count++;

              }
              else{
                   str1.append(str.charAt(i-1)).append(count);
                   count=1;
              }
        str1.append(str.charAt(str.length()-1)).append(count);
        }
        System.out.println(str1);}

    }
}
