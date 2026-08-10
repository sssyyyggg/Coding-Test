class Solution {
    public int solution(int[] num_list) {
        boolean a = true;
        int q = 0;
        int w = 0;
        for(int i = 0; i < num_list.length; i++){
            if(a){
                q += num_list[i];
                a = false;
            } else{
                w += num_list[i];
                a = true;
            }
        }
        if(q > w){
            return q;
        } else {
            return w;
        }
    }
}