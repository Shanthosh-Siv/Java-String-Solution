import java.util.*;
public class frequency {
    public static void main(String[] args){
        String str ="Sssshanthosh";
        char [] arr = new char[256];
        for(int i =0;i<str.length();i++){
            char ch =str.charAt(i);
            arr[ch]++;
        }
        int max=0;
        char ch ='\0';
        for(int i=0;i<256;i++){
            if(arr[i]>max){
                max=arr[i];
                ch=(char)i;
            }
        }System.out.println(ch+"-"+max);
    }
}
