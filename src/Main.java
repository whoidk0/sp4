import java.util.*;
public class Main {
    public static void main(String[] args) {
        int n = 1000;
        int [] a = new int[n];
        Random random = new Random();
        for (int i = 0; i < n; i++){
            a [i] = random.nextInt(0, 10000);
        }
        long R = -1;
        for (int i = 0; i < n; i++){
            for ( int b = 0; b < n && b != i; b++){
                for (int e = 0; e < n && e != i && e != b; e++){
                    if(a[i] == a[b] * a[e] && a[i] % 14 == 0 && a[i] > R){
                        R = a[i];
                        System.out.println(R + " = "+ a[b] + " * " + a[e]);
                    }
                }
            }
        }
        System.out.println(R);
    }
}