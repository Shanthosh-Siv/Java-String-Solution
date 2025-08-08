import java. util.*;
public class pattern {
    public static void main(String[] args){
        String str ="aabbccd";
        int count =1;
        StringBuilder res =new StringBuilder();
        for(int i=1;i<str.length();i++){
            if(str.charAt(i)==str.charAt(i-1)){
                count++;
            }
            else{
                res.append(str.charAt(i-1)).append(count);
                count=1;

            }
        } res.append(str.charAt(str.length()-1)).append(count);
        System.out.println(res.toString());
    }
}
