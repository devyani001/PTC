import java.util.*;

public class EvenOdd
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);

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

		int countEven = 0;
		int countOdd  = 0;

		for(int i=0; i<arr.length; i++)
		{
			if(arr[i] % 2 == 0)
			{
				System.out.print("\nEven : " + arr[i]);
				countEven++;
			}
			else
			{
				System.out.print("\nOdd  : " + arr[i]);
				countOdd++;
			}
		}

		System.out.print("\ncount of Even : " + countEven);
		System.out.print("\ncount of Odd  : " + countOdd);

	}
}