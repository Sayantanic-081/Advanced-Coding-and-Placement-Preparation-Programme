import java.util.*;

public class CyclicSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.next();
        int n=s.length();

        String t=s+s;  

        Set<Character> set = new HashSet<>();
        int left=0,maximum=0, current=0;

        for (int right=0;right<2*n;right++) {
            char ch=t.charAt(right);

           
            while (set.contains(ch) || (right - left + 1) > n) {
                char lch= t.charAt(left);
                set.remove(lch);
                current-=(lch - 'a' + 1);
                left++;
            }

            set.add(ch);
            current+=(ch - 'a' + 1);

            maximum=Math.max(maximum,current);
        }

        System.out.println(maximum);
        sc.close();
    }
}