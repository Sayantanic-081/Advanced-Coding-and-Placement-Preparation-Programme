import java.util.*;
public class Array_Trans {
    public static void main(String[]args){
       Scanner sc=new Scanner(System.in);
       int n,i;
       long k,median,result;
       n=sc.nextInt();
       k=sc.nextLong();
       long [] a=new long [n];
       for(i=0;i<n;i++){
           a[i]=sc.nextLong();
       }
           if(isPossible(a,k)){
               median=findMedian(a);
               result=operation(a,median,k);
           }
           else{
               result=-1;
           }
           System.out.println(result);
       }
       
      static boolean isPossible(long[]a,long k){
          for(int i=1;i<a.length;i++){
              if((a[i]-a[0])%k!=0){
                  return false;
              }
              
              
          }
          return true;
          
      }
      
      
      static long findMedian(long[]a){
          long [] temp=a.clone();
          Arrays.sort(temp);
          int med=temp.length/2;
          return temp[med];
      }
      
      static long operation(long [] a, long med, long k){
          long opr=0;
          for(int i=0;i<a.length;i++){
              opr=opr+Math.abs(a[i]-med)/k;
          }
          return opr;
      }
    }
