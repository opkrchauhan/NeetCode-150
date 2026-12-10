class Solution {
    public String simplifyPath(String path) {
        Stack<String>st = new Stack<>();
        String [] str = path.split("/");
        for(String s : str){
            if(s.equals(".") || s.equals("")){
                continue;
            }
            else if(s.equals("..")){
                if(!st.isEmpty()){
                st.pop();
                }
            }
            else{
                st.push(s);
            }
        }

        if(st.isEmpty()){
            return "/";
        }

       String [] st1 = new String[st.size()];
       int n = st1.length;
       int i = 0;
       while(!st.isEmpty()){
            st1[n-i-1] = "/"+st.pop();
            i++;
       }
      return String.join("",st1);
    }
}