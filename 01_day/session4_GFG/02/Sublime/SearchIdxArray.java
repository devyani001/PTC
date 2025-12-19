import java.util.*;

public class SearchIdxArray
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

		int key;
		boolean found = false;

		System.out.print("\nEnter key u wanna search : ");
		key = sc.nextInt();

		for(int i=0; i<arr.length; i++)
		{
			if(arr[i] == key)
			{
				System.out.print("\nKey : " + arr[i] + " found at index : " + i);
				found = true;
				break;
			}
		}

		if(!found)
		{
			System.out.print("\nKey Does not Exist!!!");
		}
	}
}