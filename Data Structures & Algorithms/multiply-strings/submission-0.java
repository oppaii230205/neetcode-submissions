class Solution {
    // Have to reverse it
    public String convertToString(int[] res) {
        StringBuilder sb = new StringBuilder(res.length);
        int index = res.length - 1;
        while(index >= 0 && res[index] == 0) { // leading zero
            index--;
        }

        if (index < 0) {
            return "0";
        }   

        for (int i = index; i >= 0; --i) {

            sb.append((char)(res[i] + (int)('0')));
        }

        return sb.toString();
    }

    public String multiply(String num1, String num2) {
        int[] res = new int[num1.length() + num2.length()];

        for (int j = num2.length() - 1; j >= 0; --j) {
            for (int i = num1.length() - 1; i >= 0; --i) {
                int index = (num2.length() - 1 - j) + (num1.length() - 1 - i);

                int firstDigit = (int)(num1.charAt(i) - '0');
                int secondDigit = (int)(num2.charAt(j) - '0');
                int result = firstDigit * secondDigit;

                res[index] += result;

                while (res[index] >= 10) {
                    res[index + 1] += res[index] / 10;
                    res[index] %= 10;
                    index++;
                }
            }    
        }

        // System.out.println(Arrays.toString(res));

        return convertToString(res);
    }
}