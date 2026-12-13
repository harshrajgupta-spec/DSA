class Solution {
    public boolean closeStrings(String word1, String word2) {
        if(word1.length()!=word2.length()){
            return false;
        }
          Set<Character> set1=new HashSet<>();
          Set<Character> set2=new HashSet<>();
          int[] freq1=new int[26];
          int[] freq2=new int[26];

          for(int i=0; i<word1.length(); i++){
              freq1[word1.charAt(i)-'a']++;
              set1.add(word1.charAt(i));
          }
          for(int i=0; i<word2.length(); i++){
              freq2[word2.charAt(i)-'a']++;
              set2.add(word2.charAt(i));
          }

          if(!set1.equals(set2)){
            return false;
          }
          Arrays.sort(freq1);
          Arrays.sort(freq2);

          return Arrays.equals(freq1, freq2);

    }
}