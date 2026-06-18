class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans = new ArrayList<>();
        List<String> li = new ArrayList<>();
        li.add(strs[0]);
        ans.add(li);
        for(int i=1;i<strs.length;i++){
            String s = strs[i];
            boolean flag = false;
            for(List<String>lis: ans){
                if(isAnagrams(lis.get(0), s)){
                    lis.add(s);
                    flag=true;
                }
            }
            if(flag==false){
                List<String> lii = new ArrayList<>();
                lii.add(s);
                ans.add(lii);
            }
        }
        return ans;
    }
    public boolean isAnagrams(String a, String b){
        int hash[] = new int[26];
        for(int i=0;i<a.length();i++){
            hash[a.charAt(i)-'a']++;
        }
        for(int i=0;i<b.length();i++){
            hash[b.charAt(i)-'a']--;
        }
        for(int i=0;i<26;i++){
            if(hash[i]!=0){
                return false;
            }
        }
        return true;
    }
}
