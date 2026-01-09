
public class ptionDemo2 {

	public static void main(String[] args) {
		int x[]= {10,20,30,40,50};
		//for ( int i=0 ;i <= x.length ; i++) {
		try {
		for(int i=0;i<x.length;i++) {
			System.out.print(x[i]+" ");
		}
		}
		catch (ption obj) {
			// TODO: handle ption
			System.out.println("i values crosses the array index range");
		}
		System.out.println("Task Completed");
	}
}