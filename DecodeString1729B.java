import java.util.Scanner;

public class DecodeString1729B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int q = sc.nextInt();
        while(q-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
            int[] arr = new int[n];
            for(int i = 0; i < n; i++) {
                arr[i] = s.charAt(i) - '0';
            }
            StringBuilder sb = new StringBuilder();
            for(int i = n - 1; i >= 0; i--) {
                int num;
                if(arr[i] == 0) {
                    num = arr[i - 2] * 10 + arr[i - 1];
                    i -= 2;
                } else {
                    num = arr[i];
                }
                char ch = (char) ('a' + num - 1);
                sb.append(ch);
            }
            sb.reverse();
            System.out.println(sb);
        }
    }
}
