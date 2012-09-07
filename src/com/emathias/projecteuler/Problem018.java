package com.emathias.projecteuler;

public class Problem018 implements EulerProblem {
	
	@Override
	public String run() {
		
		String pyramidString = "75\n" + "95 64\n" + "17 47 82\n"
				+ "18 35 87 10\n" + "20 04 82 47 65\n" + "19 01 23 75 03 34\n"
				+ "88 02 77 73 07 63 67\n" + "99 65 04 28 06 16 70 92\n"
				+ "41 41 26 56 83 40 80 70 33\n"
				+ "41 48 72 33 47 32 37 16 94 29\n"
				+ "53 71 44 65 25 43 91 52 97 51 14\n"
				+ "70 11 33 28 77 73 17 78 39 68 17 57\n"
				+ "91 71 52 38 17 14 91 43 58 50 27 29 48\n"
				+ "63 66 04 68 89 53 67 30 73 16 69 87 40 31\n"
				+ "04 62 98 27 23 09 70 98 73 93 38 53 60 04 23";
		
		return computeTriangle(parsePyramid(pyramidString));
	}
	
	public int[][] parsePyramid(String pyramidString) {
		
		String[] rows = pyramidString.split("\\n");
		
		int[][] pyramid = new int[rows.length][];
		
		for (int i = 0; i < rows.length; i++) {
			String[] nums = rows[i].split("\\s+");
			pyramid[i] = new int[nums.length];
			for (int j = 0; j < nums.length; j++) {
				pyramid[i][j] = Integer.parseInt(nums[j]);
			}
		}
		
		return pyramid;
	}
	
	public String computeTriangle(int[][] triangle) {
		
		for (int i = triangle.length - 2; i >= 0; i--) {
			for (int j = 0; j < triangle[i].length; j++) {
				triangle[i][j] += Math.max(triangle[i + 1][j],
						triangle[i + 1][j + 1]);
			}
		}
		
		return Integer.toString(triangle[0][0]);
	}
	
	@Override
	public String name() {
		return "Problem 18";
	}
	
}
