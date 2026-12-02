package arrays;

public class Multidimensionalarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr=new int[3][3];
		arr[0][0]=23;
		arr[0][1]=45;
		arr[0][2]=56;
		arr[1][0]=78;
		for(int i=0;i<1;i++) {
			for(int j=0;j<2;j++) {
				System.out.println(arr[i][j]);
			}
			
		}

	}

}
