/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package carwashsystem;
import java.io.*;
import java.util.*;
/**
 *
 * @author sdyma
 */
public class CarWashSystem  {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args)throws FileNotFoundException {
 
       QueueOfCostumer cus=new QueueOfCostumer();
       QueueOfService servWash=new QueueOfService(20);
       QueueOfService servpol=new QueueOfService(20);
       stackOfBN billNum=new stackOfBN(40);
       
       File in=new File("inn.txt");
       File out=new File("opp.txt");
       
       Scanner read=new Scanner(in);
       PrintWriter write = new PrintWriter(out);
        write.println("                   car wash system                ");
        write.println("--------------------------------------------------");
        int biln=1;
        int totalp=0;
        int totalw=0;
       while(read.hasNext()){
           String command=read.next();
          
           if(command.equals("Register")){
               
               String fname=read.next();
               String lname=read.next();
               String service=read.next();
              
               Customer cu=new Customer(fname,lname,service,biln,null);
               biln++;
               cus.enqueue(cu);
              write.println(cu.getFirstName()+cu.getLastName()+"		  "+"REGISTER in main queue  	requested service:"+cu.getserviceName());
           }
           else if(command.equals("Serve")){
               
               Customer cto=cus.dequeue();
               
               if(cto.getserviceName().equals("Wash")){
                   if(!servWash.isFull()){
                       servWash.enqueue(cto);
                       write.println(cto.getFirstName()+cto.getLastName()+"		  "+"want wash car service with bill num:"+cto.getBN());
                   }
                   else{
                       write.println("		  sorry but the car wash service isnt avalible ");
                   }
               
               }
    
               else if(cto.getserviceName().equals("Polish")){
                   
                   if(!servpol.isFull()){
                       servpol.enqueue(cto);
                       write.println(cto.getFirstName()+cto.getLastName()+"		  "+"want polish car service with bill num:"+cto.getBN());
                       
                   }
                   else {
                         write.println("		  sorry but the car polish service isnt avalible ");
                   }
   
               }
           }
     
               else if(command.equals("Finish")){
                   while(!servWash.isEmpty()){
                      Customer ob=servWash.dequeue();
                      totalw++;
                      billNum.push(ob.getBN());
                      
                   }
                   while(!servpol.isEmpty()){
                       Customer ob=servpol.dequeue();
                       totalp++;
                      billNum.push(ob.getBN());
                   }
               
                 
               }

               else if(command.contains("Report")){
         write.println("Total Polish Requests were:"+totalp);
      write.println("Total Wash Requests were:"+totalw);
       write.println("The total number of customers served today: "+billNum.size()+" with bill numbers:");
       while(!billNum.isEmpty()){
           int b=billNum.pop();
           write.print(b+", ");
          }
       
               }
       
       }
       
    
      write.println();
       
       write.flush();
       write.close();
        read.close();
        
        
    }
   
    
}
