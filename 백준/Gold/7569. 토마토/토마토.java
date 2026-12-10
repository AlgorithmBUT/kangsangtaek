import java.io.*;
import java.util.*;

public class Main {
	
	static class Tomato {
		int x;
		int y;
		int z;
		
		Tomato (int x, int y, int z) {
			this.x = x;
			this.y = y;
			this.z = z;
		}
	}
	
	static int[][][] tomatos;
	static int N, M, H;
	static int answer;
	
	static int[] dx = { -1, 1, 0, 0, 0, 0 };
	static int[] dy = { 0, 0, -1, 1, 0, 0 };
	static int[] dz = { 0, 0, 0, 0, 1, -1 };
	
	static Queue<Tomato> q = new ArrayDeque<>();

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		M = Integer.parseInt(st.nextToken());
		N = Integer.parseInt(st.nextToken());
		H = Integer.parseInt(st.nextToken());
		tomatos = new int[M][N][H];
		
		for (int z = 0; z < H; z++) {
			for (int y = 0; y < N; y++) {
				st = new StringTokenizer(br.readLine());
				for (int x = 0; x < M; x++) {
					tomatos[x][y][z] = Integer.parseInt(st.nextToken());
					
					if (tomatos[x][y][z] == 1) {
						q.offer(new Tomato(x, y, z));
					}
				}
			}
		}
		
		answer = 0;
		
		bfs();
		
		System.out.println(isRipe() ? answer - 1 : -1);
	}

	static void bfs() {
		while (!q.isEmpty()) {
			Tomato cur = q.poll();
			int x = cur.x;
			int y = cur.y;
			int z = cur.z;
			
			for (int i = 0; i < 6; i++) {
				int nx = x + dx[i];
				int ny = y + dy[i];
				int nz = z + dz[i];
				
				if (nx < 0 || nx >= M || ny < 0 || ny >= N || nz < 0 || nz >= H) continue;
				if (tomatos[nx][ny][nz] != 0) continue;
				
				tomatos[nx][ny][nz] = tomatos[x][y][z] + 1;
				q.offer(new Tomato(nx, ny, nz));
			}
		}
	}
	
	static boolean isRipe() {
		for (int x = 0; x < M; x++) {
			for (int y = 0; y < N; y++) {
				for (int z = 0; z < H; z++) {
					if (tomatos[x][y][z] == 0) return false;
					
					answer = Math.max(answer, tomatos[x][y][z]);
				}
			}
		}
		
		return true;
	}
}
