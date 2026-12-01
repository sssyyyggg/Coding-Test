import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        a:
        for(int i = 0; i < n; i++){
            
            String s = br.readLine();
            Stack<Character> st = new Stack<>();
            
            if(s.charAt(0) == ')'){
                    System.out.println("NO");
            } else {
                for(int j = 0; j < s.length(); j++){
                    if(s.charAt(j) == '('){
                        st.push(s.charAt(j));    
                    } else {
                        if(st.size() > 0){
                            st.pop();
                        } else {
                            System.out.println("NO");
                            continue a;
                        }
                    }
                }
                if(st.isEmpty()){
                    System.out.println("YES");
                } else {
                    System.out.println("NO");
                }
            }
            
        }
    }
}