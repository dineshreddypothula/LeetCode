class Solution {
    public int subarrayLCM(int[] nums, int k) {
        int n=nums.length,c=0;
        for(int i=0;i<n;i++){
            if(nums[i]>k)continue;
            int pd=nums[i];
            if(pd==k)c++;
            for(int j=i+1;j<n;j++){
                if(nums[j]>k || k%nums[j]!=0 )break;
                int lcm=lcm(pd,nums[j]);
                if(lcm==k){
                    c++;
                }
                pd=lcm;
                if(lcm>k)break;
            }
        }
        return c;
    }
    int lcm(int a,int b){
        return (a*b)/hcf(a,b);
    }
    int hcf(int a,int b){
        if(b==0){
            return a;
        }
        return hcf(b,a%b);
    }
}