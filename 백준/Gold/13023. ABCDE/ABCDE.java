import java.io.*;
import java.util.*;

public class Main {
	
	static List<Integer>[] graph;
	static boolean[] visited;
	static int answer = 0;

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int M = Integer.parseInt(st.nextToken());
		
		graph = new ArrayList[N];
		visited = new boolean[N];
		
		for (int i = 0; i < N; i++) {
			graph[i] = new ArrayList<>();
		}
		
		for (int i = 0; i < M; i++) {
			st = new StringTokenizer(br.readLine());
			
			int a = Integer.parseInt(st.nextToken());
			int b = Integer.parseInt(st.nextToken());
			
			graph[a].add(b);
			graph[b].add(a);
		}
		
		for (int i = 0; i < N; i++) {
			dfs(i, 1);
			
			if (answer == 1) break;
		}
		
		System.out.println(answer);
	}
	
	static void dfs(int cur, int depth) {
		if (depth == 5) {
			answer = 1;
			return;
		}
		
		visited[cur] = true;
		
		for (int next : graph[cur]) {
			if (visited[next]) continue;
			
			dfs(next, depth + 1);
			
			if (answer == 1) return;
		}
		
		visited[cur] = false;
	}

}
