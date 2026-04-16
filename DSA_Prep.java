public class DSA_Prep {
    public static void main(String[] args) {


    }
    // Q1. Reverse Integer with Overflow Handling
        public int reverseInteger(int n) {
            long reversed = 0;
            while (n != 0) {
                reversed = reversed * 10 + (n % 10);
                n /= 10;
            }
            if (reversed > Integer.MAX_VALUE || reversed < Integer.MIN_VALUE) return 0;
            return (int) reversed;
    }

            // Q2. Armstrong Number (Dynamic Digits)
        public void isArmstrong(int n) {
            int temp = n, sum = 0, digits = String.valueOf(n).length();
            while (temp > 0) {
                sum += Math.pow(temp % 10, digits);
                temp /= 10;
            }
            System.out.println(sum == n ? "Armstrong" : "Not Armstrong");
        }

                // Q3. Strong Number
        public void isStrong(int n) {
            int temp = n, sum = 0;
            while (temp > 0) {
                int fact = 1;
                for (int i = 1; i <= temp % 10; i++) fact *= i;
                sum += fact;
                temp /= 10;
            }
            System.out.println(sum == n ? "Strong" : "Not Strong");
        }

                // Q4. Prime in Range with Count
        public void primesInRange(int N) {
            int count = 0;
            for (int i = 2; i <= N; i++) {
                boolean isPrime = true;
                for (int j = 2; j * j <= i; j++) {
                    if (i % j == 0) { isPrime = false; break; }
                }
                if (isPrime) {
                    System.out.print(i + " ");
                    count++;
                }
            }
            System.out.println("\nCount: " + count);
        }

                // Q5. GCD and LCM without Built-in
        public void findGcdLcm(int a, int b) {
            int x = a, y = b;
            while (y != 0) {
                int temp = y;
                y = x % y;
                x = temp;
            }
            int gcd = x;
            int lcm = (a * b) / gcd;
            System.out.println("GCD: " + gcd + ", LCM: " + lcm);
        }

                // Q6. Perfect Number Check
        public void isPerfect(int n) {
            int sum = 0;
            for (int i = 1; i <= n / 2; i++) {
                if (n % i == 0) sum += i;
            }
            System.out.println(sum == n ? "Perfect" : "Not Perfect");
        }

                // Q7. Move All Zeros to End
        public void moveZeros(int[] arr) {
            int count = 0;
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] != 0) arr[count++] = arr[i];
            }
            while (count < arr.length) arr[count++] = 0;
        }

                // Q8. Find Duplicate Element (Single Duplicate)
        public int findDuplicate(int[] arr) {
            int slow = arr[0], fast = arr[0];
            do {
                slow = arr[slow];
                fast = arr[arr[fast]];
            } while (slow != fast);
            fast = arr[0];
            while (slow != fast) {
                slow = arr[slow];
                fast = arr[fast];
            }
            return slow;
        }

                // Q9. Leaders in Array
        public void findLeaders(int[] arr) {
            int maxFromRight = arr[arr.length - 1];
            System.out.print(maxFromRight + " ");
            for (int i = arr.length - 2; i >= 0; i--) {
                if (arr[i] > maxFromRight) {
                    maxFromRight = arr[i];
                    System.out.print(maxFromRight + " ");
                }
            }
        }

                // Q10. Left Rotate Array by K Steps
        public void rotateLeft(int[] arr, int k) {
            int n = arr.length;
            k %= n;
            reverse(arr, 0, k - 1);
            reverse(arr, k, n - 1);
            reverse(arr, 0, n - 1);
        }
        private void reverse(int[] arr, int start, int end) {
            while (start < end) {
                int temp = arr[start];
                arr[start++] = arr[end];
                arr[end--] = temp;
            }
        }

                // Q11. Subarray with Given Sum
        public void hasSubarraySum(int[] arr, int target) {
            int start = 0, currentSum = 0;
            for (int end = 0; end < arr.length; end++) {
                currentSum += arr[end];
                while (currentSum > target && start < end) currentSum -= arr[start++];
                if (currentSum == target) { System.out.println("Yes"); return; }
            }
            System.out.println("No");
        }

                // Q12. Longest Substring Without Repeating Characters
        public int longestSubstring(String s) {
            int maxLen = 0, start = 0;
            int[] lastIdx = new int[256];
            for(int i=0; i<256; i++) lastIdx[i] = -1;
            for (int end = 0; end < s.length(); end++) {
                start = Math.max(start, lastIdx[s.charAt(end)] + 1);
                maxLen = Math.max(maxLen, end - start + 1);
                lastIdx[s.charAt(end)] = end;
            }
            return maxLen;
        }

                // Q13. String Compression
        public String compress(String s) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < s.length(); i++) {
                int count = 1;
                while (i + 1 < s.length() && s.charAt(i) == s.charAt(i + 1)) {
                    count++;
                    i++;
                }
                sb.append(s.charAt(i)).append(count);
            }
            return sb.toString();
        }

                // Q14. Hollow Pyramid Pattern
        public void hollowPyramid(int n) {
            for (int i = 1; i <= n; i++) {
                for (int j = i; j < n; j++) System.out.print(" ");
                for (int k = 1; k <= (2 * i - 1); k++) {
                    if (k == 1 || k == (2 * i - 1) || i == n) System.out.print("*");
                    else System.out.print(" ");
                }
                System.out.println();
            }
        }


                // Q15. Frequency of Elements in Array without Map
        public void printFrequency(int[] arr) {
            java.util.Arrays.sort(arr);
            for (int i = 0; i < arr.length; i++) {
                int count = 1;
                while (i + 1 < arr.length && arr[i] == arr[i + 1]) {
                    count++;
                    i++;
                }
                System.out.println(arr[i] + " -> " + count);
            }
        }
}