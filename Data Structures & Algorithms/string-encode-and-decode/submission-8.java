class Solution {
    public String encode(List<String> strs) {
        String str = "";
        for (String temp : strs) {
            int lemp = temp.length();
            str = str + lemp +"#"+ temp;
        }

        return str;
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();
        String temp = "";
        for (int i = 0; i < str.length(); i++) {
            int iter = i;
            while (Character.isDigit(str.charAt(iter))) {
                iter++;
            }
            int len = Integer.parseInt(str.substring(i,iter));
            for (int j = iter+1; j < iter + 1 + len; j++) {
                temp += str.charAt(j);
            }
            res.add(temp);
            temp = "";
            i = iter+len;
        }
        return res;
    }
}
