class Solution {
    public int totalFruit(int[] fruits) {
        int a = 0;
        int b = 0;
        int l = 0;
        HashMap<Integer, Integer> count = new HashMap<>();
        while (b < fruits.length) {
            count.put(fruits[b], count.getOrDefault(fruits[b], 0) + 1);
            while (count.size() > 2) {
                count.put(fruits[a], count.get(fruits[a]) - 1);
                if (count.get(fruits[a]) == 0)
                    count.remove(fruits[a]);
                a++;
            }
            b++;
            l = Math.max(l, b - a);

        }
        return l;
    }
}