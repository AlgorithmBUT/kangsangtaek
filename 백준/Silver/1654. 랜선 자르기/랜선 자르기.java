import java.io.*;
import java.util.*;

public class Main {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		int K = Integer.parseInt(st.nextToken());
		int N = Integer.parseInt(st.nextToken());
		
		int[] cables = new int[K];
		
		long max = 0;
		long min = 1;
		
		for (int i = 0; i < K; i++) {
			int cable = Integer.parseInt(br.readLine());
			max = Math.max(max, cable);
			cables[i] = cable;
		}
		
		long answer = 0;
		
		while (max >= min) {
			long mid = (max + min) / 2;
			long count = 0;
			
			for (int i = 0; i < K; i++) {
				count += cables[i] / mid; 
			}
			
			if (count >= N) {
				answer = mid;
				min = mid + 1;
			} else {
				max = mid - 1;
			}
		}
		
		System.out.println(answer);
	}

}
