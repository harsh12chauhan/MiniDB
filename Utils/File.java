package Utils;

import static Utils.Variables.dbSet;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Set;

import Database.Database;

public class File {

    private static final String filePath = "A:\\Java\\MiniDB\\src\\Data\\minidb_data.txt";
    
    public static void saveToFile(){
        
        try(ObjectOutputStream oos = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(filePath)))){
            
            oos.writeObject(dbSet);
            System.out.println("Data saved to file.");

        } catch (FileNotFoundException e) {
            System.out.println("Unable to find backup data file.");
        } catch (IOException e) {
            System.out.println("internal error");        
        }
    }

    @SuppressWarnings("unchecked")
    public static void loadFromFile(){

        try(ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream(filePath)))){
                        
            dbSet =  (Set<Database>) ois.readObject();

            System.out.println("Data loaded from file.");

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Unable to load data from file.");
        }
    }

}
