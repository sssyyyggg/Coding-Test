import java.util.HashMap;

class Solution {
    public String solution(String[] participant, String[] completion) {
        HashMap<String, Integer> p = new HashMap<>();
        
        for(int i = 0; i < participant.length; i++){
            p.put(participant[i], p.getOrDefault(participant[i],0)+1);
        }
        
        for(int i = 0; i < completion.length; i++){
            p.put(completion[i], p.get(completion[i])-1);
        }
        
        for(String name : p.keySet()){
            if(p.get(name) != 0){
                return name;
            }
        }
        
        return null;
    }
}