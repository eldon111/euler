package com.emathias.projecteuler;

public class Problem003 implements EulerProblem {
	
	@Override
	public String run() {
		
		double num = 600851475143d;
		double primeFactor = 0d;
		
		for (int i = 1; i < Math.sqrt(num); i++) {
			if (num % i == 0) {
				if (EulerUtils.isPrime(i)) {
					primeFactor = i;
				}
			}
		}
		
		return Double.toString(primeFactor);
	}
	
	@Override
	public String name() {
		return "Problem 3";
	}
	
}
