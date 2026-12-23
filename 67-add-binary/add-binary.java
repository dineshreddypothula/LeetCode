class Solution {
    public String addBinary(String a, String b) {
        int n1=a.length(),n2=b.length();
        int i=n1-1,j=n2-1,c=0;
        StringBuilder sb=new StringBuilder();
        while(i>=0||j>=0||c!=0){
           int sum=(i>=0?a.charAt(i)-'0':0)+(j>=0?b.charAt(j)-'0':0)+c;
           sb.append(sum%2);
           c=sum/2;
           i--;
           j--;
        }
        return sb.reverse().toString();
    }
}