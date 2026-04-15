import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.StringTokenizer;

//시간 초과의 원인을 찾아 해결하기
public class FastIO {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        int val1 = sc.nextInt();
        System.out.println(val1);

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int val2 = Integer.parseInt(st.nextToken());
        int val3 = Integer.parseInt(st.nextToken());
        System.out.println(val2);
        System.out.println(val3);

        st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        System.out.println(n);

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            System.out.println(x + " " + y);
        }



    }
}
