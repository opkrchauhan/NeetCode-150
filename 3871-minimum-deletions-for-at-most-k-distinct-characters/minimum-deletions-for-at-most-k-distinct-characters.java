class Solution {
    public int minDeletion(String s, int k) {

        Set<Character> set = new HashSet<>();

        Map<Character, Integer> map = new HashMap<>();

        for (char c : s.toCharArray()) {
            set.add(c);
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        if (set.size() <= k) {
            return 0;
        }

        List<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);

        int ans = 0;

        for (int i = 0; i < set.size() - k; i++) {
            ans += list.get(i);
        }

        return ans;
    }
}