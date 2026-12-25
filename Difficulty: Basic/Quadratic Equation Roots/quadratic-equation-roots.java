class Solution {
    public ArrayList<Integer> quadraticRoots(int a, int b, int c) {
        ArrayList<Integer>arr = new ArrayList<>();
        int result = b*b - 4*a*c;
        if(result<0){
            arr.add(-1);
            return arr;
        }
        
        double sqrt = Math.sqrt(result);
        
        int real1 = (int)Math.floor((-b-sqrt)/(2.0*a));
        int real2 = (int)Math.floor((-b+sqrt)/(2.0*a));
        
        arr.add(Math.max(real1, real2));
        arr.add(Math.min(real1, real2));
        return arr;
        
    }
}