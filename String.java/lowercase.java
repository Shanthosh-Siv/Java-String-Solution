//import java.util.*;

//import javax.annotation.processing.SupportedOptions;
public class lowercase {
    static String conversion(String str){
        String str1="";
        for(int i=0;i<str.length();i++){
            char ch =str.charAt(i);
            if(ch>=65 && ch<=90){
                //char ch1 = (char)ch ;
                str1 = str1+ch;
            }
            else{
                break;
            }

        }return str1;
    }
    public static void main(String [] args){
        String str1="Helo";
        System.out.println(conversion(str1));
    }

}
