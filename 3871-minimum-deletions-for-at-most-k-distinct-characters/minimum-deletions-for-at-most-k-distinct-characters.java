class Solution {
    public int minDeletion(String s, int k) {
        // Map<Character,Integer> map = new HashMap<>();
        // for(int i=0;i<s.length();i++){
        //     map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        // }
        // if(map.size()<=k) return 0;
        // List<Map.Entry<Character,Integer>> list = new ArrayList<>(map.entrySet());
        // list.sort((a,b)-> Integer.compare(b.getValue(),a.getValue()));
        // int val=0;
        // for(int i=0;i<k;i++){
        //     val+=list.get(i).getValue();
        // }
        // return s.length()-val;
        int[] arr= new int[26];
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            arr[c-'a']++;
        }
        Arrays.sort(arr);
        int j=0;
        while(arr[j]==0){
            j++;
        }
        int ele=26-j;
        if(ele<=k) return 0;
        int count=0;
        int x=25;
        int ans=s.length();
        while(count<k){
            ans-=arr[x--];
            count++;
        }
        return ans;
    }
}