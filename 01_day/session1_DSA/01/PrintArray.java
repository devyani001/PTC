import java.io.*;

public class PrintArray
{
	public static void main(String args[]) throws IOException
	{
		BufferedReader br = new BufferedReader( new InputStreamReader( System.in ) );

		System.out.print("How many elements : ");
		int n = Integer.parseInt(br.readLine());

		int arr[] = new int[n];

		for(int i=0; i<arr.length; i++)
		{
			arr[i] = Integer.parseInt( br.readLine() );
		}

		System.out.print("\nArray Elements : ");

		for(int i=0; i<arr.length; i++)
		{
			if(i>0)
				System.out.print(" ");

			System.out.print(arr[i]);
		}
	}
}