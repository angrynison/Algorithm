import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.StringTokenizer;

class Edge {
    int endNode;
    int val;

    public Edge(int endNode, int val) {
        this.endNode = endNode;
        this.val = val;
    }
}



public class ArrayList2D_Graph {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int node = Integer.parseInt(st.nextToken());
        int edge = Integer.parseInt(st.nextToken());

        ArrayList<Edge> [] list = new ArrayList[edge];

        //edge 갯수만큼 저장해야됨 생각해보셈
        for (int i = 0; i < edge; i++) {
            list[i] = new ArrayList<Edge>();
        }

        //edge 갯수만큼 해야됨 생각해보셈
        for (int i = 0; i < edge; i++) {
            st = new StringTokenizer(br.readLine());
            int s = Integer.parseInt(st.nextToken());
            int e = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            list[s].add(new Edge(e, v));
        }
        
    }
}
