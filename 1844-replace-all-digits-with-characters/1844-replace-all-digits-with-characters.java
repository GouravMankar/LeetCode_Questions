class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder(s);
        // int n;
        for(int i=0;i<s.length();i++){
            if(i%2==1){
            //   n=;
              sb.setCharAt(i,(char)(s.charAt(i-1)+Integer.parseInt(String.valueOf(s.charAt(i)))));  
            }
        }
        return sb.toString();
    }
}