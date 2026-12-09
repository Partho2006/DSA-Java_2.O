class Solution {
    public int totalFruit(int[] fruits) {
        int low = 0, high = 0;
        int n = fruits.length;
        Map<Integer, Integer> map = new HashMap<>();
        int maxi = 0;

        while (high < n) {
            int curr = map.getOrDefault(fruits[high], 0);
            map.put(fruits[high], curr + 1);

            while (map.size() > 2) {
                int fruitCount = map.get(fruits[low]);
                if (fruitCount == 1) {
                    map.remove(fruits[low]);
                } else {
                    map.put(fruits[low], fruitCount - 1);
                }
                low++;
            }
            maxi = Math.max(maxi, high - low + 1);
            high++;
        }
        return maxi;
    }
}
