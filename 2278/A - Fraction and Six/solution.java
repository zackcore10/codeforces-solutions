import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            int m = sc.nextInt();
            String a = sc.next();
            String b = sc.next();
            if(m > n){
                System.out.println("NO");
            }
            else{
                int [] freq = new int[26];
                for(int i = 0; i < a.length(); i++){
                    freq[a.charAt(i) - 'a']++;
                }
                for(int i = 0; i < b.length(); i++){
                    freq[b.charAt(i) - 'a']--;
                }
                boolean f = true;
                if(freq['s' - 'a'] != 1 || freq['i' - 'a'] != 1 || freq['x' - 'a'] != 1){
                    f = false;
                }
                for(int i = 0; i < 26; i++){
                    if(i != 's' - 'a' && i != 'i' - 'a' && i != 'x' - 'a'){
                        if(freq[i] != 0){
                            f = false;
                            break;
                        }
                    }
                }
                if(f){
                    System.out.println("YES");
                }
                else{
                    System.out.println("NO");
                }
            }
            
        }
    }
}