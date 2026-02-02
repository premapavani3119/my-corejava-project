package com.arrays;
//This program finds the maximum area of water that can be stored between two lines represented by an array.
/*arr[1] = 8, arr[6] = 10
Minimum height = 8
Width = 6 - 1 = 5
Area = 8 × 5 = 40 */
// TC = o(n)
//int arr[] = { 1, 8, 5, 7, 9, 8, 10 };
public class Maxareaofwater {
	public static void main(String[] args) {
		//int original = 0;
		int arr[] = { 4,2,5, 7, 6,6, 10 };
		int left = 0;
		int right = arr.length-1;
		int maxarea=0;
		while(left<right) { // checks indexes
			int height  =Math.min(arr[left],arr[right]);
			int width =right - left;
			int dumymaxarea= height * width;
			
			if(dumymaxarea>maxarea) {
				 maxarea=dumymaxarea;
		}// moves forward through array
		if(arr[left] < arr[right]) {// checks array elements
			left++;
		}
		else {
			right--;
		}
	}
	System.out.println("max area filled with water: " + maxarea);
	}
}
// time complexcity -- o(n)2
		/*for (int i = 0; i < arr.length; i++) {
			int element = 0;
			int max = 0;
			for (int j = i + 1; j < arr.length; j++) {
				element = Math.min(arr[i], arr[j]);// for find min length
				// for units find
				int unit = j - i;
				int dumymax = element * unit;

				if (dumymax > max) {
					 max=dumymax ;
				}
			}
			if (max > original) {
				original = max;
			}
		}
		System.out.println(original);*/

	
	

