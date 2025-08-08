import java.util.*;
public class anagram {
    public static void main(String[] args){
        String str1="silent";
        String str2="silentsdfghj";
        char[] arr1=str1.toCharArray();
        char[] arr2=str2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        String s1=Arrays.toString(arr1);
        String s2=Arrays.toString(arr2);
        if(s1.equals(s2)){
            System.out.println("anagram");
        }
        else{
            System.out.println("Not");
        }
    }
}
