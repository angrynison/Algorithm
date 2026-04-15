import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.StringTokenizer;

class Scores {
    int english;
    int math;

    Scores(int english, int math) {
        this.english = english;
        this.math = math;
    }

    public void print_string(Scores s) {
        System.out.println("영어점수는" + s.english + " 수학점수는" + s.math + "입니다");
    }
}

//Comparator 안에 데이터 필드를 작성하지말자
class ScoreComparator implements Comparator<Scores> {
    
    //o1과 o2를 바꾸면 내림차순 정렬이 된다, 현재는 오름차순 정렬
    @Override
    public int compare(Scores o1, Scores o2) {
        if (o1.english == o2.english) {
            return o1.math - o2.math;
        }

        return o1.english - o2.math;
    }

}


public class Comparator_Sort {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        ArrayList<Scores> list = new ArrayList<Scores>();

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            list.add(new Scores(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken())));
        }

        Collections.sort(list,new ScoreComparator());

        for (Scores s : list) {
            s.print_string(s);
        }


    }
}
