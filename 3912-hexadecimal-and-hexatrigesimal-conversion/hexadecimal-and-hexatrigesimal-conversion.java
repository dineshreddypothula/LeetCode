class Solution {
    public String concatHex36(int n) {
        String h1=Long.toString((long)n*n,16);
        String h2=Long.toString(((long)n*n)*n,36);
        return (h1+h2).toUpperCase();
    }
}