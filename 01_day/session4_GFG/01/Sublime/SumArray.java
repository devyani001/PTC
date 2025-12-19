import java.io.*;

public class SumArray
{
	public static void main(String args[]) throws IOException
	{
		BufferedReader br = new BufferedReader( new InputStreamReader( System.in ) );
		System.out.print("How many elements : ");
		int n = Integer.parseInt(br.readLine());

		int arr[] = new int[n];

		for(int i=0; i<arr.length; i++)
		{
			arr[i] = Integer.parseInt(br.readLine());
		}

		int sum = 0;

		for(int i=0; i<arr.length; i++)
		{
			sum = sum + arr[i];
		}

		System.out.println("sum : " + sum);
	}
}