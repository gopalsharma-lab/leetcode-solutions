class Solution {
public:
    vector<int> countBits(int n) {
        vector<int> ans(n+1);
        int i = 1;
        ans[0] = 0;
        while(i < (n+1)){
            int j = i;
            int count = 0;
            while(j>0){
                j = j & (j-1);
                count++;
            }
            ans[i] = count;
            i++;
        }
        return ans;
        
    }
};