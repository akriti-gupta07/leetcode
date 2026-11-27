class Solution {
    public int[] productExceptSelf(int[] nums) {
        int ans[] = new int[nums.length];
        int p=1;
        int flag=1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0 & flag==1){
                flag--;
                continue;
                
            }
            p=p*nums[i];
        }
        
            if(flag==1){
                for(int i=0;i<nums.length;i++){
                    ans[i]=p/nums[i];
                }
            }else{
                for(int i=0;i<nums.length;i++){
                    if(nums[i]!=0){
                ans[i]=0;
            }else{
                ans[i]=p;
            }

            }
            
            
        }
        return ans;
    }
}