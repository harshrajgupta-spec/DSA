class Solution {
    public int evenNumberBitwiseORs(int[] nums) {
        int or=0;
        for(int ele:nums){
            if(ele%2==1)continue;
            or|=ele;
        }
        return or;
    }
}