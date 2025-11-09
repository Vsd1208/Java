import java.util.*;
class Matrix{
	public static int[][] matrix(int r,int c){
	    int[][] mat=new int[r][c];
		for(int i=0;i<r;i++){
		    for(int j=0;j<c;j++){
		        mat[i][j]=(int)(Math.random()*10);
		}}
		return mat;
	}
	public static void add(int r,int c){
	    int[][] mat1=matrix(r,c);
		int[][] mat2=matrix(r,c);
		for(int i=0;i<r;i++)
		   System.out.println(Arrays.toString(mat1[i]));
		for(int i=0;i<r;i++)
		   System.out.println(Arrays.toString(mat2[i]));
		int[][] mat3=new int[r][c];
		for(int i=0;i<r;i++){
		    for(int j=0;j<c;j++){
		        mat3[i][j]=mat1[i][j]+mat2[i][j];}}
		for(int i=0;i<r;i++)
		   System.out.println(Arrays.toString(mat3[i]));
	    System.out.println("--------------------------");
	}
	public static void sub(int r,int c){
	    int[][] mat1=matrix(r,c);
		int[][] mat2=matrix(r,c);
		for(int i=0;i<r;i++)
		   System.out.println(Arrays.toString(mat1[i]));
		for(int i=0;i<r;i++)
		   System.out.println(Arrays.toString(mat2[i]));
		int[][] mat3=new int[r][c];
		for(int i=0;i<r;i++){
		    for(int j=0;j<c;j++){
		        mat3[i][j]=mat1[i][j]-mat2[i][j];}}
		for(int i=0;i<r;i++)
		   System.out.println(Arrays.toString(mat3[i]));
	    System.out.println("--------------------------");
	}
	public static void mul(int r,int c){
	    if(r==c){
	    int[][] mat1=matrix(r,c);
		int[][] mat2=matrix(r,c);
		for(int i=0;i<r;i++)
		   System.out.println(Arrays.toString(mat1[i]));
		for(int i=0;i<r;i++)
		   System.out.println(Arrays.toString(mat2[i]));
		int[][] mat3=new int[r][c];
		for(int i=0;i<r;i++){
		    for(int j=0;j<c;j++){
		        mat3[i][j]=mat1[i][j]*mat2[j][i];}}
		for(int i=0;i<r;i++)
		   System.out.println(Arrays.toString(mat3[i]));
	    System.out.println("--------------------------");
	}
	}
	public static void trans(int r,int c){
	    int[][] mat1=matrix(r,c);
		for(int i=0;i<r;i++)
		   System.out.println(Arrays.toString(mat1[i]));
		int[][] mat2=new int[r][c];
		for(int i=0;i<r;i++){
		    for(int j=0;j<c;j++){
		        mat2[i][j]=mat1[j][i];}}
		for(int i=0;i<r;i++)
		   System.out.println(Arrays.toString(mat2[i]));
	    System.out.println("--------------------------");
	}
	public static void det2(){
	    int[][] mat1=matrix(2,2);
		for(int i=0;i<2;i++)
		   System.out.println(Arrays.toString(mat1[i]));
		double det=(mat1[0][0]*mat1[1][1])-(mat1[1][0]*mat1[1][0]);
		System.out.println(det);
		System.out.println("--------------------------");
	}
	public static void det3(){
	    int[][] mat1=matrix(3,3);
		for(int i=0;i<3;i++)
		   System.out.println(Arrays.toString(mat1[i]));
		double det=(mat1[0][0]*((mat1[1][1]*mat1[2][2])-(mat1[1][2]*mat1[2][1])))-(mat1[0][1]*((mat1[2][2]*mat1[1][0])-(mat1[2][0]*mat1[1][2]))+(mat1[0][2]*((mat1[2][1]*mat1[1][0])-(mat1[2][0]*mat1[1][1]))));
		System.out.println(det);
		System.out.println("--------------------------");
	}
	public static void inverse(int r,int c){
	    int[][] mat1=matrix(r,c);
		double[][] adj=new double[r][c];
		double det=0;
        for(int i=0;i<r;i++){
		    for(int j=0;j<c;j++){
                mat1[i][j]=(int)(Math.pow(-1,i+j)*mat1[i][j]);}}
		for(int i=0;i<r;i++){
		    for(int j=0;j<c;j++){
		        adj[i][j]=mat1[j][i];}}
		for(int i=0;i<r;i++)
		   System.out.println(Arrays.toString(mat1[i]));
		for(int i=0;i<r;i++){
		    for(int j=0;j<c;j++){
			    if(r==2 && c==2)
				 det=(mat1[0][0]*mat1[1][1])-(mat1[1][0]*mat1[1][0]); 
				else
				 det=(mat1[0][0]*((mat1[1][1]*mat1[2][2])-(mat1[1][2]*mat1[2][1])))-(mat1[0][1]*((mat1[2][2]*mat1[1][0])-(mat1[2][0]*mat1[1][2]))+(mat1[0][2]*((mat1[2][1]*mat1[1][0])-(mat1[2][0]*mat1[1][1]))));
                adj[i][j]=mat1[i][j]/det;}}
		for(int i=0;i<r;i++)
		   System.out.println(Arrays.toString(adj[i]));
	    System.out.println("--------------------------");
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int r=sc.nextInt();
		int c=sc.nextInt();
		add(r,c);
		sub(r,c);
		mul(r,c);
		trans(r,c);
		det2();
		det3();
		inverse(2,2);
		inverse(3,3);
	}
}