class Solution {
    public class Pair{
        char c;
        int count;
        Pair(char c, int count){
            this.c=c;
            this.count=count;
        }
    }
    public String removeDuplicates(String s, int k) {
        Stack<Pair> st=new Stack<>();
        for(char c:s.toCharArray()){
            if(!st.isEmpty() && st.peek().c==c){
                st.push(new Pair(c, (st.peek().count)+1));
            }else{
                st.push(new Pair(c, 1));
            }
            if(!st.isEmpty() && st.peek().count==k){
                int times=k;
                while(times>0){
                    st.pop();
                    times--;
                }
            }
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop().c);
        }
        return sb.reverse().toString();
    }
}