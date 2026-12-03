class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int start=0; 
        int end=k-1;
        Queue<Integer> queue=new ArrayDeque<>();

        while(end<=nums.length-1){
            int num=Integer.MIN_VALUE;
            
            for(int i=start; i<=end; i++){
                if(nums[i]>num){
                    num=nums[i];
                }
            }
            queue.add(num);
            start++;
            end++;
        }
        int[] maxElement=new int[queue.size()];
        int cnt=0;
        while(!queue.isEmpty()){
            maxElement[cnt++]=queue.remove();
        }
        return maxElement;

    }
}
