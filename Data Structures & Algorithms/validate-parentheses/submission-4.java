class Solution {
    public boolean isValid(String s) {
        Deque<Character> dq = new ArrayDeque<>();
        for(char ch : s.toCharArray()){
            if(ch == '(') dq.push(')');
            else if(ch == '[') dq.push(']');
            else if(ch == '{') dq.push('}');
            else if (dq.isEmpty() || dq.pop() != ch) return false;
        }
        if(dq.isEmpty()) return true;
        else return false;
    }
}
