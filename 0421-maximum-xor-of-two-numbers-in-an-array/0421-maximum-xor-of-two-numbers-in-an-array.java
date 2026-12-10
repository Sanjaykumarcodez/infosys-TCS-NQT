class Solution {
    public int findMaximumXOR(int[] nums) {
        Tries root = new Tries();

        for(int num : nums){
            Tries curr = root;

            for(int i=31;i>=0;i--){
                int bit = 0;
                if((num & (1 << i)) > 0){
                    bit = 1;
                }
                if(curr.children[bit] == null){
                    curr.children[bit] = new Tries();
                }
                curr = curr.children[bit];
            }
        }

        int maxAns = 0;

        for(int num : nums){
            Tries curr = root;
            int currAns = 0;
            for(int i=31;i>=0;i--){
                int bit = 0;
                if((num & (1 << i)) > 0) {
                    bit = 1;
                }

                if(curr.children[bit^1] != null){
                    currAns |= (1 << i);
                    curr = curr.children[bit ^ 1];
                }else {
                    curr = curr.children[bit];
                }
            }

            maxAns = Math.max(currAns,maxAns);
        }
        return maxAns;
    }
}
class Tries
{
    Tries[] children;
    public Tries(){
        children = new Tries[2];
    }
}