import java.util.Scanner;

public class SkiResort1840C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            int n = sc.nextInt();
            long k = sc.nextLong(), q = sc.nextLong();
            int[] arr = new int[n];
            for(int i = 0 ; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            long answer = 0, len = 0;
            for(int i : arr) {
                if(i <= q) len++;
                else {
                    if(len >= k) {
                        answer += (len - k + 2) * (len - k + 1) / 2;
                    }
                    len = 0;
                }
            }
            if(len >= k) {
                answer += (len - k + 2) * (len - k + 1) / 2;
            }
            System.out.println(answer);
        }
    }
}
