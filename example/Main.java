package org.example;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    }

    public static Map<Integer, Set<String>> groupUniqueWords(List<String> strs) {
        Map<Integer, Set<String>> map = new TreeMap<>();

        for (String string : strs) {
            int len = string.length();
            string = string.toLowerCase();  //creates an empty set

            if (!map.containsKey(len)) {
                map.put(len, new TreeSet<>()); // 5 ={}
                //add the word
            } else {

                //add the word
                map.get(len).add(string.toLowerCase());
            }
        }
        return map;
    }
    public static List<String> process(List<String> strs) {
        double avgLen = 0;
        for (String string : strs) {
            avgLen += string.length();


        }
        avgLen/= strs.size();

        double finalAvgLen = avgLen;
        strs.stream()
                .filter(str -> str.length() <= finalAvgLen)
                .map(String::toLowerCase)
                .map( str -> str +str)
                .toList();

        return strs;
    }
    //recap of yesterday
    public static void bobbleSort(int[] nums) {
        for(int i = 0; i < nums.length - 1; i++) {
            for (int j = 0; j < nums.length - 1 - i; j++) {
                if (nums[j] > nums[j + 1]) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
        }
    }

    public static void selectionSort(int[] nums){
        for(int i = 0; i < nums.length - 1; i++){
            int minIdx = i;
            for(int j = i + 1; j < nums.length; j++) {
                if(nums[j] < nums[minIdx]){
                    minIdx = j;
                }
            }
            int temp = nums[i];
            nums[i] = nums[minIdx];
            nums[minIdx] = temp;
        }
    }
    public static void insertionSort(int[] nums) {
        for(int i = 0; i < nums.length; i++){
            int backup = nums[i];
            int j = i - 1;
            for(; j >= 0 && nums[j] > backup;j--) {
                nums[j+1] = nums[j];
            }
            nums[j+1] = backup;
        }
    }
    //For final exam unit testing is needed

}