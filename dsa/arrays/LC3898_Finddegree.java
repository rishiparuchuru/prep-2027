
public class LC3898_Finddegree {
    public int[] findDegrees(int[][] matrix) {
        int[] arr=new int[matrix.length];
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                arr[i]+=matrix[i][j];
            }
        }
        return arr;
    }
}

