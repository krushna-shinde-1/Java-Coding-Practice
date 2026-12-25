class Solution {
    public int[] divisors(int n) {

        ArrayList<Integer> divides = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                divides.add(i);
            }
        }

        int[] result = new int[divides.size()];

        for (int i = 0; i < divides.size(); i++) {
            result[i] = divides.get(i);
        }

        return result;
    }
}