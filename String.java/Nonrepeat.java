
import java.util.*;
public class Nonrepeat
{
	public static void main(String[] args) {
		String str="swiss";
		LinkedHashMap<Character,Integer> map=new LinkedHashMap<>();
		for(char ch:str.toCharArray()){
		    map.put(ch,map.getOrDefault(ch,0)+1);
		}
		for(Map.Entry<Character,Integer> map1 :map.entrySet()){
		    if(map1.getValue()==1){
		        System.out.println(map1.getKey()+" "+map1.getValue());
		        
		    }
		}
		
		
		
		
		
		}
	}


