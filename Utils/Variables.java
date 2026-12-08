package Utils;

import java.util.HashSet;
import java.util.Set;

import Database.Database;

public abstract class Variables {

        // Set of Databases
        public static Set<Database> dbSet = new HashSet<>();

        public static Database databaseInUse = null;
        
}
