import static Utils.Variables.databaseInUse;

import java.util.Scanner;
import Database.DatabaseService;
import Table.TableService;
import Utils.File;
import Utils.Input;
import Utils.Menu;

public class MiniDB{
    public static void main(String[] args) {
        
        System.out.println("Welome to MiniDB!");
        File.loadFromFile();
        
        try(Scanner sc = new Scanner(System.in)){        

            boolean loop = true;
            do{
                Menu.show();
                int operation = Input._Integer(sc);

                switch (operation) {
                    case 1:{                    
                        String dbName = Input._String("Enter database name: ",sc);
                        DatabaseService.create(dbName);
                        break;
                    }
                    case 2:{
                        DatabaseService.showDatabases();
                        break;
                    }
                    case 3:{
                        String dbName = Input._String("Enter database name: ",sc);
                        DatabaseService.drop(dbName);
                        break;
                    }
                    case 4:{
                        String dbName = Input._String("Enter database name: ",sc);
                        DatabaseService.use(dbName);
                        break;
                    }
                    case 5:{                        
                        DatabaseService.current();   
                        break;
                    }
                    case 6:{                                                
                        if(databaseInUse == null){
                            System.out.println("Please select database for performing table operations");
                            break;
                        }
                        String tableName = Input._String("Enter table name: ",sc);                                         
                        TableService.create(tableName,sc);
                        break;
                    }                    
                    case 7:{                        
                        TableService.show();
                        break;
                    }
                    case 8:{                        
                        // drop table 
                        if(databaseInUse == null){
                            System.out.println("Please select database for performing table operations");
                            break;
                        }
                        String tableName = Input._String("Enter table Name: ", sc);                                     
                        TableService.drop(tableName);
                        break;
                    }
                    case 9:{                                    
                        // describe table
                        if(databaseInUse == null){
                            System.out.println("Please select database for performing table operations");
                            break;
                        }
                        String tableName = Input._String("Enter table Name: ", sc);             
                        TableService.discribe(tableName);                        
                        break;
                    }
                    case 10:{
                        // 10. Insert Record        
                        if(databaseInUse == null){
                            System.out.println("Please select database for performing table operations");
                            break;
                        }
                        String tableName = Input._String("Enter table Name: ", sc);  
                        TableService.insert(tableName, sc);
                        break;
                    }
                    case 11:{
                        // 11. Delete Record 
                         if(databaseInUse == null){
                            System.out.println("Please select database for performing table operations");
                            break;
                        }                         
                        String tableName = Input._String("Enter table Name: ", sc);  
                        TableService.deleteRow(tableName,sc);                                                                   
                        break;
                    }
                    case 12:{
                        // 12. Show table rows                       
                        if(databaseInUse == null){
                            System.out.println("Please select database for performing table operations");
                            break;
                        }                         
                        String tableName = Input._String("Enter table Name: ", sc);  
                        TableService.showRecords(tableName);                        
                        break;
                    }
                    case 0:{
                        loop = false;                        
                        File.saveToFile();
                        System.out.println("Exiting Database Bye!");
                        break;
                    }
                    default:{
                        System.out.println("Invalid Input!");
                        break;
                    }
                }
            }while(loop);
        }
    }
}