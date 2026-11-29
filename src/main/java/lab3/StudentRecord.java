package lab3;
public final class StudentRecord {
 private final String name;private final int grade;
 public StudentRecord(String name,int grade){this.name=java.util.Objects.requireNonNull(name);this.grade=grade;}
 public String getName(){return name;}
 public int getGrade(){return grade;}
 @Override public String toString(){return name+": "+grade;}
}
