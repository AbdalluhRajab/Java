/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package fall_2025_2026_4;

import java.io.*;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author Dell
 */
public class Fall_2025_2026_4 {

    /**
     * @param args the command line arguments
     */
    
    void dosome()
    {
        
        File   x= new File ("d:/bc31");
       
        if ( x.exists())
        {
            if ( x.isDirectory())
            {
               /* String A[]=x.list();
                for ( int i = 0 ; i < A.length;i++)
                    System.out.println(A[i]);
                */
                
                File B[]=x.listFiles();
                for ( int i =0 ; i  < B.length; i++)
                    if ( B[i].isFile() && B[i].getName().toUpperCase().endsWith(".TXT"))
                       // System.out.println(B[i].getAbsolutePath()+"  -->is  a file "+ B[i].length());
                    System.out.println(B[i].getAbsolutePath()+"  -->is  a file "+ B[i].length());
            }
            if ( x.isFile()){
                
                //x.renameTo(new File (x.getParent()+"bc31/rt.txt"));
                System.out.println(" getname()-->"+x.getName());
                System.out.println(" getpath()-->"+x.getPath());
                System.out.println(" getparent()-->"+x.getParent());
                System.out.println(" getAbsolutePath()-->"+x.getAbsolutePath());
                System.out.println(" canExecute()-->"+x.canExecute());
                System.out.println(" canWrite()-->"+x.canWrite());  
                System.out.println(" canRead()-->"+x.canRead());   
                 System.out.println(" canIsHidden()-->"+x.isHidden());   
                 System.out.println(" getTotalSpace()-->"+x.getTotalSpace());   
                 System.out.println(" getFreeSpace()-->"+x.getFreeSpace());   
                 System.out.println(" getgetUsableSpace()-->"+x.getUsableSpace());   
                
                 System.out.println(" length()-->"+x.length());  
                try {
                    System.out.println(" getgetCanonicalPath()()-->"+x.getCanonicalPath());
                    //x.deleteOnExit();
                } catch (IOException ex) {
                    Logger.getLogger(Fall_2025_2026_4.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            
        }
        else if ( x.exists()==false)
        {
            int option=JOptionPane.showConfirmDialog(null, "create a file?");
          
            if ( option==JOptionPane.YES_OPTION)
                try {
                    x.createNewFile();
            } catch (IOException ex) {
                Logger.getLogger(Fall_2025_2026_4.class.getName()).log(Level.SEVERE, null, ex);
            }
            else{
               if (  x.mkdirs()==true)
                   System.out.println(" Directory creation was a success.");
               else
                 System.out.println(" Directory creation was a  failure....");
                     
            }
        }
   
    }
    
    public void writeToTextFile()
    {
        
        PrintStream   X;
        
        try {
            X= new PrintStream("D:/abc.txt");
            System.out.println(" Success opening for wrint to the file");
            
            for ( int i=50 ; i < 100 ; i ++)
                X.println(i);
            
            X.close();
            
        } catch (FileNotFoundException ex) {
            Logger.getLogger(Fall_2025_2026_4.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public  void  readToTextFile ()
    {
        Scanner T=null;
        
        File  x= new File ( "D:/abc.txt");
     
        try {
            T= new Scanner(x);
            
            System.out.println("\n file has been opened successuflly");
            int sum=0;
            int count=0;
            int value=0;
            while ( T.hasNextInt())
            {
                value=T.nextInt();
                count++;
                sum+=value;
                 System.out.println(" Read value-->"+value);
            }
            
            //done reading..
            
            System.out.println(" Sum ="+sum + "  count= "+ count + " avg="+sum/count);
            
        } catch (FileNotFoundException ex) {
            Logger.getLogger(Fall_2025_2026_4.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
    }
    
    public void findAvgForEachStudent()
    {
        
        PrintWriter  out=null;
        Scanner T= null;
        
        try {
            out= new PrintWriter("D:/results.txt");
            T=new Scanner(new File("D:/students.txt"));
            
          System.out.println("\n file has been opened successuflly");
          String name;
          int     sum=0;
          int     count=0;
          int    sumall=0;
          double  avgall=0;
          long   id=0;
           while (T.hasNext())  
           {
               sum=0;
               name=T.next();
               id=    T.nextLong();
               count=T.nextInt();
               for ( int i =0 ; i <count; i++)
                   sum+=T.nextInt();
               //done read for one student;
               out.println("Student "+name +" with id  "+id+" has an average ="+sum/count);
               out.flush();
               
              
           }    
           out.close();
        }
        catch (FileNotFoundException ex) {
            Logger.getLogger(Fall_2025_2026_4.class.getName()).log(Level.SEVERE, null, ex);
        }
        catch(NoSuchElementException  e)
        {
            T.close();
           
            System.out.println(" Done reading...");
        }
        catch ( Exception  e)
        {
            System.out.println(e);
        }
             
    }
    
    public void writeToBinFile()
    {
        FileOutputStream x=null;
        DataOutputStream y=null;
        
        try {
            x= new FileOutputStream("D:/abc.bin");
            y= new DataOutputStream(x);
            
            for ( int i=0 ; i <10 ; i++)
            {
                y.writeInt(i);
                
                y.writeBoolean(i%2==0);
                y.writeDouble(i*0.9);
                y.writeUTF(" this the value of i="+i);
            }
            
            //y.flush();
            y.close();
            
        } catch (FileNotFoundException ex) {
            Logger.getLogger(Fall_2025_2026_4.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(Fall_2025_2026_4.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        
        
        
    }
            
    public Fall_2025_2026_4()
    {
        
        
        writeToBinFile();
      // dosome(); 
        
        
     // findAvgForEachStudent();
     //   writeToTextFile();
        
      //  readToTextFile();
        
    }
    public static void main(String[] args) {
        // TODO code application logic here
        
        
        new Fall_2025_2026_4();
    }
    
}
