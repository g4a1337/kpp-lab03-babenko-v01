package lab3;
import java.util.Arrays;
public final class JaggedArrayTask {
 private JaggedArrayTask(){}
 public static int[][]create(int rows,int base){
  if(rows<1||base<1)throw new IllegalArgumentException("Dimensions must be positive");
  int[][]jag=new int[rows][];
  for(int i=0;i<rows;i++){jag[i]=new int[base+i%3];for(int k=0;k<jag[i].length;k++)jag[i][k]=(i+1)*100+(k+1);}
  return jag;
 }
 public static void run(){System.out.println("Part C: jagged rows=3, base=2");for(int[]row:create(3,2))System.out.println(Arrays.toString(row));}
}
