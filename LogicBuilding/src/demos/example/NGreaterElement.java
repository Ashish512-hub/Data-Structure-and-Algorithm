package demos.example;

import java.util.Arrays;

public class NGreaterElement {

	public int [] nextgreaterElement(int[] nums1, int[] nums2) {
		int ans[] = new int [nums1.length]; 
		Arrays.fill(ans, -1);
		for(int i=0 ; i<nums1.length; i++)
		{
			for(int j = 0 ; j<nums2.length; j++) {
				if(nums1[i]==nums2[j]) {
					for(int k=j+1;k<nums2.length;k++) {
						if(nums2[k] > nums2[j]) {
							ans[i]=nums2[i];
							break;
						}
					}	break;
				}
				}
		}
			return ans;
		
		}

	public static void main(String[] args) {
		int nums1[] = { 4, 1, 2 };
		int nums2[] = { 1, 3, 4, 2 };
		
		NGreaterElement obj = new NGreaterElement();

		System.out.println(Arrays.toString(obj.nextgreaterElement(nums1, nums2)));

	}
}
