import java.util.*;
public class regex {
    public static void main(String[] args){
        String str1="he?llo";
        String str2="hllo";
        if(str2.matches(str1)){
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }
    }
}
