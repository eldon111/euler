package com.emathias.projecteuler;

public class Problem026 implements EulerProblem {
	
	@Override
	public String run() {
		
		int maxRepeatingDigits = 0;
		int maxRepeatingNum = 0;
		int digitsToCalc = 5000;
		
		for (int i = 1; i < 1000; i++) {
			int[] num = EulerUtils.oneDividedBy(i, digitsToCalc);
			boolean isRepeating = true;
			
			for (int j = 0; j < digitsToCalc; j++) {
				for (int k = 1; k < (digitsToCalc - j) / 2; k++) {
					isRepeating = true;
					for (int l = j; l < j + k; l++) {
						for (int m = l; m < digitsToCalc; m += k) {
							if (num[l] != num[m]) {
								isRepeating = false;
								break;
							}
						}
					}
					if (isRepeating) {
						if (k > maxRepeatingDigits) {
							maxRepeatingDigits = k;
							maxRepeatingNum = i;
						}
						
						break;
					}
				}
				if (isRepeating) {
					break;
				}
			}
		}
		System.out.println("Done.");
		return Integer.toString(maxRepeatingNum);
	}
	
	@Override
	public String name() {
		return "Problem 26";
	}
	
}
