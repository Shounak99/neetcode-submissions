class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map=new HashMap<>();
        for(String str:strs){
            Integer[] freq=new Integer[26];
            Arrays.fill(freq,0);
            for(char c:str.toCharArray()){
                freq[c-'a']++;
            }
            String key=Arrays.toString(freq);
            if(!map.containsKey(key)){
                map.put(key,new ArrayList<>());
            }
            map.get(key).add(str);
        }
        List<List<String>> result=new ArrayList<>();

        for(List<String> value:map.values()){
            result.add(value);
        }
        return result;
    }
}
