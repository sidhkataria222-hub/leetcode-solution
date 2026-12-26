class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int state[]=new int[101];
        for(int bulb:bulbs){
            state[bulb]^=1;

        }
        List<Integer>ans=new ArrayList<>();
        for(int i=1; i<=100;i++){
            if(state[i]==1){
                ans.add(i);
            }
        }
        return ans;
    }
}