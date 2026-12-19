class Solution {
    public boolean isVowel(char c){
         return c=='a' || c=='e' || c=='i' || c=='o' || c=='u';
    }
    public int[] vowelStrings(String[] words, int[][] queries) {
        int[] arr=new int[words.length];
        int[] ans=new int[queries.length];
        int count=0;
        for(int i=0; i<words.length; i++){
            if(isVowel(words[i].charAt(0)) && isVowel(words[i].charAt(words[i].length()-1))){
                  count++;
            }
            arr[i]=count;
        }
        for(int i=0; i<queries.length; i++){
            if(queries[i][0]==0){
                ans[i]=arr[queries[i][1]];
            }
            else{
                ans[i]=arr[queries[i][1]]-arr[queries[i][0]-1];
            }
        }
        return ans;
    }
}