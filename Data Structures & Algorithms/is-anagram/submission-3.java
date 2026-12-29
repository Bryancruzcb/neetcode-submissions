class Solution {
    public boolean isAnagram(String s, String t) {
        Map <Character, Integer> seen = new HashMap<>();

        if(s.length() != t.length()){
            return false;
        }
        for(int i = 0; i < s.length(); i++){
            char one = s.charAt(i);
            int current = seen.getOrDefault(one,0);
            seen.put(one,current + 1);

            char two = t.charAt(i); 
            int current2 = seen.getOrDefault(two,0);
            seen.put(two, current2 - 1);            
        }

        for(int count : seen.values()){
            if(count != 0){
                return false;
            }
        }
        return true;
    }
}
