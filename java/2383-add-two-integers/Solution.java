class Solution {
    public int sum(int num1, int num2) {
        if(num1 <= -100){
            System.out.println("Enter Bigger Number");
        }

        if(num2 >= 100){
            System.out.println("Enter Smaller Number");
        }
        int result = num1 + num2;
        return result;
    }
}

