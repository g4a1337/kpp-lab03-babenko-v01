package lab3;
import java.util.Arrays;
public final class ArrayObjectTask {
 private ArrayObjectTask(){}
 public static StudentRecord[]create(int count,int variant,int gradeBase){
  if(count<1)throw new IllegalArgumentException("Student count must be positive");
  StudentRecord[]students=new StudentRecord[count];
  for(int i=0;i<count;i++)students[i]=new StudentRecord("Student_"+variant+"_"+(i+1),gradeBase+i%5);return students;
 }
 public static StudentRecord bestStudent(StudentRecord[]students){
  if(students.length==0)throw new IllegalArgumentException("Student array is empty");
  StudentRecord best=students[0];for(StudentRecord student:students)if(student.getGrade()>best.getGrade())best=student;return best;
 }
 public static void run(){System.out.println("Part D: object array");StudentRecord[]students=create(5,1,70);System.out.println(Arrays.toString(students));System.out.println("Best student: "+bestStudent(students));}
}
