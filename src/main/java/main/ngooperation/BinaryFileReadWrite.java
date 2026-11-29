package main.ngooperation;

import main.ngooperation.sonjoy_2411704.model_class.NGOApplication;

import javax.imageio.IIOException;
import java.io.*;
import java.util.ArrayList;

public class  BinaryFileReadWrite {

    public static void WriteObject(String fileName, Object obj){
        ObjectOutputStream oos = null;
        FileOutputStream fos = null;

        try {

            File file = new File(fileName);

            if (file.exists()) {
                fos = new FileOutputStream(file, true);
                oos = new AppendableObjectOutputStream(fos);
            } else {
                fos = new FileOutputStream(file);
                oos = new ObjectOutputStream(fos);
            }
            oos.writeObject(obj);
        } catch (RuntimeException e1) {
            System.out.println("Run time exception");
        }catch (IOException e2){
            System.out.println("IO Exception while writing the object");
        } catch (Exception e) {
            System.out.println("Universal Exception while writing the object");
        }
    }

    public static ArrayList<Object> ReadObject(String fileName){
        File file = new File(fileName);
        ArrayList<Object> a = new ArrayList<Object>();

        try{
            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);
            while(true){
                try{
                    Object tempObj = ois.readObject();
                    a.add(tempObj);

                }catch(Exception e){
                    e.printStackTrace();
                    ois.close();
                    break;

                }

            }
        } catch (Exception e) {
            //
        }
        return a;

    }
}
