//https://leetcode.com/problems/remove-k-digits/
//using monotonic stack solution

// removing the highesh number from stack and iterate till the end. if k is still not zero remove the elements on the top of stack. once thats done create a string using string builder if we have leading zeroes those can be removed during the construtcion by chang
// O(n) overall time complexity
//O(n) space complexity
class Solution {
    public String removeKdigits(String num, int k) {

        Stack<Character> st = new Stack<>();

        for(int i = 0; i < num.length(); i++){

            char curr = num.charAt(i);

            while(!st.isEmpty() && k > 0 && st.peek() > curr){
                st.pop();
                k--;
            }

            st.push(curr);
        }

        // Remove remaining digits from the end
        while(k > 0 && !st.isEmpty()){
            st.pop();
            k--;
        }

        // Build result
        StringBuilder result = new StringBuilder();

        while(!st.isEmpty()){
            result.append(st.pop());
        }

        result.reverse();

        // Remove leading zeros
        int i = 0;

        while(i < result.length() && result.charAt(i) == '0'){
            i++;
        }

        String answer = result.substring(i);

        return answer.isEmpty() ? "0" : answer;
    }
}
