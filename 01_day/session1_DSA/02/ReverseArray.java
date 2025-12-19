import java.util.*;

public class ReverseArray
{
	public static void main( String args[] )
	{
		Scanner sc = new Scanner( System.in );

		System.out.print("How many elements : ");
		int n = sc.nextInt();

		int arr[] = new int[n];

		for(int i=0; i<arr.length; i++)
		{
			arr[i] = sc.nextInt();
		}

		System.out.print("Given Array : ");
		for(int i=0; i<arr.length; i++)
		{
			if(i > 0)
				System.out.print(" ");

			System.out.print(arr[i]);
		}

		// Reversing array - Logic
		int temp;
		int i = 0;
		int j = n-1;

		for(int k=0; k<arr.length; k++)
		{
			if( i<j )
			{
				temp   = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;

				i++;
				j--;	
			}
			
		}

		System.out.print("\nReversed Array : ");
		for(int z=0; z<arr.length; z++)
		{
			if(z > 0)
				System.out.print(" ");

			System.out.print(arr[z]);
		}
	}
}