import java.util.*;
public class hashset {
    public static void main(String[] args){
        HashMap<String,Integer> map = new HashMap<>();
        map.put("A",1);
        map.put("B",2);
        map.put("C",3);
        int max=0;
        String ch="";
        for(String key:map.keySet()){
           // System.out.println(key+" "+map.get(key));
           int value =map.get(key);
        if(max<value){
            max=value;
            ch=key;
        }
    }System.out.println(max+ch);
}}
