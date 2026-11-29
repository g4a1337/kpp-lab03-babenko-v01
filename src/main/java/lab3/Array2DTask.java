package lab3;
import java.util.Arrays;
public final class Array2DTask {
 private Array2DTask(){}
 public static int[][]create(int rows,int cols){
  if(rows<1||cols<1)throw new IllegalArgumentException("Dimensions must be positive");
  int[][]m=new int[rows][cols];for(int i=0;i<rows;i++)for(int j=0;j<cols;j++)m[i][j]=(i+1)*10+(j+1);return m;
 }
 public static void swapRows(int[][]m,int a,int b){
  java.util.Objects.checkIndex(a,m.length);java.util.Objects.checkIndex(b,m.length);
  int[]tmp=m[a];m[a]=m[b];m[b]=tmp;
 }
 public static void swapColumns(int[][]m,int a,int b){
  if(m.length==0)throw new IllegalArgumentException("Matrix is empty");
  int cols=m[0].length;java.util.Objects.checkIndex(a,cols);java.util.Objects.checkIndex(b,cols);
  for(int[]row:m)if(row.length!=cols)throw new IllegalArgumentException("Matrix must be rectangular");
  for(int[]row:m){int tmp=row[a];row[a]=row[b];row[b]=tmp;}
 }
 private static void print(int[][]m){for(int[]row:m)System.out.println(Arrays.toString(row));}
 public static void run(){
  System.out.println("Part B: matrix 3x4");int[][]m=create(3,4);print(m);
  swapRows(m,0,2);System.out.println("Rows[0,2] swapped:");print(m);
  swapColumns(m,0,3);System.out.println("Columns[0,3] swapped:");print(m);
 }
}
