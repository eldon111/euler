package com.emathias.projecteuler;

import java.util.ArrayList;
import java.util.List;

public class EulerUtils {
	
	public static int[] multiply(int[] n1, int[] n2) {
		return null;
	}
	
	public static long[] findCollatzChain(long num) {
		
		List<Long> chain = new ArrayList<Long>();
		long[] numbers;
		
		while (num > 1) {
			chain.add(num);
			if (num % 2 == 0) {
				num >>= 1;
			} else {
				num *= 3;
				num++;
			}
		}
		chain.add(num); // finish off with the final '1'
		
		numbers = new long[chain.size()];
		for (int i = 0; i < chain.size(); i++) {
			numbers[i] = chain.get(i);
		}
		
		return numbers;
	}
	
	public static int[] findFactors(int num) {
		
		List<Integer> tmp = new ArrayList<Integer>();
		int[] factors;
		
		for (int i = 1; i <= Math.sqrt(num); i++) {
			if (num % i == 0) {
				tmp.add(i);
				if (i != num / i)
					tmp.add(num / i);
			}
		}
		
		factors = new int[tmp.size()];
		for (int i = 0; i < tmp.size(); i++) {
			factors[i] = tmp.get(i);
		}
		
		return factors;
	}
	
	public static boolean isPrime(double num) {
		
		if (num == 2 || num == 3) {
			return true;
		}
		
		if ((num - 1) % 6 == 0 || (num + 1) % 6 == 0) {
			for (int i = 2; i <= Math.sqrt(num); i++) {
				if (num % i == 0) {
					return false;
				}
			}
			return true;
		}
		
		return false;
	}
}
