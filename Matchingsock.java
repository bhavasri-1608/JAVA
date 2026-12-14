import java.util.*;
public class Matchingsock {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of elements in the array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        HashSet<Integer> set = new HashSet<>();
            int pairs=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            if(set.contains(arr[i])){
                pairs++;
                set.remove(arr[i]);
            }else{
                set.add(arr[i]);                

            }
        }
         System.out.println("Number of pairs: " + pairs);
           sc.close();
    }

}
