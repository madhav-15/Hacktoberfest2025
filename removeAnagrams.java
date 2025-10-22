class Solution {
    public List<String> removeAnagrams(String[] words) {
        ArrayList<String> list = new ArrayList<>();
        list.add(words[0]);

        for(int i = 1; i < words.length; i++){
            if(!isAnagram(words[i], words[i-1])){
                list.add(words[i]);
            }
        }
        return list;
    }
    private boolean isAnagram(String s1, String s2){
        HashMap<Character, Integer> map = new HashMap<>();

        for(char ch : s1.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for(char ch : s2.toCharArray()){
            if(!map.containsKey(ch)){
                return false;
            } else {
                map.put(ch, map.get(ch) - 1);
                if(map.get(ch) == 0){
                    map.remove(ch);
                }
            }
        }
        if(map.size() > 0){
            return false;
        }
        return true;
    }
}
