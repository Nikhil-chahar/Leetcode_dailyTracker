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
        // System.out.print(map);

        StringBuilder sb = new StringBuilder();
        for(char ch : message.toCharArray()){
            if(ch == ' '){
                sb.append(' ');
            }else{
                sb.append(map.get(ch));
            }
        }
        return sb.toString();
    }
}