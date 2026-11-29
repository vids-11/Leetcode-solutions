# Check if the Sentence Is Pangram

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A  **pangram**  is a sentence where every letter of the English alphabet appears at least once.

Given a string `sentence` containing only lowercase English letters, return `true` *if* `sentence` *is a  **pangram**, or* `false` *otherwise.* 

 

Original
Java
 **Example 1:** 

```
Input: sentence = "thequickbrownfoxjumpsoverthelazydog"
Output: true
Explanation: sentence contains at least one of every letter of the English alphabet.

```

 **Example 2:** 

```
Input: sentence = "leetcode"
Output: false

```

 

 **Constraints:** 

- 1 <= sentence.length <= 1000
- sentence consists of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 67.85%)  
**Memory:** 42.4 MB (beats 81.95%)  
**Submitted:** 2026-11-29T03:02:18.767Z  

```java
class Solution {
    public boolean checkIfPangram(String sentence) {
        sentence = sentence.replace(" ", "");
        if (sentence.length()<26) {
            return false;
        }
        boolean[] seen = new boolean[26];
        for (int i=0; i<sentence.length(); i++) {
            char ch = sentence.charAt(i);  // array is false by deafult, so seen means it's been checked
            seen[ch-'a'] = true;     // 'a'= 97, 'b'= 98,..., so we assign true, seen[0]=true, seen[1]=true,..
        }
        for (int i=0; i<26; i++) {
            if (seen[i]==false) {      
                return false;
            }
        } 
        return true;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/check-if-the-sentence-is-pangram/)