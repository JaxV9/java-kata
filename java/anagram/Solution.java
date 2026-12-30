package anagram;

import java.util.*;

/*
["abc","ab","bca","ba","cab","aab","abb","baa","bba","a","aa","a","","",
  "listen","silent","enlist","google","gogole","cat","act","tac","dog","god","odg",
  "aaa","aab","aba","zzz","abcd","dcba","abdc","x","xx","xxx","xxxx","Abc","abC"]
   → [[abc, bca, cab], [ab, ba], [aab, baa, aab, aba], [abb, bba], [a, a], [aa], [, ], [listen, silent, enlist], [google, gogole], [cat, act, tac], [dog, god, odg], [aaa], [zzz], [abcd, dcba, abdc], [x], [xx], [xxx], [xxxx], [Abc], [abC]]
    */

public class Solution {
  public static void main(String[] args) {
    Anagram anagram = new Anagram();
    String expected = "[[abc, bca, cab], [ab, ba], [aab, baa, aab, aba], [abb, bba], [a, a], [aa], [, ], [listen, silent, enlist], [google, gogole], [cat, act, tac], [dog, god, odg], [aaa], [zzz], [abcd, dcba, abdc], [x], [xx], [xxx], [xxxx], [Abc], [abC]]";
    List<String> inputAnagrams = List.of("abc", "ab", "bca", "ba", "cab", "aab", "abb", "baa", "bba", "a", "aa", "a",
        "", "",
        "listen", "silent", "enlist", "google", "gogole", "cat", "act", "tac", "dog", "god", "odg",
        "aaa", "aab", "aba", "zzz", "abcd", "dcba", "abdc", "x", "xx", "xxx", "xxxx", "Abc", "abC");
    System.out.println("Expected: " + expected);
    System.out.println(
        "Result: " +
            anagram.groupAnagrams(inputAnagrams));
  }
}

class Anagram {

  List<List<String>> groupAnagrams(List<String> anagrams) {
    List<String> anagramsTemp = new ArrayList<>();
    List<List<String>> result = new ArrayList<>();
    anagramsTemp.addAll(anagrams);

    for (String anagram : anagrams) {
      List<String> anagramStringList = List.of(anagram.split(""));
      List<String> newGroup = new ArrayList<>();

      for (String aTemp : anagramsTemp) {
        List<String> aTempStringList = List.of(aTemp.split(""));
        boolean isAnagram = true;
        if (anagramStringList.size() != aTempStringList.size())
          continue;

        for (String a2 : aTempStringList) {
          int comp1 = Collections.frequency(anagramStringList, a2);
          int comp2 = Collections.frequency(aTempStringList, a2);
          if (comp1 != comp2) {
            isAnagram = false;
          }
        }

        if (isAnagram) {
          newGroup.add(aTemp);
        }
      }
      if (newGroup.size() > 0) {
        result.add(newGroup);
      }

      for (String groupItem : newGroup) {
        anagramsTemp.remove(groupItem);
      }
    }

    return result;
  }
}
