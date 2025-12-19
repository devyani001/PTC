import java.io.*;

public class ArrayPractice
{
	public static void main(String args[]) throws IOException
	{
		BufferedReader br = new BufferedReader( new InputStreamReader( System.in ) );

		System.out.print("How many elements you want : ");
		int n = Integer.parseInt(br.readLine());

		int arr[] = new int[n];

		for(int i=0; i<arr.length; i++)
		{
			arr[i] = Integer.parseInt(br.readLine());
		}

		System.out.print("Array elements : ");
		for(int i=0; i<arr.length; i++)
		{
			System.out.print(arr[i] + " ");
		}

		System.out.print("\nReversed Array : ");

		for(int i=0; i<arr.length - 1; i++)
		{
			for(int j=arr.length; i>0; i--)
			{
				temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;	
			}
			
		}

		for(int i=0; i<arr.length; i++)
		{
			System.out.print(arr[i] + " ");
		}

	}
}