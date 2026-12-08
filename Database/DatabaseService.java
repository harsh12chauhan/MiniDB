package Database;

import static Utils.Variables.dbSet;
import static Utils.Variables.databaseInUse;

import java.util.Iterator;

public class DatabaseService {
    
    public static void create(String dbName){

        if(dbName == null || dbName.isBlank() || dbName.contains(" ")){
            System.out.println("please enter valid db name!");
            return;
        }                                       
        
        // {dbSet returns false if db already present in set}
        if(dbSet.add(new Database(dbName))){
            System.out.println("Database created!");
        }else{
            System.out.println("Database already exists with that name!");
        }
            
    }
    
    public static void showDatabases(){
        
        if(dbSet.isEmpty()){
            System.out.println("No database present");
            return;
        }
                        
        System.out.println("------ DATABASES ------- ");
        for (Database database : dbSet) {
            System.out.println(database.getName());
        }
    }

    public static void drop(String dbName){        
        
        if(dbName == null || dbName.isBlank()){
            System.out.println("please enter valid db name!");
            return;
        }

        Iterator<Database> iterator = dbSet.iterator();
        boolean isDbDroped = false;

        while(iterator.hasNext()){
            
            Database db = iterator.next();

            if(db.getName().equalsIgnoreCase(dbName)){
                
                iterator.remove();
                
                System.out.println("Database dropped!");
                
                if(databaseInUse != null && dbName.equals(databaseInUse.getName())){
                    databaseInUse = null;
                }

                isDbDroped = true;

                break;
            }
        }
        
        if(!isDbDroped){
            System.out.println("Database not found!");
        }
    }

    public static void use(String dbName){
        
        Database db = isDatabaseExists(dbName);

        if(db == null){
            System.out.println("Database not present");
            return;
        }

        databaseInUse = db;
        System.out.println("Database selected");
    }

    public static void current(){

        if(databaseInUse == null){
            System.out.println("No database selected");
            return;
        }

        System.out.println("Current Db: " + databaseInUse.getName());
    }

    // ----------------- Local methods ---------------------------
    
    private static Database isDatabaseExists(String dbName){        
        for (Database db : dbSet) {
            if(db.getName().equals(dbName)){
                return db;
            }
        }
        return null;
    }

}
