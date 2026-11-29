package lab3;
import java.util.Arrays;
public final class Array1DTask {
 private Array1DTask(){}
 public static int[] generate(int n,int a,int b){
  if(n<1)throw new IllegalArgumentException("n must be positive");
  int[]x=new int[n];for(int i=0;i<n;i++)x[i]=Math.subtractExact(Math.multiplyExact(a,i),b);return x;
 }
 public static void swap(int[]x,int i,int j){
  java.util.Objects.checkIndex(i,x.length);java.util.Objects.checkIndex(j,x.length);
  int t=x[i];x[i]=x[j];x[j]=t;
 }
 public static int[] compress(int[]x){
  int count=0;for(int v:x)if(v>=0)count++;
  int[]result=new int[count];int k=0;for(int v:x)if(v>=0)result[k++]=v;return result;
 }
 private static void copies(int[]x){
  int[]alias=x,cloned=x.clone(),copied=Arrays.copyOf(x,x.length),system=new int[x.length];
  System.arraycopy(x,0,system,0,x.length);
  System.out.println("Before change: equals(alias,clone,copyOf,arraycopy) = "+Arrays.equals(x,alias)+", "+Arrays.equals(x,cloned)+", "+Arrays.equals(x,copied)+", "+Arrays.equals(x,system));
  System.out.println("Same reference: alias="+(x==alias)+", clone="+(x==cloned));
  x[0]+=100;
  System.out.println("Modified original/alias: "+Arrays.toString(alias));
  System.out.println("clone: "+Arrays.toString(cloned));
  System.out.println("copyOf: "+Arrays.toString(copied));
  System.out.println("arraycopy: "+Arrays.toString(system));
  System.out.println("After change: equals(alias,clone,copyOf,arraycopy) = "+Arrays.equals(x,alias)+", "+Arrays.equals(x,cloned)+", "+Arrays.equals(x,copied)+", "+Arrays.equals(x,system));
 }
 public static void run(){
  System.out.println("Part A: 1D array, compressMode=1 (remove negative)");
  int[]x=generate(10,2,5);System.out.println("Initial: "+Arrays.toString(x));
  int min=x[0],max=x[0];long sum=0;for(int v:x){min=Math.min(min,v);max=Math.max(max,v);sum+=v;}
  System.out.println("min="+min+", max="+max+", sum="+sum);
  Arrays.sort(x);System.out.println("Sorted: "+Arrays.toString(x));
  swap(x,0,9);System.out.println("Swap[0,9]: "+Arrays.toString(x));
  int[]compressed=compress(x);System.out.println("Compressed: "+Arrays.toString(compressed));copies(compressed);
 }
}
