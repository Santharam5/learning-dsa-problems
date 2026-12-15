import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
     int[] input={1,2,3,1,1,2};
     int n=input.length;
     int threshold=n/3;
     HashMap<Integer,Integer> hashMap=new HashMap<>();
     for (int num:input){
    hashMap.put(num,hashMap.getOrDefault(num,0)+1);
     }

        for(int key:hashMap.keySet()){
           if(hashMap.get(key)>threshold) System.out.println();
        }
    }
}