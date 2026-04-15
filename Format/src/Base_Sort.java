import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.StringTokenizer;

public class Base_Sort {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int [] arr = new int[n];
        ArrayList<Integer> list = new ArrayList<>();

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            list.add(arr[i]);
        }

        // 오름차순 정렬
        Arrays.sort(arr);
        Collections.sort(list);
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
        for (int i = 0; i < n; i++) {
            System.out.println(list.get(i));
        }

        // negate(arr);
        Collections.reverse(list);
        for (int i = 0; i < n; i++) {
            System.out.println(list.get(i));
        }

    }
}
