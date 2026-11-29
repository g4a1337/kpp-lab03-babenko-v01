package lab3;
import java.util.Arrays;
public class SelfCheck {
 private static void check(boolean ok){if(!ok)throw new AssertionError("Check failed");}
 public static void main(String[]args){
  int[]x=Array1DTask.generate(10,2,5);check(Arrays.equals(x,new int[]{-5,-3,-1,1,3,5,7,9,11,13}));
  Array1DTask.swap(x,0,9);check(Arrays.equals(Array1DTask.compress(x),new int[]{13,1,3,5,7,9,11}));
  check(Array1DTask.compress(new int[]{-3,-1}).length==0);
  int[][]m=Array2DTask.create(3,4);Array2DTask.swapRows(m,0,2);Array2DTask.swapColumns(m,0,3);
  check(Arrays.deepEquals(m,new int[][]{{34,32,33,31},{24,22,23,21},{14,12,13,11}}));
  int[][]j=JaggedArrayTask.create(3,2);check(j[0].length==2&&j[1].length==3&&j[2].length==4&&j[2][3]==304);
  StudentRecord best=ArrayObjectTask.bestStudent(ArrayObjectTask.create(5,1,70));check(best.getName().equals("Student_1_5")&&best.getGrade()==74);
  System.out.println("Self-checks: PASS");
 }
}
