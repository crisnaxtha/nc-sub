class Solution {

    public String encode(List<String> strs) {
        StringBuilder res = new StringBuilder();

        for(String str : strs) {
            res.append(str.length()).append('#').append(str);
        }

        return res.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        int i = 0;

        while (i < str.length()) {
            int hashIdx = str.indexOf('#', i);
            int length = Integer.parseInt(str.substring(i, hashIdx));
            res.add(str.substring(hashIdx + 1, hashIdx + 1 + length));
            i = hashIdx + 1 + length;
        }
        return res;
    }
}