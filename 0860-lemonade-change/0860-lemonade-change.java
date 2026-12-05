class Solution {
    public boolean lemonadeChange(int[] bills) {
        int n=bills.length;
        int five=0;
        int ten=0;
        for (int i=0; i<n; i++){
            if (5 == bills[i]){
                five++;
            } else if (10 == bills[i]){
                if (five > 0){
                    five--;
                    ten++;
                } else {
                    return false;
                }
            } else {
                if (ten > 0 && five > 0){
                    ten--;
                    five--;
                } else if(five >= 3){
                    five=five-3;
                } else {
                    return false;
                }
            }
        }
        return true;
    }
}