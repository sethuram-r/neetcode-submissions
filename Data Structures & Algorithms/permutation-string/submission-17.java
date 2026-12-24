class Solution {
    public boolean checkInclusion(String s1, String s2) {
        Map<Character, Integer> s1map = new HashMap<>();

        for (int i = 0; i < s1.length(); i++) s1map.merge(s1.charAt(i), 1, (o, n) -> o + 1);

        int i = 0;
        int j = 0;

        while (j < s2.length()) {
            if (!s1map.containsKey(s2.charAt(j))) {
                int index = s2.indexOf(s2.charAt(j), i);
                i = index+1;
                j++;
            } else {
                Map<Character, Integer> s2map = new HashMap<>();
                while (j < s2.length() && s1map.containsKey(s2.charAt(j))) {
                    var cha = s2.charAt(j);
                    s2map.merge(cha, 1, (o, n) -> o + 1);
                    var s1count = s1map.get(cha);
                    var s2count = s2map.get(cha);
                    if (s2count > s1count) {
                        int index = s2.indexOf(cha, i);
                        var diff = index - i + 1;

                        while (diff > 0) {
                            var curr = s2map.get(s2.charAt(i));
                            if (curr - 1 > 0) {
                                s2map.put(s2.charAt(i), curr - 1);
                            } else {
                                s2map.remove(s2.charAt(i));
                            }
                            i++;
                            diff--;
                        }
                    }
                    

                    if (s1map.equals(s2map))
                        return true;
                    j++;
                }

                i++;
            }
        }
        return false;
    }
}
