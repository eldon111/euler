package com.emathias.projecteuler;

public class Problem010 implements EulerProblem {
	
	@Override
	public String run() {
		
		long sum = 0;
		
		for (int i = 2; i < 2000000; i++) {
			if (EulerUtils.isPrime(i)) {
				sum += i;
			}
		}
		
		return Long.toString(sum);
	}
	
	@Override
	public String name() {
		return "Problem 10";
	}
	
}
