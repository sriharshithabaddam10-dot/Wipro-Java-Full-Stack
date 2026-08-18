package wiproprojects;
import java.util.*;

public class demo2 {

	//Problem 1 - Sum and Average
	static void problem1() {
		int[] a = {10,20,30,40,50};
		int sum = 0;
		for(int i=0;i<a.length;i++)
			sum += a[i];
		double avg = (double)sum / a.length;
		System.out.println("Sum = " + sum);
		System.out.println("Average = " + avg);
	}

	//Problem 2 - Maximum and Minimum
	static void problem2() {
		int[] a = {12,45,7,89,23,56};
		int max = a[0], min = a[0];
		for(int i=1;i<a.length;i++) {
			if(a[i] > max)
				max = a[i];
			if(a[i] < min)
				min = a[i];
		}
		System.out.println("Maximum = " + max);
		System.out.println("Minimum = " + min);
	}

	//Problem 3 - Search Element
	static void problem3() {
		Scanner sc = new Scanner(System.in);
		int[] a = {1,4,34,56,7};
		System.out.print("Enter number to search: ");
		int key = sc.nextInt();
		int index = -1;
		for(int i=0;i<a.length;i++) {
			if(a[i] == key) {
				index = i;
				break;
			}
		}
		System.out.println(index);
	}

	//Problem 4 - ASCII to Character
	static void problem4() {
		int[] a = {65,66,67,68,69,70};
		for(int i=0;i<a.length;i++)
			System.out.print((char)a[i] + " ");
	}

	//Problem 5 - Largest 2 and Smallest 2
	static void problem5() {
		int[] a = {45,12,78,3,90,23,1};
		Arrays.sort(a);
		System.out.println("Smallest : " + a[0] + " " + a[1]);
		System.out.println("Largest : " + a[a.length-2] + " " + a[a.length-1]);
	}

	//Problem 6 - Sort Array
	static void problem6() {
		int[] a = {34,12,56,1,90,8};
		Arrays.sort(a);
		System.out.print("Sorted Array : ");
		for(int i=0;i<a.length;i++)
			System.out.print(a[i] + " ");
	}

	//Problem 7 - Remove Duplicate Elements
	static void problem7() {
		int[] a = {12,34,12,45,67,89};
		System.out.print("Array without duplicates : ");
		for(int i=0;i<a.length;i++) {
			boolean duplicate = false;
			for(int j=0;j<i;j++) {
				if(a[i] == a[j]) {
					duplicate = true;
					break;
				}
			}
			if(!duplicate)
				System.out.print(a[i] + " ");
		}
	}
	//Problem 8 - Sum ignoring numbers between 6 and 7
	static void problem8() {
		int[] a={10,3,6,1,2,7,9};
		int sum=0;
		boolean ignore=false;
		for(int i=0;i<a.length;i++) {
			if(a[i]==6)
				ignore=true;
			if(!ignore)
				sum+=a[i];
			if(a[i]==7 && ignore)
				ignore=false;
		}
		System.out.println("Sum = "+sum);
	}

	//Problem 9 - Remove all 10's
	static void problem9() {
		int[] a={1,10,10,2};
		int[] b=new int[a.length];
		int j=0;
		for(int i=0;i<a.length;i++)
			if(a[i]!=10)
				b[j++]=a[i];
		for(int i=0;i<b.length;i++)
			System.out.print(b[i]+" ");
	}

	//Problem 10 - Even numbers before Odd numbers
	static void problem10() {
		int[] a={1,0,1,0,0,1,1};
		int[] b=new int[a.length];
		int k=0;
		for(int i=0;i<a.length;i++)
			if(a[i]%2==0)
				b[k++]=a[i];
		for(int i=0;i<a.length;i++)
			if(a[i]%2!=0)
				b[k++]=a[i];
		for(int i=0;i<b.length;i++)
			System.out.print(b[i]+" ");
	}

	//Problem 11 - Check only 1 and 4
	static void problem11() {
		int[] a={1,4,1,4};
		boolean flag=true;
		for(int i=0;i<a.length;i++) {
			if(a[i]!=1 && a[i]!=4) {
				flag=false;
				break;
			}
		}
		System.out.println(flag);
	}

	//Problem 12 - Middle Way
	static void problem12() {
		int[] a={1,2,3};
		int[] b={4,5,6};
		int[] c={a[1],b[1]};
		for(int i=0;i<c.length;i++)
			System.out.print(c[i]+" ");
	}

	//Problem 13 - Reverse 2x2 Array
	static void problem13() {
		Scanner sc=new Scanner(System.in);
		int[][] a=new int[2][2];
		System.out.println("Enter 4 numbers:");
		for(int i=0;i<2;i++)
			for(int j=0;j<2;j++)
				a[i][j]=sc.nextInt();

		System.out.println("Given Array:");
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++)
				System.out.print(a[i][j]+" ");
			System.out.println();
		}

		System.out.println("Reverse Array:");
		for(int i=1;i>=0;i--) {
			for(int j=1;j>=0;j--)
				System.out.print(a[i][j]+" ");
			System.out.println();
		}
	}

	//Problem 14 - Largest Number in 3x3 Array
	static void problem14() {
		Scanner sc=new Scanner(System.in);
		int[][] a=new int[3][3];
		int max;

		System.out.println("Enter 9 numbers:");
		for(int i=0;i<3;i++)
			for(int j=0;j<3;j++)
				a[i][j]=sc.nextInt();

		System.out.println("Given Array:");
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++)
				System.out.print(a[i][j]+" ");
			System.out.println();
		}

		max=a[0][0];
		for(int i=0;i<3;i++)
			for(int j=0;j<3;j++)
				if(a[i][j]>max)
					max=a[i][j];

		System.out.println("Largest Number = "+max);
	}
}