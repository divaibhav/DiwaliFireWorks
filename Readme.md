# Problem Statements

## 1. Find First and Last Capital Letter

Write a Java program that finds the first and last capital letter in a given string.

### Problem Description
You are given a string that may contain uppercase letters, lowercase letters, digits, and special characters. Your task is to identify:
1. The first capital letter (uppercase letter) that appears in the string
2. The last capital letter (uppercase letter) that appears in the string

If the string contains no capital letters, your program should handle this case appropriately.

### Requirements
- Create a method named `findFirstAndLastCapital` that takes a String as input
- The method should return the first and last capital letters
- Handle edge cases such as:
    - No capital letters in the string
    - Only one capital letter in the string
    - Empty string

### Sample Input and Output

**Example 1:**
```
Input: "hello World Programming"
Output: 
First Capital Letter: W
Last Capital Letter: P
```

**Example 2:**
```
Input: "Java123Code456"
Output: 
First Capital Letter: J
Last Capital Letter: C
```

**Example 3:**
```
Input: "ABC"
Output: 
First Capital Letter: A
Last Capital Letter: C
```

**Example 4:**
```
Input: "programming123"
Output: 
No capital letters found
```

**Example 5:**
```
Input: "Testing"
Output: 
First Capital Letter: T
Last Capital Letter: T
```

### Instructions
1. Create a method to solve this problem
2. Test your program with the sample inputs provided above
3. Make sure to handle all edge cases properly

---

## 2. Find Second Biggest Integer at Even Indices

Write a Java program that finds the second biggest integer among elements located at even indices in a given integer array.

### Problem Description
You are given an integer array. Your task is to:
1. Consider only the elements that are at even indices (0, 2, 4, 6, ...)
2. Find the second biggest integer among those elements

Remember: Array indices start from 0, so index 0 is considered an even index.

### Requirements
- Create a method named `findSecondBiggestAtEvenIndex` that takes an integer array as input
- The method should return the second biggest integer from even indices
- Handle edge cases such as:
    - Array with less than 2 elements at even indices
    - All elements at even indices are the same
    - Array with only one element
    - Empty array

### Sample Input and Output

**Example 1:**
```
Input: [45, 23, 67, 12, 89, 34, 56, 78]
Elements at even indices: [45, 67, 89, 56]
Output: Second Biggest at Even Index: 67
```

**Example 2:**
```
Input: [10, 5, 20, 15, 30, 25]
Elements at even indices: [10, 20, 30]
Output: Second Biggest at Even Index: 20
```

**Example 3:**
```
Input: [100, 50, 100, 60, 80, 70]
Elements at even indices: [100, 100, 80]
Output: Second Biggest at Even Index: 100
```

**Example 4:**
```
Input: [7, 3, 9, 5]
Elements at even indices: [7, 9]
Output: Second Biggest at Even Index: 7
```

**Example 5:**
```
Input: [15, 20, 15, 10, 15, 30]
Elements at even indices: [15, 15, 15]
Output: Not enough distinct values at even indices
```

**Example 6:**
```
Input: [50]
Elements at even indices: [50]
Output: Not enough elements at even indices
```

### Instructions
1. Create a method to solve this problem
2. Test your program with the sample inputs provided above
3. Make sure to handle all edge cases properly
4. Think about how you will handle duplicate values

---


## 3. Reverse and Copy Two Arrays

Write a Java program that takes two integer arrays, reverses both of them, and then copies the first reversed array after the second reversed array into a new combined array.

### Problem Description
You are given two integer arrays (array1 and array2). Your task is to:
1. Reverse the first array
2. Reverse the second array
3. Create a new array that contains the reversed second array followed by the reversed first array

Note: The original arrays should not be modified. You need to create a new combined array.

### Requirements
- Create a method named `reverseAndCombine` that takes two integer arrays as input
- The method should return a new array containing reversed array2 followed by reversed array1
- Handle edge cases such as:
    - One or both arrays are empty
    - Arrays of different lengths
    - Array with single element

### Sample Input and Output

**Example 1:**
```
Input: 
array1 = [1, 2, 3, 4]
array2 = [5, 6, 7]

Reversed array1 = [4, 3, 2, 1]
Reversed array2 = [7, 6, 5]

Output: [7, 6, 5, 4, 3, 2, 1]
```

**Example 2:**
```
Input: 
array1 = [10, 20, 30]
array2 = [40, 50]

Reversed array1 = [30, 20, 10]
Reversed array2 = [50, 40]

Output: [50, 40, 30, 20, 10]
```

**Example 3:**
```
Input: 
array1 = [100]
array2 = [200, 300, 400]

Reversed array1 = [100]
Reversed array2 = [400, 300, 200]

Output: [400, 300, 200, 100]
```

**Example 4:**
```
Input: 
array1 = [5, 10, 15, 20, 25]
array2 = [2, 4, 6]

Reversed array1 = [25, 20, 15, 10, 5]
Reversed array2 = [6, 4, 2]

Output: [6, 4, 2, 25, 20, 15, 10, 5]
```

**Example 5:**
```
Input: 
array1 = []
array2 = [1, 2, 3]

Reversed array1 = []
Reversed array2 = [3, 2, 1]

Output: [3, 2, 1]
```

**Example 6:**
```
Input: 
array1 = [7, 8]
array2 = []

Reversed array1 = [8, 7]
Reversed array2 = []

Output: [8, 7]
```

### Instructions
1. Create a method to solve this problem
2. Test your program with the sample inputs provided above
3. Make sure your original arrays remain unchanged
4. Handle all edge cases properly

Good luck! 🎯