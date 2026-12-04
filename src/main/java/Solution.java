public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/
    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println(s.everyOtherChar("Computer"));   // should print Cmue
        System.out.println(s.halvingSteps(30));             // should print 4
        System.out.print(s.rightTriangle(5, "*"));          // should print a triangle
    }


    public Solution() {}


    public String everyOtherChar(String str) {
        String newStr = "";
        int test = 0;
        for (int i = 0; i < str.length(); i += 2) {
            if (i == str.length()) {
                if (str.substring(i).equals(" ")) {
                    break;
                }
                newStr += str.substring(i);
            } else {
                if (str.substring(i, i+1).equals(" ")) {
                    test = 1;
                } else {
                    newStr += str.substring(i, i+1);
                }
            }

        }
        return newStr.trim();
    }

    public int halvingSteps(int num) {
        if (num <= 1) {
            return 0;
        }
        int i = 0;
        while (num > 1) {
            num /= 2;
            i++;
        }
        return i;
    }

    public double factorial(int num) {
        double newNum = 1;
        while (num > 1) {
            newNum *= num;
            num--;
        }
        return newNum;
    }

    public String rightTriangle(int rows, String symbol) {
        String answer = "";
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < i+1; j++) {
                answer += symbol;
            }
            answer += "\n";
        }
        return answer;
    }

}
