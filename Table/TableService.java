package Table;

import static Utils.Variables.databaseInUse;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import Utils.Input;

public class TableService {
    
    public static void create(String tableName, Scanner sc){

        if(databaseInUse == null){
            System.out.println("Please select database for creating table");
            return;
        }
                
        if(tableName == null || tableName.isBlank() || tableName.contains(" ")){
            System.out.println("Please enter a valid table name!");
            return;
        }

        Table tb = new Table(tableName);
        
        int columnCounts = Input._Integer("How many columns you want to create: ",sc);   

        for (int i=0 ; i<columnCounts ; i++){
            System.out.println("Column " + String.valueOf(i+1));
            String clnName = Input._String("Column Name: ",sc);
            String dataType = Input._String("Select Datatype[INT,STRING,DOUBLE,BOOLEAN,DATE]: ",sc);
            boolean nullable = Input._Boolean("Nullable: ", sc);
            boolean isPrimaryKey = Input._Boolean("Primary key: ", sc);

            Column cn = new Column(clnName,DataType.valueOf(dataType),nullable,isPrimaryKey);
            tb.setColumns(cn);
        }     
                        
        databaseInUse.setTables(tb);
        System.out.println("Table created!");

    }

    public static void drop(String tableName){

        if(tableName == null || tableName.isBlank() || tableName.contains(" ")){
            System.out.println("Please enter a valid table name!");
            return;
        }

        List<Table> tables = databaseInUse.getTables();

        if( tables == null || tables.isEmpty()){
            System.out.println("table not exists");
            return;
        }

        Iterator<Table> iterator = tables.iterator();
        boolean isTableExists = true;

        while(iterator.hasNext()){
            Table tb = iterator.next();

            if(tb.getName().equalsIgnoreCase(tableName)){
                iterator.remove();
                System.out.println("Table Dropped");
                isTableExists = false;
                return;
            }
        }

        if(!isTableExists){
            System.out.println("Table not exists");
        }

    }

    public static void show(){
        if(databaseInUse == null){
            System.out.println("Please select database for performing table operations");
            return;
        }
        List<Table> tables = databaseInUse.getTables(); 
        if(tables == null || tables.isEmpty()){
            System.out.println("No table is present");
            return;
        }                   
        System.out.println("---------- Tables ----------");
        for (Table table : tables) {
            System.out.println(table.getName());
        }
    }
    
    public static void discribe(String tableName){
        
        if(tableName == null || tableName.isBlank() || tableName.contains(" ")){
            System.out.println("Please enter a valid table name!");
            return;
        }
        Table tb = TableService.getTable(tableName); 
                        
        if(tb == null){
            System.out.println("Table not exists");
            return;
        }
        System.out.println("------ Description -------");                    
        System.out.println("Column\tType\tNullable\tIsPrimaryKey");                    
        
        List<Column> columns = tb.getColumns();
        for (Column col : columns) {
            System.out.println(
                col.getName() + "\t" + 
                col.getDataType() + "\t" + 
                col.getNullable() + "\t" + 
                col.getPrimaryKey()
            );
        }
    }
    
    // -------------------- column methods ------------------------------

    // -------------------- row methods ------------------------------
    
    public static void insert(String tableName,Scanner sc){    
      
        // 3. validate tablename
        if(tableName == null || tableName.isBlank() || tableName.contains(" ")){
            System.out.println("Please enter a valid table name!");
            return;
        }                        
        
        Iterator<Table> iterator = databaseInUse.getTables().iterator();
        boolean isRowInserted = false;
        
        while (iterator.hasNext()) {
            Table t = iterator.next();
            
            if(t.getName().equalsIgnoreCase(tableName)){
                
                List<Column> col = t.getColumns();
                List<String> row = new ArrayList<>();
                
                // 4. take input for row
                for(int i=0 ; i<col.size();i++){                    
                    String value = Input._String("Enter " + col.get(i).getName() +  ": ",sc);
                    row.add(value);
                }
                // 5. validate records                        
                
                // 6. insert row to table
                t.setRows(row);

                System.out.println("1 row inserted!");
                isRowInserted = true;
                return;
            }
        }

        if(!isRowInserted){
            System.out.println("Table not exists");
        }
    }

    public static void deleteRow(String tableName, Scanner sc){

        if(tableName == null || tableName.isBlank() || tableName.contains(" ")){
           System.out.println("Please enter a valid table name!");
           return;
        } 

        boolean isTableExists = false;

        for(Table table : databaseInUse.getTables()){
            
            if(table.getName().equalsIgnoreCase(tableName)){
                    
                Iterator<List<String>> iterator = table.getRows().iterator();
                
                String rowId = Input._String("Enter row id: ", sc);
                boolean isRowExists = false;

                while(iterator.hasNext()){

                    List<String> row = iterator.next();

                    if(row.get(0).equalsIgnoreCase(rowId)){
                        iterator.remove();
                        System.out.println("row deleted!");
                        isRowExists = true;
                        return;
                    }
                }
                
                if(!isRowExists){
                    System.out.println("Row not exists");
                    return;
                }

                return;
            }
        }    

        if(!isTableExists){
            System.out.println("Table not exists");
        }

    }

    public static void showRecords(String tableName){
        // 3. validate tablename
        if(tableName == null || tableName.isBlank() || tableName.contains(" ")){
            System.out.println("Please enter a valid table name!");
            return;
        } 
        // 4. find table
        boolean isTableExists = false;
        for(Table table : databaseInUse.getTables()){
            
            if(table.getName().equalsIgnoreCase(tableName)){
                // 5. print table columns
                System.out.println("\n============= TABLE =============");
                for (Column col : table.getColumns()) {
                    System.out.print(col.getName() + "\t\t");
                }
                System.out.println("\n---------------------------------");
                
                // 6. print table rows
                for(List<String> row: table.getRows()){
                    for(String value:row){
                        System.out.print(value + "\t\t");
                    }
                    System.out.println();
                }
                System.out.println("---------------------------------");
                
                isTableExists = true;
                return;
            }
        }    

        if(!isTableExists){
            System.out.println("Table not exists");
        }
    }
    
    // ----------------------------- Local methods ------------------------------
    
    public static Table getTable(String tableName){
        
        if(databaseInUse == null){
            return null;
        }

        List<Table> tables = databaseInUse.getTables();
        
        Table tb = tables.stream()
                    .filter(t -> t.getName().equals(tableName))
                    .findFirst()
                    .orElse(null);
                    
        return tb;          
    }


}
