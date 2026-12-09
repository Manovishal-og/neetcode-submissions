/** 
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return 	     -1 if num is higher than the picked number
 *			      1 if num is lower than the picked number
 *               otherwise return 0
 * int guess(int num);
 */

public class Solution extends GuessGame {
    public int guessNumber(int n) {
        long a = 1;
        long b = n;
        while(a <= b){
            long mid = (a+b)/2;
            if(guess((int) mid) > 0)   
                a = mid + 1;
            else if(guess((int) mid) < 0)
                b = mid - 1;
            else 
                return (int) mid;
        }
        return -1;
    }
}