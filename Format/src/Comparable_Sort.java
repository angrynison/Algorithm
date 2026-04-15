import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.StringTokenizer;

//정렬 대상 클래스 내부 - 한클래스당 하나의 정렬 기준만 정의할 수 있음
class Score implements Comparable<Score> {
    int english;
    int math;
    public Score(int english, int math) {
        this.english = english;
        this.math = math;
    }

    //this.math - o.math 는 오름차순
    //0.math - this.math 는 내림차순
    //this 딱 박아두고 Score o가 들어오면서 비교함
    @Override
    public int compareTo(Score o) {
        if (this.english == o.english) {
            return this.math - o.math;
        }
        return this.english - o.english;
    }
    
    public void print_string(Score s) {
        System.out.println("영어점수는" + s.english + " 수학점수는" + s.math + "입니다");
    }
    
}

public class Comparable_Sort {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());

        ArrayList<Score> list = new ArrayList<Score>();
        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            list.add(new Score(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken())));
        }

        Collections.sort(list);
        for (Score s : list) {
            s.print_string(s);
        }
    }
}
