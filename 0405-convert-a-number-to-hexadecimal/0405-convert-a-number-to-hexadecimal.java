class Solution {
    public String toHex(int num) {


        Map<Integer, Character> map = new HashMap<>();

        map.put(10, 'a');
        map.put(11, 'b');
        map.put(12, 'c');
        map.put(13, 'd');
        map.put(14, 'e');
        map.put(15, 'f');

        if(num == 0) return "0";

        StringBuilder s = new StringBuilder();

        for(int i = 0; i < 8; i++) {

            int rem = num & 15;

            if(rem > 9) {
                s.append(map.get(rem));
            } else {
                s.append((char)(rem + '0'));
            }

            num = num >>> 4;

            if(num == 0) break;
        }

        return s.reverse().toString();

    }
}