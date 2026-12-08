package Database;

import Utils.BaseFields;
import java.util.*;

public class Database extends BaseFields{
        
    private final String name;

    public Database(String name){
        super();
        this.name = name;
    }

    public String getName(){
        return name;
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
