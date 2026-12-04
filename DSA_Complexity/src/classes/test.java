package classes;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class test {

	public static void main(String[] args) throws FileNotFoundException {
		long time;
		
		long startTime;
		long stopTime;
		
		// .txt file to output into.  had to google how to do this
		PrintWriter out1 = new PrintWriter("C:\\Users\\elija\\Downloads\\DSA_Complexity_Results_Problem1.txt");
		PrintWriter out2 = new PrintWriter("C:\\Users\\elija\\Downloads\\DSA_Complexity_Results_Problem2.txt");
		PrintWriter out3 = new PrintWriter("C:\\Users\\elija\\Downloads\\DSA_Complexity_Results_Problem3.txt");
		PrintWriter out4 = new PrintWriter("C:\\Users\\elija\\Downloads\\DSA_Complexity_Results_Problem4.txt");
		PrintWriter out5 = new PrintWriter("C:\\Users\\elija\\Downloads\\DSA_Complexity_Results_Problem5.txt");
		
		out1.println("n,time");
		out2.println("n,time");
		out3.println("n,time");
		out4.println("n,time");
		out5.println("n,time");
		
		/*
		 * +-----------+
		 * | PROBLEM 1 |
		 * +-----------+
		 */	
		System.out.println("PROBLEM 1:");
		for (int i = 100; i <= 100000; i += 100) {
			
			// fill array with random number 0-99
			int arr[] = new int[i];
			for (int j = 0; j < i; j++) {
				arr[j] = (int) (Math.random() * 100) + 1;
			}
				
			// time and call functions.  add that to time
			startTime = System.nanoTime();
			question1(arr);
			stopTime = System.nanoTime();
				
			time = (stopTime - startTime);	
			System.out.println("Problem 1: " + time);
			
			// output readable by excel:
			out1.println(i + "," + time);
		}
		out1.close();
		
		
		
		/*
		 * +-----------+
		 * | PROBLEM 2 |
		 * +-----------+
		 */	
		System.out.println("\nPROBLEM 2:");
		for (int i = 100; i <= 100000; i += 100) {
			
			// fill array with random number 0-99
			int arr[] = new int[i];
			for (int j = 0; j < i; j++) {
				arr[j] = (int) (Math.random() * 100) + 1;
			}
				
			// time and call functions.  add that to time
			startTime = System.nanoTime();
			question2(arr);
			stopTime = System.nanoTime();
			
			time = (stopTime - startTime);
			System.out.println("Problem 2: " + time);	

			out2.println(i + "," + time);
		}
		out2.close();
		
		
		
		/*
		 * +-----------+
		 * | PROBLEM 3 |
		 * +-----------+
		 */	
		System.out.println("\nPROBLEM 3:");
		for (int i = 100; i <= 100000; i += 100) {
			
			// fill array with random number 0-99
			int arr[] = new int[i];
			for (int j = 0; j < i; j++) {
				arr[j] = (int) (Math.random() * 100) + 1;
			}
				
			// time and call functions.  add that to time
			startTime = System.nanoTime();
			question3(arr);
			stopTime = System.nanoTime();
			
			time = (stopTime - startTime);
			System.out.println("Problem 3: " + time);
			
			out3.println(i + "," + time);
		}
		out3.close();
		
		
		
		/*
		 * +-----------+
		 * | PROBLEM 4 |
		 * +-----------+
		 */	
		System.out.println("\nPROBLEM 4:");
		for (int i = 100; i <= 100000; i += 100) {
			
			// fill array with random number 0-99
			int arr[] = new int[i];
			for (int j = 0; j < i; j++) {
				arr[j] = (int) (Math.random() * 100) + 1;
			}
			
			// time and call functions.  add that to time
			startTime = System.nanoTime();
			question4(arr);
			stopTime = System.nanoTime();
			
			time = (stopTime - startTime);
			System.out.println("Problem 4: " + time);
			
			out4.println(i + "," + time);
		}
		out4.close();
		
		
		
		/*
		 * +-----------+
		 * | PROBLEM 5 |
		 * +-----------+
		 */	
		System.out.println("\nPROBLEM 5:");
		for (int i = 10; i <= 1000; i += 10) {
			
			// fill array with random number 0-99
			int arr[] = new int[i];
			for (int j = 0; j < i; j++) {
				arr[j] = (int) (Math.random() * 100) + 1;
			}
			
			// time and call functions.  add that to time
			startTime = System.nanoTime();
			question5(arr, arr);
			stopTime = System.nanoTime();

			time = (stopTime - startTime);
			System.out.println("Problem 5: " + time);
			
			out5.println(i + "," + time);
		}
		out5.close();
		
	}
	
	
	
	public static int question1(int[] arr) {
		int n = arr.length, total = 0;
		for (int j = 0; j < n; j ++)
			total += arr[j];
		return total;
	}
	
	public static int question2(int[] arr) {		
		int n = arr.length, total = 0;
		for (int j = 0; j < n; j += 2)
			total += arr[j];
		return total;
	}
	
	public static int question3(int[] arr) {
		int n = arr.length, total = 0;
		for (int j = 0; j < n; j++)
			for (int k = 0; k <= j; k++)
				total += arr[j];
		return total;
	}
	
	public static int question4(int[] arr) {		
		int n = arr.length, prefix = 0, total = 0;
		for (int j = 0; j < n; j++) {
			prefix += arr[j];
			total += prefix;
		}
		return total;
	}
	
	public static int question5(int[] first, int[] second) { 
		int n = first.length, count = 0;
		for (int i = 0; i < n; i++) {
			int total = 0;
			for (int j = 0; j < n; j++)
				for (int k = 0; k <= j; k++)
					total += first[k];
			if (second[i] == total) count++;
		}
		return count;
	}
}