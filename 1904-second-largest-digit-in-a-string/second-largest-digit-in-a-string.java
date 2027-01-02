class Solution {
    public int secondHighest(String s) {
       Set<Integer>st = new TreeSet<>();
       for(char c : s.toCharArray()){
          if(c>='0'  && c<='9'){
            st.add(c-'0');
          }
       } 
      
      List<Integer>arr = new ArrayList<>();
      for(int x : st){
        arr.add(x);
      }

      if(arr.size()<=1){
        return -1;
      }
      return arr.get(arr.size()-2);

    }
}