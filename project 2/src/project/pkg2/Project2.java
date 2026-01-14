
package project.pkg2;

import java.util.Scanner;
public class Project2 {

    
    public static void main(String[] args) {
      Scanner input=new Scanner (System.in);
       
                               //to enter the size of array
      System.out.println("Enter number of employer");
int size =input.nextInt();
int arrsalary[]=new int[size];
String arrnames[]=new String[size];
String arrdepartment[]=new String[size];
int arrid[]=new int[size];

                             //to put the enformitions in the array

    for(int i=0;i<arrnames.length;i++){
     System.out.println("Enter your name"+(i+1));
     arrnames[i]=input.next();
     
     System.out.println("Enter your salary"+(i+1));
     arrsalary[i]=input.nextInt();
     if(arrsalary[i]<0){
     System.out.println("the salary must be positive");
     i--;continue;}
     
     System.out.println("Enter your department"+(i+1));
     arrdepartment[i]=input.next();
     
     System.out.println("Enter your ID for imployer number"+(i+1));
     arrid[i]=input.nextInt();
 
}
                             //to display the informetions 
    
    for(int i=0;i<arrnames.length;i++){ 
    System.out.println(arrnames[i] +" | "+arrsalary[i]+" | "+arrid[i]+"  |  "+arrdepartment[i]);
    System.out.println("_____________");
} 
                           //to search of any elements of array
    
for (;;){
     boolean f=false;
    System.out.println("if you won't to search put 0 to search put 1");
    int x=input.nextInt();
        if(x==0){break;}
        else if(x!=1){System.out.println("invalid number to search put 1 to end put 0 ");
       continue; } 
       
        System.out.println("Enter the id you are searching for ");
        int search=input.nextInt();
                for (int i=0;i<arrnames.length;i++){
                if(arrid[i]==search){
                   f=true;
          System.out.println("found the name is : "+arrnames[i]+"   and his salary is :"   +arrsalary[i]+"and the department of the employer is   "+arrdepartment[i]);break;}
        } 
        if(f==false)
        System.out.println("not found");     
}
                           //to change the salary of any employer
       
 for(;;){
        boolean z=false;
      System.out.println("if you want to change salary  put 1 to end put 0"); 
       int in=input.nextInt();
        if(in==0){System.out.println("bye");break;}
        else if(in!=1){System.out.println("invalid number to search put 1 to end put 0 ");continue;}
        
         System.out.println("enter the id of the employer");
      int replace=input.nextInt();
      
      System.out.println("Enter new salary");
       int newsalary=input.nextInt();
       if(newsalary<0){ System.out.println("the salary must be positive");
     continue;
       }
    for (int i=0;i<arrsalary.length;i++){ 
          if(replace==arrid[i]){
          arrsalary[i]=newsalary;
          z=true;
          break;}       
     }
  if(z==false) System.out.println("not found");     
 }
                            // to display the informetions after change
 
  for(int i=0;i<arrnames.length;i++){ 
    System.out.println(""+arrnames[i] +" | "+arrsalary[i]+" | "+arrid[i]+"  |  "+arrdepartment[i]);
    System.out.println("_____________");
}   
 
   }  
    }

    

 




    
    

