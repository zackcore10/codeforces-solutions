import java.util.*;
public class Main{
    public static void main(String[] args){
        int t,n;
        Scanner sc = new Scanner(System.in);
        t = sc.nextInt();
        while(t -- > 0){
            n = sc.nextInt();
            if(n < 4){
                System.out.println(-1);
            }
            else{
                for(int i = 4; i >= 1; i--){
                    System.out.print(i + " ");
                }
                for(int i = 5; i <= n; i++){
                    System.out.print(i + " ");
                }
                System.out.println();
            }
        }
    }
}