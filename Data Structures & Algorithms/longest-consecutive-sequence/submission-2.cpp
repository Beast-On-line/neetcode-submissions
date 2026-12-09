class Solution {
public:
    int longestConsecutive(vector<int>& nums) {
        unordered_set <int> st;
        for (int i =0; i < nums.size();i++){
            st.insert(nums[i]);
        }
        int best =0;
        for (int i = 0; i < nums.size(); i++){
            int temp = nums[i];
            if(st.count(temp-1)){
                continue;
            }else {
                int count = 1;
                while(st.count(temp+1)){
                    count++;
                    temp++;
                }
                best = max(best,count);
            }
        }
        return best;
    }
};
