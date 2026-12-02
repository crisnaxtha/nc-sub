class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();

        Map<String, List<String>> mapper = new HashMap<>();

        for(String str : strs) {
            char[] charArr = str.toCharArray();

            Arrays.sort(charArr);
            String tempStr = new String(charArr);

            if(!mapper.containsKey(tempStr)) {
                mapper.put(tempStr, new ArrayList<>());
                mapper.get(tempStr).add(str);
            } else {
                mapper.get(tempStr).add(str);
            }
        }

        for(Map.Entry<String, List<String>> entry : mapper.entrySet()) {
            res.add(entry.getValue());
        }

        return res;
    }
}
