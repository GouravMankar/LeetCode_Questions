class Solution {
    public int maxNumberOfBalloons(String text) {
        int []charr=new int[26];
        String balloon="balloon";
        int count=Integer.MAX_VALUE;
        for(char ch: text.toCharArray()){
            charr[ch-'a']++;
        }
        charr['l'-'a']/=2;
        charr['o'-'a']/=2;
        for(char ch:balloon.toCharArray()){
            count=Math.min(count,charr[ch-'a']);
        }
        return (count==Integer.MAX_VALUE)?0:count;
        
    }
}