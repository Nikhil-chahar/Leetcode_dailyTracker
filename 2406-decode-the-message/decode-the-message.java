class Solution {
    public String decodeMessage(String key, String message) {
        char al = 'a';
        HashMap<Character,Character> map = new HashMap<>();

        for(char ch : key.toCharArray()){
            if(map.containsKey(ch) || ch == ' '){
                continue;
            }
            map.put(ch,al);
            al=(char)((int)al+1);
        }
        System.out.print(map);

        String ans = "";
        for(char ch : message.toCharArray()){
            if(ch == ' '){
                ans += ' ';
            }else{
                ans += map.get(ch);
            }
        }
        return ans;
    }
}