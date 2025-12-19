import java.io.*;

public class MaxArray
{
	public static void main(String args[])throws IOException
	{
		BufferedReader br = new BufferedReader( new InputStreamReader( System.in ) );

		System.out.print("How many elements : ");
		int n = Integer.parseInt(br.readLine());

		int arr[] = new int[n];

		for(int i=0; i<arr.length; i++)
		{
			arr[i] = Integer.parseInt(br.readLine());
		}

		System.out.print("Given Array : ");
		for(int i=0; i<arr.length; i++)
		{
			if(i > 0)
				System.out.print(" ");

			System.out.print(arr[i]);
		}

		int max = arr[0];

		for(int i=0; i<arr.length; i++)
		{
			if(max < arr[i])
			{
				max = arr[i];
			}
		}

		System.out.println("\nMaximum Element in an Array : " + max);
	}	
}