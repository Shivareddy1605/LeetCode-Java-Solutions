class Solution {
    public List<List<Integer>> func(int digit,int k, int n, List<List<Integer>> ans, List<Integer> list,int sum){
        if(sum==n && list.size()==k) {
            ans.add(new ArrayList<>(list));
            return ans;
        }
        if(sum>n || digit > 9 || list.size()==k) return ans;
        list.add(digit);
        sum+=digit;
        func(digit+1,k,n,ans,list,sum);
        sum-=digit;
        list.remove(list.size()-1);
        func(digit+1,k,n,ans,list,sum);

        return ans;
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        return func(1,k,n,ans,list,0);
    }
}