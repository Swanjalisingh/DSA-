class Solution {
    public String decodeString(String s) {
        Deque<Integer> currstack = new ArrayDeque<>();
        Deque<StringBuilder> stringstack = new ArrayDeque<>();
        int number =0;
        StringBuilder curr = new StringBuilder();
        for(char ch : s.toCharArray()){
            //case 1
            if(Character.isDigit(ch)){
                number = number *10+(ch-'0');
            }
            else if(ch == '['){ // case2
                currstack.push(number);
                stringstack.push(curr);
                //new value ke liye intialize
                number =0;
                curr = new StringBuilder();
            }
            else if(ch == ']'){ // case 3
                int repeatcount = currstack.pop();
                StringBuilder prev =  stringstack.pop();
                // ab hum prev me repeat count times curr kp append karne wale hai
                for(int i =0; i<repeatcount; i++){
                    prev.append(curr);

                }
                //most imporatant line
                curr = prev;

                //case 4 -> ch-> alphabet string 
            }else{
                curr.append(ch);

            }
        }
        return curr.toString();

        
    }
}