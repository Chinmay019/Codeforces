import java.util.Scanner;

public class FavoriteSequence1462A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for(int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            int[] ans = new int[n];
            int i = 0, left = 0, right = n - 1;
            while(i < n) {
                ans[i] = arr[left];
                left++;
                if(i + 1 < n) {
                    ans[i + 1] = arr[right];
                    right--;
                }
                i += 2;
            }
            for (int g : ans) {
                System.out.print(g + " ");
            }
            System.out.println();
        }
    }
}
