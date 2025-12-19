import java.util.*;

public class MinMax
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner( System.in );

		System.out.print("How many elements : ");
		int n = sc.nextInt();

		int arr[] = new int[n];

		for(int i=0; i<arr.length; i++)
		{
			arr[i] = sc.nextInt();
		}

		System.out.print("\nGiven Array : ");

		for(int i=0; i<arr.length; i++)
		{
			if(i > 0)
				System.out.print(" ");
			System.out.print(arr[i]);
		}

		int max = arr[0];
		int min = arr[0];
		
		for(int i=1; i<arr.length; i++)
		{
			if(min < arr[i])
			{
				min = arr[i];
			}
		}

		for(int i=1; i<arr.length; i++)
		{
			if(max > arr[i])
			{
				max = arr[i];
			}
		}

		System.out.println("\nMin : " + min);
		System.out.println("Max : " + max);
	}
}