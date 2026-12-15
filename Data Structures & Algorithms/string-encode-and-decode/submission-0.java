class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < strs.size(); i++){
            String curr = strs.get(i);
            int currLen = curr.length();

            sb.append(currLen).append("#").append(curr);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        int i = 0; // starting position of the next encoded string

        while(i < str.length()){

            int j = str.indexOf("#", i); // finds next # from i

            // extract length
            int len = Integer.parseInt(str.substring(i, j));

            // extract actual string
            String word = str.substring(j + 1, j + 1 + len);

            res.add(word);

            // move to next encoded string
            i = j + 1 + len;
        }
        return res;
    }
}
