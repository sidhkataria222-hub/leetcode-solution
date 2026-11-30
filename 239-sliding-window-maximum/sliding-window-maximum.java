//Array diya hai.
//Ek window size k diya hai.
//Har window mein maximum element find karna hai.
//Window ko ek step right shift karna hai.
//Har window ka maximum answer mein store karna hai.
class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
      int n=nums.length;
        int[] ans=new int[n-k+1];
        //for(int i=0; i<=n-k;i++){
          //  int max=nums[i];
            //for(int j=i;j<i+k;j++){
              //  max=Math.max(max,nums[j]);

            //}
            //ans[i]=max;

        //}
        //return ans;
   // }
//}

Deque<Integer>dq=new ArrayDeque<>();
for(int i=0;i<n;i++){
    if(!dq.isEmpty() && dq.peekFirst()<=i-k){
        dq.pollFirst();
    }
    while(!dq.isEmpty() &&  nums[dq.peekLast()]<nums[i]){
        dq.pollLast();
    }
    dq.offerLast(i);
    if(i>=k-1){
        ans[i-k+1]=nums[dq.peekFirst()];
    }
}
return ans;
    }
}

