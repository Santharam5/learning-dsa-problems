import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] arr={1,3,4,5,6};
        List<Integer> indexRange=new ArrayList<>();
        int max=arr[0];
        int curentsum=arr[0];
        for(int i=1;i<arr.length;i++){
            curentsum=Math.max(arr[i],curentsum+arr[i]);
            max=Math.max(max,curentsum);
        }
        System.out.println("Maximum array is "+max);
    }
}