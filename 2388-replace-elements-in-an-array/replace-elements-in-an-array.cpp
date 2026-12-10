// class Solution {
// public:
//     vector<int> arrayChange(vector<int>& nums, vector<vector<int>>& operations) {
//         int n = nums.size();
//         unordered_map<int , unordered_set<int>> mp;
//         for(auto &op : operations){
//             int numsval = op[0];
//             int repval = op[1];
//             mp[numsval].insert(repval); 
        
//         for(int i =0;i<n; i++){
//           if(numsval == nums[i]){
//             nums[i]=repval;
//           }
//         }
//         }
//         return nums;

//     }
// };





class Solution {
public:
    vector<int> arrayChange(vector<int>& nums, vector<vector<int>>& operations) {
        
        unordered_map<int, int> mp;

        for(int i = 0; i < nums.size(); i++) {
            mp[nums[i]] = i;
        }

        for(auto &op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int idx = mp[oldVal];

            nums[idx] = newVal;

            mp.erase(oldVal);
            mp[newVal] = idx;
        }

        return nums;
    }
};
