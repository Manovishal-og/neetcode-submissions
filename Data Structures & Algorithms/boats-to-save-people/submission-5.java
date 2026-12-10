class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int c = 0;
        int a= 0;
        int b= people.length - 1;
        while(a <= b){
            if(people[a] + people[b] <= limit){
                c++;
                a++;
                b--;
            }
            else if(people[b] <= limit){
                c++;
                b--;
            }
            else{
                c++;
                a++;
            }
        }
        return c;

    }
}