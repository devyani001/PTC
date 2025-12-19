import java.util.*;

public class SecMax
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
		int SecondMax = Integer.MIN_VALUE;
		
		for(int i=1; i<arr.length; i++)
		{
			if(max < arr[i])
			{
				SecondMax = max;
				max = arr[i];
			}
			else if(max > arr[i] && SecondMax < arr[i])
			{
				SecondMax = arr[i];
			}
			
		}

		if( SecondMax == Integer.MIN_VALUE )
		{
			System.out.print("\nSecond largest Does not exist !!!");
		}
		else
		{
			System.out.print("\nSecond max : " + SecondMax);
		}

	}
}