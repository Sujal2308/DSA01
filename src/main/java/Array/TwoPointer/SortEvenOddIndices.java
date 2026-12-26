//! https://leetcode.com/problems/sort-even-and-odd-indices-independently/
package Array.TwoPointer;

import java.util.ArrayList;
import java.util.Collections;

public class SortEvenOddIndices {

        public int[] sortEvenOdd(int[] nums) {
            ArrayList<Integer> even = new ArrayList<>();
            ArrayList<Integer> odd = new ArrayList<>();

            for(int i=0; i<nums.length; i++){
                if(i%2==0) even.add(nums[i]);
                else odd.add(nums[i]);
            }

            Collections.sort(even);
            Collections.sort(odd);

            int[] arr = new int[nums.length];
            int x = 0;
            int y = 0;
            for(int i=0; i<arr.length; i++){
                if(i%2==0){
                    arr[i] = even.get(x);
                    x++;
                }
                else{
                    arr[i] = odd.get(odd.size()-y-1);
                    y++;
                }
            }

            return arr;

        }
    }

