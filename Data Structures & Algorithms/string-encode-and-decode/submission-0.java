class Solution {

    public String encode(List<String> strs) {

        StringBuilder result = new StringBuilder();

        for (String word : strs) {
            result.append(word.length()).append("#").append(word);
        }

        return result.toString();
    }

    public List<String> decode(String encodedString) {

        List<String> result = new ArrayList<>();

        int i = 0;

        while (i < encodedString.length()) {

            int j = i;

            while (encodedString.charAt(j) != '#') {
                j++;
            }

            int length = Integer.parseInt(encodedString.substring(i, j));

            String word = encodedString.substring(j + 1, j + 1 + length);

            result.add(word);

            i = j + 1 + length;
        }

        return result;
    }
}