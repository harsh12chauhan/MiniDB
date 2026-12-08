package Database;

import Utils.BaseFields;
import java.util.*;

import Table.Table;

public class Database extends BaseFields{
        
    private final String name;
    private List<Table> tables;

    public Database(String name){
        super();
        this.name = name;
        this.tables = new ArrayList<>();
    }

    public String getName(){
        return name;
    }

    public List<Table> getTables() {
        return tables;
    }

    public void setTables(Table table) {
        this.tables.add(table);
    }

    @Override
    public boolean equals(Object that) {
        // null check
        if(that == null) return false;
        
        // self check
        if(this == that) return true;

        // type check
        if(this.getClass() != that.getClass()){
            return false;
        }

        //content check
        Database other = (Database) that;
        return Objects.equals(this.name.toLowerCase(),other.name.toLowerCase());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name.toLowerCase());
    }

    @Override
    public String toString() {
        return super.toString() + 
                "DbName: " + name;
    }
}
