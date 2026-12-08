class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int count = 0 ;
        int a = 0 ;
        int b = people.length - 1;
        while(a <= b){
            if(people[a] + people[b] <= limit){
                a++;
                b--;
                count++;
            }
            else if(people[b] <= limit){
                b--;
                count++;
            }
            else if(people[a] <= limit){
                a++;
                count++;
            }
            
            else{
                a++;
                b--;
            }
        }
        return count;

    }
}