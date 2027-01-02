class Solution {
    public int secondHighest(String s) {
       TreeSet<Integer>st = new TreeSet<>();
       for(char c : s.toCharArray()){
          if(c>='0'  && c<='9'){
            st.add(c-'0');
          }
       } 
      
     
      if(st.size()<=1){
        return -1;
      }
      return st.lower(st.last());

    }
}