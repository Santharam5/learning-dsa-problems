import java.util.HashSet;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] input={1,2,3,1,1,2,1};
        Set<Integer> hashSet=new HashSet<>();
        int n=input.length;
        int threshold=n/2;
        for (int i:input){
            int maxCount=0;
            for (int j:input){
                if(i==j){
                    maxCount++;
                }
            }
            if(maxCount>threshold && !hashSet.contains(i)){
                System.out.println(i);
                hashSet.add(i);
            }
        }
    }
}