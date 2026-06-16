package fall_2025_2026_3;

import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class Fall_2025_2026_3 {

    void dosome()
    {
        File   x= new File ("D:/aa/v/a/a.txt");   // ضع breakpoint هنا

        if ( x.exists())
        {
            if ( x.isDirectory())
            {
                File B[]=x.listFiles();
                for ( int i =0 ; i  < B.length; i++)
                    if ( B[i].isFile() && B[i].getName().toUpperCase().endsWith(".TXT"))
                        System.out.println(B[i].getAbsolutePath()+"  -->is  a file "+ B[i].length());
            }
            if ( x.isFile()){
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
                } catch (IOException ex) {
                    Logger.getLogger(Fall_2025_2026_3.class.getName()).log(Level.SEVERE, null, ex);
                }
            }

        }
        else
        {
            int option=JOptionPane.showConfirmDialog(null, "create a file?");
            if ( option==JOptionPane.YES_OPTION)
                try {
                     x.getParentFile().mkdirs();   // ← هذا ينشئ D:/aa/v/a
              // ← الآن يقدر ينشئ a.txt
                    x.createNewFile();
                } catch (IOException ex) {
                    Logger.getLogger(Fall_2025_2026_3.class.getName()).log(Level.SEVERE, null, ex);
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
        try {

            // إنشاء المجلد لو غير موجود
            File dir = new File("D:/test");
            dir.mkdirs();

            PrintStream X= new PrintStream("D:/test/Soothings.txt");

            System.out.println("Success opening for write to the file");

            for ( int i=50 ; i < 100 ; i ++)
                X.println(i);

            X.close();

        } catch (FileNotFoundException ex) {
            Logger.getLogger(Fall_2025_2026_3.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Fall_2025_2026_3()
    {
        dosome();
        writeToTextFile();
    }

    public static void main(String[] args) {
        new Fall_2025_2026_3();
    }
}
