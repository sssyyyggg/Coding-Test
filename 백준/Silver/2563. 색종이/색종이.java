import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int line = Integer.parseInt(br.readLine());
        boolean[][] check = new boolean[100][100];
        
        int count = 0;
        
        for(int i = 0; i < line; i++){
            StringTokenizer st = new StringTokenizer(br.readLine());
        
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            
            for(int k = 0; k < 10; k++){
                for(int j = 0; j < 10; j++){
                    
                    if(check[a+k][b+j]){
                        count++;
                    }
                    
                    check[a+k][b+j] = true;
                }
            }
        }
        
        int answer = (line * 100) - count;
        System.out.print(answer);
        
    }
}