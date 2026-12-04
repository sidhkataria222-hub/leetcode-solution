//Convert the string into a character array.
//Move left until you find a vowel.
//Move right until you find a vowel.
//Swap both vowels.
//Move both pointers inward.
//Repeat until left crosses right.

        
class Solution {
    public String reverseVowels(String s) {

        char[] arr = s.toCharArray();

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {

            // Find vowel from left
            while (left < right && !isVowel(arr[left])) {
                left++;
            }

            // Find vowel from right
            while (left < right && !isVowel(arr[right])) {
                right--;
            }

            // Swap vowels
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        return new String(arr);
    }

    public boolean isVowel(char ch) {
        return "aeiouAEIOU".indexOf(ch) != -1;
    }
}
