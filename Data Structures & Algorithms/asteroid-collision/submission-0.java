class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stack = new Stack<>();
        
        for(int curr : asteroids){
            boolean isAlive = true;
            while(!stack.isEmpty() && stack.peek() > 0 && curr < 0){
                if(curr + stack.peek() < 0){
                    stack.pop();
                }else if(curr + stack.peek() == 0){
                    stack.pop();
                    isAlive = false;
                    break;
                }else{
                    isAlive = false;
                    break;
                }
            }

            if(isAlive){
                stack.push(curr);
            }
        }

        int[] arr = new int[stack.size()];
        for(int i = stack.size()-1; i>=0; i--){
            arr[i] = stack.peek();
            stack.pop();
        }

        return arr;
    }
}