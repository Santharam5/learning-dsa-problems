//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] input= new int[]{1,2,4,1,2,1,1,1};
        int maxcount=0;
        int maxfrequency=input[0];
        for (int j : input) {
            int count = 0;
            for (int k : input) {
                if (j == k) count++;
            }
            if(count>maxcount){
                maxcount=count;
                maxfrequency=j;
            }


        }
        System.out.println(maxcount);
        System.out.println(maxfrequency);
    }
}