class Solution {
    public int minDeletion(String s, int k) {
        int fre[] = new int[26];
        int n = s.length();

        for(char ch : s.toCharArray()){
            fre[ch-'a']++;
        }

        // Arrays.sort(fre);
        List<Integer> ll = new ArrayList<>();
        
        for(int i=0;i<26;i++){
            if(fre[i] !=0){
                ll.add(fre[i]);
            }
            // System.out.print(fre[i]+" ");
        }
        Collections.sort(ll);
        System.out.print(ll);
        int ans = 0;


        for(int i=0;i<ll.size()-k;i++){
            ans += ll.get(i);
        }

        return ans;
    }
}