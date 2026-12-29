class Solution {
    public String convert(String s, int numRows) {
        if(numRows>=s.length() || numRows==1)return s;

        StringBuilder[] sb=new StringBuilder[numRows];
        for(int i=0; i<numRows; i++){
            sb[i]=new StringBuilder();
        }
        int row=0;
        boolean down=true;
        for(int i=0; i<s.length(); i++){
            sb[row].append(s.charAt(i));

            if(row==0){
                down=true;
            }
            if(row==numRows-1){
                down=false;
            }

            if(down){
                row++;
            }
            else{
                row--;
            }
        }
        StringBuilder ss=new StringBuilder();
        for(int i=0; i<sb.length; i++){
            ss.append(sb[i]);
        }
        return ss.toString();
    }
}